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

import java.sql.SQLException;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.activiti.engine.ActivitiException;
import org.activiti.engine.impl.cfg.IdGenerator;
import org.activiti.engine.impl.interceptor.CommandContext;
import org.activiti.engine.impl.interceptor.Session;
import org.activiti.engine.impl.interceptor.SessionFactory;
import org.activiti.engine.impl.persistence.entity.Entity;
import org.activiti.engine.impl.persistence.entity.EventLogEntryEntityImpl;
import org.apache.ibatis.session.SqlSessionFactory;

/**
 */
public class DbSqlSessionFactory implements SessionFactory {

    protected static final Map<String, Map<String, String>> databaseSpecificStatements = new HashMap<String, Map<String, String>>();

    /**
     * A map {class, boolean}, to indicate whether or not a certain {@link Entity} class can be bulk inserted.
     */
    protected static Map<Class<? extends Entity>, Boolean> bulkInsertableMap;

    protected String databaseType;

    protected String databaseTablePrefix = "";

    private boolean tablePrefixIsSchema;

    protected String databaseCatalog;

    /**
     * In some situations you want to set the schema to use for table checks /
     * generation if the database metadata doesn't return that correctly, see
     * https://activiti.atlassian.net/browse/ACT-1220,
     * https://activiti.atlassian.net/browse/ACT-1062
     */
    protected String databaseSchema;

    protected SqlSessionFactory sqlSessionFactory;

    protected IdGenerator idGenerator;

    protected Map<String, String> statementMappings;

    // Caches, filled while executing processes
    protected Map<Class<?>, String> insertStatements = new ConcurrentHashMap<Class<?>, String>();

    protected Map<Class<?>, String> bulkInsertStatements = new ConcurrentHashMap<Class<?>, String>();

    protected Map<Class<?>, String> updateStatements = new ConcurrentHashMap<Class<?>, String>();

    protected Map<Class<?>, String> deleteStatements = new ConcurrentHashMap<Class<?>, String>();

    protected Map<Class<?>, String> bulkDeleteStatements = new ConcurrentHashMap<Class<?>, String>();

    protected Map<Class<?>, String> selectStatements = new ConcurrentHashMap<Class<?>, String>();

    protected boolean isDbHistoryUsed = true;

    protected int maxNrOfStatementsInBulkInsert = 100;

    public Class<?> getSessionType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Session openSession(CommandContext commandContext) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // insert, update and delete statements
    // /////////////////////////////////////
    public String getInsertStatement(Entity object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getInsertStatement(Class<? extends Entity> clazz) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("rawtypes")
    public String getBulkInsertStatement(Class clazz) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getUpdateStatement(Entity object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getDeleteStatement(Class<?> entityClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getBulkDeleteStatement(Class<?> entityClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getSelectStatement(Class<?> entityClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private String getStatement(Class<?> entityClass, Map<Class<?>, String> cachedStatements, String prefix) {
        String statement = cachedStatements.get(entityClass);
        if (statement != null) {
            return statement;
        }
        statement = prefix + entityClass.getSimpleName();
        if (statement.endsWith("Impl")) {
            // removing 'entityImpl'
            statement = statement.substring(0, statement.length() - 10);
        } else {
            // removing 'entity'
            statement = statement.substring(0, statement.length() - 6);
        }
        cachedStatements.put(entityClass, statement);
        return statement;
    }

    // db specific mappings
    // /////////////////////////////////////////////////////
    protected static void addDatabaseSpecificStatement(String databaseType, String activitiStatement, String ibatisStatement) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String mapStatement(String statement) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // customized getters and setters
    // ///////////////////////////////////////////
    public void setDatabaseType(String databaseType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setBulkInsertEnabled(boolean isBulkInsertEnabled, String databaseType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void initBulkInsertEnabledMap(String databaseType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Boolean isBulkInsertable(Class<? extends Entity> entityClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // getters and setters //////////////////////////////////////////////////////
    public SqlSessionFactory getSqlSessionFactory() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setSqlSessionFactory(SqlSessionFactory sqlSessionFactory) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public IdGenerator getIdGenerator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setIdGenerator(IdGenerator idGenerator) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getDatabaseType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<String, String> getStatementMappings() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setStatementMappings(Map<String, String> statementMappings) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<Class<?>, String> getInsertStatements() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setInsertStatements(Map<Class<?>, String> insertStatements) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<Class<?>, String> getBulkInsertStatements() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setBulkInsertStatements(Map<Class<?>, String> bulkInsertStatements) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<Class<?>, String> getUpdateStatements() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setUpdateStatements(Map<Class<?>, String> updateStatements) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<Class<?>, String> getDeleteStatements() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setDeleteStatements(Map<Class<?>, String> deleteStatements) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<Class<?>, String> getBulkDeleteStatements() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setBulkDeleteStatements(Map<Class<?>, String> bulkDeleteStatements) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<Class<?>, String> getSelectStatements() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setSelectStatements(Map<Class<?>, String> selectStatements) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isDbHistoryUsed() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setDbHistoryUsed(boolean isDbHistoryUsed) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setDatabaseTablePrefix(String databaseTablePrefix) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getDatabaseTablePrefix() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getDatabaseCatalog() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setDatabaseCatalog(String databaseCatalog) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getDatabaseSchema() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setDatabaseSchema(String databaseSchema) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setTablePrefixIsSchema(boolean tablePrefixIsSchema) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isTablePrefixIsSchema() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getMaxNrOfStatementsInBulkInsert() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setMaxNrOfStatementsInBulkInsert(int maxNrOfStatementsInBulkInsert) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
