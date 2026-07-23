/*
 * Copyright 2010-2026 Hyland Software, Inc. and its affiliates.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package org.activiti.engine.impl.db;

import static java.util.Arrays.asList;
import static java.util.Collections.emptyList;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.StringReader;
import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.activiti.engine.ActivitiException;
import org.activiti.engine.ActivitiOptimisticLockingException;
import org.activiti.engine.ActivitiWrongDbException;
import org.activiti.engine.ProcessEngine;
import org.activiti.engine.ProcessEngineConfiguration;
import org.activiti.engine.impl.DeploymentQueryImpl;
import org.activiti.engine.impl.ExecutionQueryImpl;
import org.activiti.engine.impl.HistoricActivityInstanceQueryImpl;
import org.activiti.engine.impl.HistoricDetailQueryImpl;
import org.activiti.engine.impl.HistoricProcessInstanceQueryImpl;
import org.activiti.engine.impl.HistoricTaskInstanceQueryImpl;
import org.activiti.engine.impl.HistoricVariableInstanceQueryImpl;
import org.activiti.engine.impl.JobQueryImpl;
import org.activiti.engine.impl.ModelQueryImpl;
import org.activiti.engine.impl.Page;
import org.activiti.engine.impl.ProcessDefinitionQueryImpl;
import org.activiti.engine.impl.ProcessInstanceQueryImpl;
import org.activiti.engine.impl.TaskQueryImpl;
import org.activiti.engine.impl.cfg.ProcessEngineConfigurationImpl;
import org.activiti.engine.impl.context.Context;
import org.activiti.engine.impl.db.upgrade.DbUpgradeStep;
import org.activiti.engine.impl.interceptor.Session;
import org.activiti.engine.impl.persistence.cache.CachedEntity;
import org.activiti.engine.impl.persistence.cache.EntityCache;
import org.activiti.engine.impl.persistence.entity.Entity;
import org.activiti.engine.impl.persistence.entity.ExecutionEntity;
import org.activiti.engine.impl.persistence.entity.PropertyEntity;
import org.activiti.engine.impl.util.IoUtil;
import org.activiti.engine.impl.util.ReflectUtil;
import org.apache.ibatis.session.SqlSession;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class DbSqlSession implements Session {

    private static final Logger log = LoggerFactory.getLogger(DbSqlSession.class);

    protected static final String LAST_V5_VERSION = "5.99.0.0";

    protected static final String LAST_V7_VERSION = "7.99.0";

    protected static final List<ActivitiVersion> ACTIVITI_VERSIONS = new ArrayList<ActivitiVersion>();

    static {
        /* Previous */
        ACTIVITI_VERSIONS.add(new ActivitiVersion("5.7"));
        ACTIVITI_VERSIONS.add(new ActivitiVersion("5.8"));
        ACTIVITI_VERSIONS.add(new ActivitiVersion("5.9"));
        ACTIVITI_VERSIONS.add(new ActivitiVersion("5.10"));
        ACTIVITI_VERSIONS.add(new ActivitiVersion("5.11"));
        // 5.12.1 was a bugfix release on 5.12 and did NOT change the version in ACT_GE_PROPERTY
        // On top of that, DB2 create script for 5.12.1 was shipped with a 'T' suffix ...
        ACTIVITI_VERSIONS.add(new ActivitiVersion("5.12", asList("5.12.1", "5.12T")));
        ACTIVITI_VERSIONS.add(new ActivitiVersion("5.13"));
        ACTIVITI_VERSIONS.add(new ActivitiVersion("5.14"));
        ACTIVITI_VERSIONS.add(new ActivitiVersion("5.15"));
        ACTIVITI_VERSIONS.add(new ActivitiVersion("5.15.1"));
        ACTIVITI_VERSIONS.add(new ActivitiVersion("5.16"));
        ACTIVITI_VERSIONS.add(new ActivitiVersion("5.16.1"));
        ACTIVITI_VERSIONS.add(new ActivitiVersion("5.16.2-SNAPSHOT"));
        ACTIVITI_VERSIONS.add(new ActivitiVersion("5.16.2"));
        ACTIVITI_VERSIONS.add(new ActivitiVersion("5.16.3.0"));
        ACTIVITI_VERSIONS.add(new ActivitiVersion("5.16.4.0"));
        ACTIVITI_VERSIONS.add(new ActivitiVersion("5.17.0.0"));
        ACTIVITI_VERSIONS.add(new ActivitiVersion("5.17.0.1"));
        ACTIVITI_VERSIONS.add(new ActivitiVersion("5.17.0.2"));
        ACTIVITI_VERSIONS.add(new ActivitiVersion("5.18.0.0"));
        ACTIVITI_VERSIONS.add(new ActivitiVersion("5.18.0.1"));
        ACTIVITI_VERSIONS.add(new ActivitiVersion("5.20.0.0"));
        ACTIVITI_VERSIONS.add(new ActivitiVersion("5.20.0.1"));
        ACTIVITI_VERSIONS.add(new ActivitiVersion("5.20.0.2"));
        ACTIVITI_VERSIONS.add(new ActivitiVersion("5.21.0.0"));
        /*
         * Version 5.18.0.1 is the latest v5 version in the list here, although if you would look at the v5 code,
         * you'll see there are a few other releases afterwards.
         *
         * The reasoning is as follows: after 5.18.0.1, no database changes were done anymore.
         * And if there would be database changes, they would have been part of both 5.x _and_ 6.x upgrade scripts.
         * The logic below will assume it's one of these releases in case it isn't found in the list here
         * and do the upgrade from the 'virtual' release 5.99.0.0 to make sure th v6 changes are applied.
         */
        // This is the latest version of the 5 branch. It's a 'virtual' version cause it doesn't exist, but it is
        // there to make sure all previous version can upgrade to the 6 version correctly.
        ACTIVITI_VERSIONS.add(new ActivitiVersion(LAST_V5_VERSION));
        // Version 6
        ACTIVITI_VERSIONS.add(new ActivitiVersion("6.0.0.0"));
        ACTIVITI_VERSIONS.add(new ActivitiVersion("6.0.0.1"));
        ACTIVITI_VERSIONS.add(new ActivitiVersion("6.0.0.2"));
        ACTIVITI_VERSIONS.add(new ActivitiVersion("6.0.0.3"));
        // Version 7
        ACTIVITI_VERSIONS.add(new ActivitiVersion("7.0.0.0"));
        ACTIVITI_VERSIONS.add(new ActivitiVersion("7.1.0.0"));
        ACTIVITI_VERSIONS.add(new ActivitiVersion("7.1.0-M6"));
        ACTIVITI_VERSIONS.add(new ActivitiVersion("7.11.1"));
        // Ensure it's possible to upgrade schemas in 7x versions
        ACTIVITI_VERSIONS.add(new ActivitiVersion(LAST_V7_VERSION));
        /* Current */
        ACTIVITI_VERSIONS.add(new ActivitiVersion("8.0.0"));
        ACTIVITI_VERSIONS.add(new ActivitiVersion("8.1.0"));
        ACTIVITI_VERSIONS.add(new ActivitiVersion("8.1.3"));
        ACTIVITI_VERSIONS.add(new ActivitiVersion(ProcessEngine.VERSION));
    }

    protected SqlSession sqlSession;

    protected DbSqlSessionFactory dbSqlSessionFactory;

    protected EntityCache entityCache;

    protected Map<Class<? extends Entity>, Map<String, Entity>> insertedObjects = new HashMap<Class<? extends Entity>, Map<String, Entity>>();

    protected Map<Class<? extends Entity>, Map<String, Entity>> deletedObjects = new HashMap<Class<? extends Entity>, Map<String, Entity>>();

    protected Map<Class<? extends Entity>, List<BulkDeleteOperation>> bulkDeleteOperations = new HashMap<Class<? extends Entity>, List<BulkDeleteOperation>>();

    protected List<Entity> updatedObjects = new ArrayList<Entity>();

    protected String connectionMetadataDefaultCatalog;

    protected String connectionMetadataDefaultSchema;

    public DbSqlSession(DbSqlSessionFactory dbSqlSessionFactory, EntityCache entityCache) {
        this.dbSqlSessionFactory = dbSqlSessionFactory;
        this.sqlSession = dbSqlSessionFactory.getSqlSessionFactory().openSession();
        this.entityCache = entityCache;
        this.connectionMetadataDefaultCatalog = dbSqlSessionFactory.getDatabaseCatalog();
        this.connectionMetadataDefaultSchema = dbSqlSessionFactory.getDatabaseSchema();
    }

    public DbSqlSession(DbSqlSessionFactory dbSqlSessionFactory, EntityCache entityCache, Connection connection, String catalog, String schema) {
        this.dbSqlSessionFactory = dbSqlSessionFactory;
        // Note the use of connection param here, different from other constructor
        this.sqlSession = dbSqlSessionFactory.getSqlSessionFactory().openSession(connection);
        this.entityCache = entityCache;
        this.connectionMetadataDefaultCatalog = catalog;
        this.connectionMetadataDefaultSchema = schema;
    }

    // insert ///////////////////////////////////////////////////////////////////
    public void insert(Entity entity) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // update
    // ///////////////////////////////////////////////////////////////////
    public void update(Entity entity) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int update(String statement, Object parameters) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // delete
    // ///////////////////////////////////////////////////////////////////
    public void delete(String statement, Object parameter, Class<? extends Entity> entityClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void delete(Entity entity) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // select
    // ///////////////////////////////////////////////////////////////////
    @SuppressWarnings({ "rawtypes" })
    public List selectList(String statement) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("rawtypes")
    public List selectList(String statement, Object parameter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("rawtypes")
    public List selectList(String statement, Object parameter, boolean useCache) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("rawtypes")
    public List selectList(String statement, Object parameter, Page page) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("rawtypes")
    public List selectList(String statement, Object parameter, Page page, boolean useCache) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("rawtypes")
    public List selectList(String statement, ListQueryParameterObject parameter, Page page) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("rawtypes")
    public List selectList(String statement, ListQueryParameterObject parameter, Page page, boolean useCache) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("rawtypes")
    public List selectList(String statement, Object parameter, int firstResult, int maxResults) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("rawtypes")
    public List selectList(String statement, Object parameter, int firstResult, int maxResults, boolean useCache) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("rawtypes")
    public List selectList(String statement, ListQueryParameterObject parameter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("rawtypes")
    public List selectList(String statement, ListQueryParameterObject parameter, boolean useCache) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("rawtypes")
    public List selectListWithRawParameter(String statement, Object parameter, int firstResult, int maxResults) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings({ "rawtypes", "unchecked" })
    public List selectListWithRawParameter(String statement, Object parameter, int firstResult, int maxResults, boolean useCache) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings({ "rawtypes" })
    public List selectListWithRawParameterWithoutFilter(String statement, Object parameter, int firstResult, int maxResults) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Object selectOne(String statement, Object parameter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public <T extends Entity> T selectById(Class<T> entityClass, String id) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public <T extends Entity> T selectById(Class<T> entityClass, String id, boolean useCache) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // internal session cache
    // ///////////////////////////////////////////////////
    @SuppressWarnings("rawtypes")
    protected List cacheLoadOrStore(List<Object> loadedObjects) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected Entity cacheLoadOrStore(Entity entity) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // flush
    // ////////////////////////////////////////////////////////////////////
    public void flush() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void removeUnnecessaryOperations() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void determineUpdatedObjects() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void debugFlush() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isEntityInserted(Entity entity) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isEntityToBeDeleted(Entity entity) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void flushInserts() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void flushInsertEntities(Class<? extends Entity> entityClass, Collection<Entity> entitiesToInsert) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected Collection<Entity> orderExecutionEntities(Map<String, Entity> executionEntities, boolean parentBeforeChildExecution) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void collectChildExecutionsForInsertion(List<Entity> result, Map<String, List<ExecutionEntity>> parentToChildrenMapping, Set<String> handledExecutionIds, String parentId, boolean parentBeforeChildExecution) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void flushRegularInsert(Entity entity, Class<? extends Entity> clazz) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void flushBulkInsert(Collection<Entity> entities, Class<? extends Entity> clazz) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void incrementRevision(Entity insertedObject) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void flushUpdates() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void flushDeletes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void flushBulkDeletes(Class<? extends Entity> entityClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void flushDeleteEntities(Class<? extends Entity> entityClass, Collection<Entity> entitiesToDelete) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void close() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void commit() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void rollback() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // schema operations
    // ////////////////////////////////////////////////////////
    public void dbSchemaCheckVersion() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected String addMissingComponent(String missingComponents, String component) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected String getDbVersion() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void dbSchemaCreate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void dbSchemaCreateHistory() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void dbSchemaCreateEngine() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void dbSchemaDrop() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void dbSchemaPrune() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void executeMandatorySchemaResource(String operation, String component) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String[] JDBC_METADATA_TABLE_TYPES = { "TABLE" };

    public String dbSchemaUpdate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected int findMatchingVersionIndex(String dbVersion) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isEngineTablePresent() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isHistoryTablePresent() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isTablePresent(String tableName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected String prependDatabaseTablePrefix(String tableName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void dbSchemaUpgrade(final String component, final int currentDatabaseVersionsIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getResourceForDbOperation(String directory, String operation, String component) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void executeSchemaResource(String operation, String component, String resourceName, boolean isOptional) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void executeSchemaResource(String operation, String component, String resourceName, InputStream inputStream) {
        log.info("performing {} on {} with resource {}", operation, component, resourceName);
        String sqlStatement = null;
        String exceptionSqlStatement = null;
        try {
            Connection connection = sqlSession.getConnection();
            Exception exception = null;
            byte[] bytes = IoUtil.readInputStream(inputStream, resourceName);
            String ddlStatements = new String(bytes);
            // Special DDL handling for certain databases
            try {
                if (isMysql()) {
                    DatabaseMetaData databaseMetaData = connection.getMetaData();
                    int majorVersion = databaseMetaData.getDatabaseMajorVersion();
                    int minorVersion = databaseMetaData.getDatabaseMinorVersion();
                    log.info("Found MySQL: majorVersion=" + majorVersion + " minorVersion=" + minorVersion);
                    // Special care for MySQL < 5.6
                    if (majorVersion <= 5 && minorVersion < 6) {
                        ddlStatements = updateDdlForMySqlVersionLowerThan56(ddlStatements);
                    }
                }
            } catch (Exception e) {
                log.info("Could not get database metadata", e);
            }
            BufferedReader reader = new BufferedReader(new StringReader(ddlStatements));
            String line = readNextTrimmedLine(reader);
            boolean inOraclePlsqlBlock = false;
            while (line != null) {
                if (line.startsWith("# ")) {
                    log.debug(line.substring(2));
                } else if (line.startsWith("-- ")) {
                    log.debug(line.substring(3));
                } else if (line.startsWith("execute java ")) {
                    String upgradestepClassName = line.substring(13).trim();
                    DbUpgradeStep dbUpgradeStep = null;
                    try {
                        dbUpgradeStep = (DbUpgradeStep) ReflectUtil.instantiate(upgradestepClassName);
                    } catch (ActivitiException e) {
                        throw new ActivitiException("database update java class '" + upgradestepClassName + "' can't be instantiated: " + e.getMessage(), e);
                    }
                    try {
                        log.debug("executing upgrade step java class {}", upgradestepClassName);
                        dbUpgradeStep.execute(this);
                    } catch (Exception e) {
                        throw new ActivitiException("error while executing database update java class '" + upgradestepClassName + "': " + e.getMessage(), e);
                    }
                } else if (line.length() > 0) {
                    if (isOracle() && line.startsWith("begin")) {
                        inOraclePlsqlBlock = true;
                        sqlStatement = addSqlStatementPiece(sqlStatement, line);
                    } else if ((line.endsWith(";") && !inOraclePlsqlBlock) || (line.startsWith("/") && inOraclePlsqlBlock)) {
                        if (inOraclePlsqlBlock) {
                            inOraclePlsqlBlock = false;
                        } else {
                            sqlStatement = addSqlStatementPiece(sqlStatement, line.substring(0, line.length() - 1));
                        }
                        Statement jdbcStatement = connection.createStatement();
                        try {
                            // no logging needed as the connection will log it
                            log.debug("SQL: {}", sqlStatement);
                            jdbcStatement.execute(sqlStatement);
                            jdbcStatement.close();
                        } catch (Exception e) {
                            if (exception == null) {
                                exception = e;
                                exceptionSqlStatement = sqlStatement;
                            }
                            log.error("problem during schema {}, statement {}", operation, sqlStatement, e);
                        } finally {
                            sqlStatement = null;
                        }
                    } else {
                        sqlStatement = addSqlStatementPiece(sqlStatement, line);
                    }
                }
                line = readNextTrimmedLine(reader);
            }
            if (exception != null) {
                throw exception;
            }
            log.debug("activiti db schema {} for component {} successful", operation, component);
        } catch (Exception e) {
            throw new ActivitiException("couldn't " + operation + " db schema: " + exceptionSqlStatement, e);
        }
    }

    protected String updateDdlForMySqlVersionLowerThan56(String ddlStatements) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected String addSqlStatementPiece(String sqlStatement, String line) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected String readNextTrimmedLine(BufferedReader reader) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected boolean isMissingTablesException(Exception e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void performSchemaOperationsProcessEngineBuild() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void performSchemaOperationsProcessEngineClose() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public <T> T getCustomMapper(Class<T> type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isMysql() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isMariaDb() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isOracle() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // query factory methods
    // ////////////////////////////////////////////////////
    public DeploymentQueryImpl createDeploymentQuery() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ModelQueryImpl createModelQueryImpl() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessDefinitionQueryImpl createProcessDefinitionQuery() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessInstanceQueryImpl createProcessInstanceQuery() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ExecutionQueryImpl createExecutionQuery() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TaskQueryImpl createTaskQuery() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public JobQueryImpl createJobQuery() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricProcessInstanceQueryImpl createHistoricProcessInstanceQuery() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricActivityInstanceQueryImpl createHistoricActivityInstanceQuery() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricTaskInstanceQueryImpl createHistoricTaskInstanceQuery() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricDetailQueryImpl createHistoricDetailQuery() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricVariableInstanceQueryImpl createHistoricVariableInstanceQuery() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // getters and setters
    // //////////////////////////////////////////////////////
    public SqlSession getSqlSession() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public DbSqlSessionFactory getDbSqlSessionFactory() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
