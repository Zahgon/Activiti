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
package org.activiti.engine;

import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;
import javax.sql.DataSource;
import org.activiti.api.runtime.shared.identity.UserGroupManager;
import org.activiti.engine.cfg.MailServerInfo;
import org.activiti.engine.impl.asyncexecutor.AsyncExecutor;
import org.activiti.engine.impl.cfg.BeansConfigurationHelper;
import org.activiti.engine.impl.cfg.StandaloneInMemProcessEngineConfiguration;
import org.activiti.engine.impl.cfg.StandaloneProcessEngineConfiguration;
import org.activiti.engine.impl.history.HistoryLevel;
import org.activiti.engine.impl.persistence.entity.integration.IntegrationContextManager;
import org.activiti.engine.integration.IntegrationContextService;
import org.activiti.engine.runtime.Clock;

/**
 * Configuration information from which a process engine can be build.
 *
 * <p>
 * Most common is to create a process engine based on the default configuration file:
 *
 * <pre>
 * ProcessEngine processEngine = ProcessEngineConfiguration.createProcessEngineConfigurationFromResourceDefault().buildProcessEngine();
 * </pre>
 *
 * </p>
 *
 * <p>
 * To create a process engine programmatic, without a configuration file, the first option is {@link #createStandaloneProcessEngineConfiguration()}
 *
 * <pre>
 * ProcessEngine processEngine = ProcessEngineConfiguration.createStandaloneProcessEngineConfiguration().buildProcessEngine();
 * </pre>
 *
 * This creates a new process engine with all the defaults to connect to a remote h2 database (jdbc:h2:tcp://localhost/activiti) in standalone mode. Standalone mode means that Activiti will manage the
 * transactions on the JDBC connections that it creates. One transaction per service method. For a description of how to write the configuration files, see the userguide.
 * </p>
 *
 * <p>
 * The second option is great for testing: {@link #createStandalonInMemeProcessEngineConfiguration()}
 *
 * <pre>
 * ProcessEngine processEngine = ProcessEngineConfiguration.createStandaloneInMemProcessEngineConfiguration().buildProcessEngine();
 * </pre>
 *
 * This creates a new process engine with all the defaults to connect to an memory h2 database (jdbc:h2:tcp://localhost/activiti) in standalone mode. The DB schema strategy default is in this case
 * <code>create-drop</code>. Standalone mode means that Activiti will manage the transactions on the JDBC connections that it creates. One transaction per service method.
 * </p>
 *
 * <p>
 * On all forms of creating a process engine, you can first customize the configuration before calling the {@link #buildProcessEngine()} method by calling any of the setters like this:
 *
 * <pre>
 * ProcessEngine processEngine = ProcessEngineConfiguration.createProcessEngineConfigurationFromResourceDefault().setMailServerHost(&quot;gmail.com&quot;).setJdbcUsername(&quot;mickey&quot;).setJdbcPassword(&quot;mouse&quot;)
 *     .buildProcessEngine();
 * </pre>
 *
 * </p>
 *
 * @see ProcessEngines
 */
public abstract class ProcessEngineConfiguration {

    /**
     * Checks the version of the DB schema against the library when the process engine is being created and throws an exception if the versions don't match.
     */
    public static final String DB_SCHEMA_UPDATE_FALSE = "false";

    /**
     * Creates the schema when the process engine is being created and drops the schema when the process engine is being closed.
     */
    public static final String DB_SCHEMA_UPDATE_CREATE_DROP = "create-drop";

    /**
     * Upon building of the process engine, a check is performed and an update of the schema is performed if it is necessary.
     */
    public static final String DB_SCHEMA_UPDATE_TRUE = "true";

    /**
     * The tenant id indicating 'no tenant'
     */
    public static final String NO_TENANT_ID = "";

    protected String processEngineName = ProcessEngines.NAME_DEFAULT;

    protected int idBlockSize = 2500;

    protected String history = HistoryLevel.AUDIT.getKey();

    protected boolean asyncExecutorActivate;

    protected String mailServerHost = "localhost";

    // by default no name and password are provided, which
    protected String mailServerUsername;

    // means no authentication for mail server
    protected String mailServerPassword;

    protected int mailServerPort = 25;

    protected boolean useSSL;

    protected boolean useTLS;

    protected String mailServerDefaultFrom = "activiti@localhost";

    protected String mailSessionJndi;

    protected Map<String, MailServerInfo> mailServers = new HashMap<String, MailServerInfo>();

    protected Map<String, String> mailSessionsJndi = new HashMap<String, String>();

    protected String databaseType;

    protected String databaseSchemaUpdate = DB_SCHEMA_UPDATE_FALSE;

    protected String jdbcDriver = "org.h2.Driver";

    protected String jdbcUrl = "jdbc:h2:tcp://localhost/~/activiti";

    protected String jdbcUsername = "sa";

    protected String jdbcPassword = "";

    protected String dataSourceJndiName;

    protected boolean isDbHistoryUsed = true;

    protected HistoryLevel historyLevel;

    protected int jdbcMaxActiveConnections;

    protected int jdbcMaxIdleConnections;

    protected int jdbcMaxCheckoutTime;

    protected int jdbcMaxWaitTime;

    protected boolean jdbcPingEnabled;

    protected String jdbcPingQuery;

    protected int jdbcPingConnectionNotUsedFor;

    protected int jdbcDefaultTransactionIsolationLevel;

    protected DataSource dataSource;

    protected boolean transactionsExternallyManaged;

    protected String jpaPersistenceUnitName;

    protected Object jpaEntityManagerFactory;

    protected boolean jpaHandleTransaction;

    protected boolean jpaCloseEntityManager;

    protected Clock clock;

    protected AsyncExecutor asyncExecutor;

    protected boolean disableExistingStartEventSubscriptions;

    /**
     * Define the default lock time for an async job in seconds. The lock time is used when creating an async job and when it expires the async executor assumes that the job has failed. It will be
     * retried again.
     */
    protected int lockTimeAsyncJobWaitTime = 60;

    /**
     * define the default wait time for a failed job in seconds
     */
    protected int defaultFailedJobWaitTime = 10;

    /**
     * define the default wait time for a failed async job in seconds
     */
    protected int asyncFailedJobWaitTime = 10;

    /**
     * Allows configuring a database table prefix which is used for all runtime operations of the process engine. For example, if you specify a prefix named 'PRE1.', activiti will query for executions
     * in a table named 'PRE1.ACT_RU_EXECUTION_'.
     *
     * <p />
     * <strong>NOTE: the prefix is not respected by automatic database schema management. If you use {@link ProcessEngineConfiguration#DB_SCHEMA_UPDATE_CREATE_DROP} or
     * {@link ProcessEngineConfiguration#DB_SCHEMA_UPDATE_TRUE}, activiti will create the database tables using the default names, regardless of the prefix configured here.</strong>
     *
     * @since 5.9
     */
    protected String databaseTablePrefix = "";

    /**
     * Escape character for doing wildcard searches.
     *
     * This will be added at then end of queries that include for example a LIKE clause.
     * For example: SELECT * FROM table WHERE column LIKE '%\%%' ESCAPE '\';
     */
    protected String databaseWildcardEscapeCharacter;

    /**
     * database catalog to use
     */
    protected String databaseCatalog = "";

    /**
     * In some situations you want to set the schema to use for table checks / generation if the database metadata doesn't return that correctly, see https://jira.codehaus.org/browse/ACT-1220,
     * https://jira.codehaus.org/browse/ACT-1062
     */
    protected String databaseSchema;

    /**
     * Set to true in case the defined databaseTablePrefix is a schema-name, instead of an actual table name prefix. This is relevant for checking if Activiti-tables exist, the databaseTablePrefix will
     * not be used here - since the schema is taken into account already, adding a prefix for the table-check will result in wrong table-names.
     *
     * @since 5.15
     */
    protected boolean tablePrefixIsSchema;

    protected String xmlEncoding = "UTF-8";

    protected String defaultCamelContext = "camelContext";

    protected ClassLoader classLoader;

    /**
     * Either use Class.forName or ClassLoader.loadClass for class loading. See http://forums.activiti.org/content/reflectutilloadclass-and-custom- classloader
     */
    protected boolean useClassForNameClassLoading = true;

    protected ProcessEngineLifecycleListener processEngineLifecycleListener;

    protected boolean enableProcessDefinitionInfoCache = false;

    protected ActivitiEngineAgendaFactory engineAgendaFactory;

    protected boolean copyVariablesToLocalForTasks = false;

    /**
     * use one of the static createXxxx methods instead
     */
    protected ProcessEngineConfiguration() {
    }

    public abstract ProcessEngine buildProcessEngine();

    public static ProcessEngineConfiguration createProcessEngineConfigurationFromResourceDefault() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ProcessEngineConfiguration createProcessEngineConfigurationFromResource(String resource) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ProcessEngineConfiguration createProcessEngineConfigurationFromResource(String resource, String beanName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ProcessEngineConfiguration createProcessEngineConfigurationFromInputStream(InputStream inputStream) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ProcessEngineConfiguration createProcessEngineConfigurationFromInputStream(InputStream inputStream, String beanName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ProcessEngineConfiguration createStandaloneProcessEngineConfiguration() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ProcessEngineConfiguration createStandaloneInMemProcessEngineConfiguration() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public abstract RepositoryService getRepositoryService();

    public abstract RuntimeService getRuntimeService();

    public abstract TaskService getTaskService();

    public abstract HistoryService getHistoryService();

    public abstract ManagementService getManagementService();

    public abstract ProcessEngineConfiguration getProcessEngineConfiguration();

    public abstract UserGroupManager getUserGroupManager();

    public abstract IntegrationContextService getIntegrationContextService();

    public abstract IntegrationContextManager getIntegrationContextManager();

    // getters and setters
    // //////////////////////////////////////////////////////
    public String getProcessEngineName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfiguration setProcessEngineName(String processEngineName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getIdBlockSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfiguration setIdBlockSize(int idBlockSize) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getHistory() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfiguration setHistory(String history) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getMailServerHost() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfiguration setMailServerHost(String mailServerHost) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getMailServerUsername() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfiguration setMailServerUsername(String mailServerUsername) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getMailServerPassword() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfiguration setMailServerPassword(String mailServerPassword) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getMailSessionJndi() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfiguration setMailSessionJndi(String mailSessionJndi) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getMailServerPort() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfiguration setMailServerPort(int mailServerPort) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean getMailServerUseSSL() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfiguration setMailServerUseSSL(boolean useSSL) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean getMailServerUseTLS() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfiguration setMailServerUseTLS(boolean useTLS) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getMailServerDefaultFrom() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfiguration setMailServerDefaultFrom(String mailServerDefaultFrom) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public MailServerInfo getMailServer(String tenantId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<String, MailServerInfo> getMailServers() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfiguration setMailServers(Map<String, MailServerInfo> mailServers) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getMailSessionJndi(String tenantId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<String, String> getMailSessionsJndi() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfiguration setMailSessionsJndi(Map<String, String> mailSessionsJndi) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getDatabaseType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfiguration setDatabaseType(String databaseType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getDatabaseSchemaUpdate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfiguration setDatabaseSchemaUpdate(String databaseSchemaUpdate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public DataSource getDataSource() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfiguration setDataSource(DataSource dataSource) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getJdbcDriver() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfiguration setJdbcDriver(String jdbcDriver) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getJdbcUrl() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfiguration setJdbcUrl(String jdbcUrl) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getJdbcUsername() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfiguration setJdbcUsername(String jdbcUsername) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getJdbcPassword() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfiguration setJdbcPassword(String jdbcPassword) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isTransactionsExternallyManaged() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfiguration setTransactionsExternallyManaged(boolean transactionsExternallyManaged) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfiguration setDisableExistingStartEventSubscriptions(boolean disableAllPreviousStartEvents) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean shouldDisableExistingStartEventSubscriptions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoryLevel getHistoryLevel() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfiguration setHistoryLevel(HistoryLevel historyLevel) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isDbHistoryUsed() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfiguration setDbHistoryUsed(boolean isDbHistoryUsed) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getJdbcMaxActiveConnections() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfiguration setJdbcMaxActiveConnections(int jdbcMaxActiveConnections) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getJdbcMaxIdleConnections() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfiguration setJdbcMaxIdleConnections(int jdbcMaxIdleConnections) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getJdbcMaxCheckoutTime() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfiguration setJdbcMaxCheckoutTime(int jdbcMaxCheckoutTime) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getJdbcMaxWaitTime() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfiguration setJdbcMaxWaitTime(int jdbcMaxWaitTime) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isJdbcPingEnabled() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfiguration setJdbcPingEnabled(boolean jdbcPingEnabled) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getJdbcPingQuery() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfiguration setJdbcPingQuery(String jdbcPingQuery) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getJdbcPingConnectionNotUsedFor() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfiguration setJdbcPingConnectionNotUsedFor(int jdbcPingNotUsedFor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getJdbcDefaultTransactionIsolationLevel() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfiguration setJdbcDefaultTransactionIsolationLevel(int jdbcDefaultTransactionIsolationLevel) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isAsyncExecutorActivate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfiguration setAsyncExecutorActivate(boolean asyncExecutorActivate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ClassLoader getClassLoader() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfiguration setClassLoader(ClassLoader classLoader) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isUseClassForNameClassLoading() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfiguration setUseClassForNameClassLoading(boolean useClassForNameClassLoading) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Object getJpaEntityManagerFactory() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfiguration setJpaEntityManagerFactory(Object jpaEntityManagerFactory) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isJpaHandleTransaction() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfiguration setJpaHandleTransaction(boolean jpaHandleTransaction) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isJpaCloseEntityManager() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfiguration setJpaCloseEntityManager(boolean jpaCloseEntityManager) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getJpaPersistenceUnitName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfiguration setJpaPersistenceUnitName(String jpaPersistenceUnitName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getDataSourceJndiName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfiguration setDataSourceJndiName(String dataSourceJndiName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getDefaultCamelContext() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfiguration setDefaultCamelContext(String defaultCamelContext) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfiguration setProcessEngineLifecycleListener(ProcessEngineLifecycleListener processEngineLifecycleListener) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineLifecycleListener getProcessEngineLifecycleListener() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getDatabaseTablePrefix() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfiguration setDatabaseTablePrefix(String databaseTablePrefix) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfiguration setTablePrefixIsSchema(boolean tablePrefixIsSchema) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isTablePrefixIsSchema() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getDatabaseWildcardEscapeCharacter() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfiguration setDatabaseWildcardEscapeCharacter(String databaseWildcardEscapeCharacter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getDatabaseCatalog() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfiguration setDatabaseCatalog(String databaseCatalog) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getDatabaseSchema() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfiguration setDatabaseSchema(String databaseSchema) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getXmlEncoding() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfiguration setXmlEncoding(String xmlEncoding) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Clock getClock() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfiguration setClock(Clock clock) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public AsyncExecutor getAsyncExecutor() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfiguration setAsyncExecutor(AsyncExecutor asyncExecutor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getLockTimeAsyncJobWaitTime() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfiguration setLockTimeAsyncJobWaitTime(int lockTimeAsyncJobWaitTime) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getDefaultFailedJobWaitTime() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfiguration setDefaultFailedJobWaitTime(int defaultFailedJobWaitTime) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getAsyncFailedJobWaitTime() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfiguration setAsyncFailedJobWaitTime(int asyncFailedJobWaitTime) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isEnableProcessDefinitionInfoCache() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfiguration setEnableProcessDefinitionInfoCache(boolean enableProcessDefinitionInfoCache) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfiguration setCopyVariablesToLocalForTasks(boolean copyVariablesToLocalForTasks) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isCopyVariablesToLocalForTasks() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setEngineAgendaFactory(ActivitiEngineAgendaFactory engineAgendaFactory) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ActivitiEngineAgendaFactory getEngineAgendaFactory() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
