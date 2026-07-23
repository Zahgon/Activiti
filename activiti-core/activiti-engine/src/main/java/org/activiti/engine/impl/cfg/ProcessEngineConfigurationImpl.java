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
package org.activiti.engine.impl.cfg;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.el.ELResolver;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.math.BigDecimal;
import java.net.URL;
import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Properties;
import java.util.ServiceLoader;
import java.util.Set;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import javax.naming.InitialContext;
import javax.sql.DataSource;
import javax.xml.namespace.QName;
import org.activiti.api.runtime.shared.identity.UserGroupManager;
import org.activiti.core.el.CustomFunctionProvider;
import org.activiti.engine.ActivitiException;
import org.activiti.engine.DynamicBpmnService;
import org.activiti.engine.HistoryService;
import org.activiti.engine.ManagementService;
import org.activiti.engine.ProcessEngine;
import org.activiti.engine.ProcessEngineConfiguration;
import org.activiti.engine.RepositoryService;
import org.activiti.engine.RuntimeService;
import org.activiti.engine.TaskService;
import org.activiti.engine.cfg.ProcessEngineConfigurator;
import org.activiti.engine.delegate.event.ActivitiEventDispatcher;
import org.activiti.engine.delegate.event.ActivitiEventListener;
import org.activiti.engine.delegate.event.ActivitiEventType;
import org.activiti.engine.delegate.event.impl.ActivitiEventDispatcherImpl;
import org.activiti.engine.impl.DynamicBpmnServiceImpl;
import org.activiti.engine.impl.HistoryServiceImpl;
import org.activiti.engine.impl.ManagementServiceImpl;
import org.activiti.engine.impl.ProcessDefinitionHelper;
import org.activiti.engine.impl.ProcessEngineImpl;
import org.activiti.engine.impl.RepositoryServiceImpl;
import org.activiti.engine.impl.RuntimeServiceImpl;
import org.activiti.engine.impl.ServiceImpl;
import org.activiti.engine.impl.TaskServiceImpl;
import org.activiti.engine.impl.agenda.DefaultActivitiEngineAgendaFactory;
import org.activiti.engine.impl.asyncexecutor.AsyncExecutor;
import org.activiti.engine.impl.asyncexecutor.DefaultAsyncJobExecutor;
import org.activiti.engine.impl.asyncexecutor.DefaultJobManager;
import org.activiti.engine.impl.asyncexecutor.ExecuteAsyncRunnableFactory;
import org.activiti.engine.impl.asyncexecutor.JobManager;
import org.activiti.engine.impl.bpmn.data.ItemInstance;
import org.activiti.engine.impl.bpmn.deployer.BpmnDeployer;
import org.activiti.engine.impl.bpmn.deployer.BpmnDeploymentHelper;
import org.activiti.engine.impl.bpmn.deployer.CachingAndArtifactsManager;
import org.activiti.engine.impl.bpmn.deployer.EventSubscriptionManager;
import org.activiti.engine.impl.bpmn.deployer.ParsedDeploymentBuilderFactory;
import org.activiti.engine.impl.bpmn.deployer.TimerManager;
import org.activiti.engine.impl.bpmn.listener.ListenerNotificationHelper;
import org.activiti.engine.impl.bpmn.parser.BpmnParseHandlers;
import org.activiti.engine.impl.bpmn.parser.BpmnParser;
import org.activiti.engine.impl.bpmn.parser.factory.AbstractBehaviorFactory;
import org.activiti.engine.impl.bpmn.parser.factory.ActivityBehaviorFactory;
import org.activiti.engine.impl.bpmn.parser.factory.DefaultActivityBehaviorFactory;
import org.activiti.engine.impl.bpmn.parser.factory.DefaultListenerFactory;
import org.activiti.engine.impl.bpmn.parser.factory.ListenerFactory;
import org.activiti.engine.impl.bpmn.parser.handler.AdhocSubProcessParseHandler;
import org.activiti.engine.impl.bpmn.parser.handler.BoundaryEventParseHandler;
import org.activiti.engine.impl.bpmn.parser.handler.BusinessRuleParseHandler;
import org.activiti.engine.impl.bpmn.parser.handler.CallActivityParseHandler;
import org.activiti.engine.impl.bpmn.parser.handler.CancelEventDefinitionParseHandler;
import org.activiti.engine.impl.bpmn.parser.handler.CompensateEventDefinitionParseHandler;
import org.activiti.engine.impl.bpmn.parser.handler.EndEventParseHandler;
import org.activiti.engine.impl.bpmn.parser.handler.ErrorEventDefinitionParseHandler;
import org.activiti.engine.impl.bpmn.parser.handler.EventBasedGatewayParseHandler;
import org.activiti.engine.impl.bpmn.parser.handler.EventSubProcessParseHandler;
import org.activiti.engine.impl.bpmn.parser.handler.ExclusiveGatewayParseHandler;
import org.activiti.engine.impl.bpmn.parser.handler.InclusiveGatewayParseHandler;
import org.activiti.engine.impl.bpmn.parser.handler.IntermediateCatchEventParseHandler;
import org.activiti.engine.impl.bpmn.parser.handler.IntermediateThrowEventParseHandler;
import org.activiti.engine.impl.bpmn.parser.handler.LinkEventDefinitionParseHandler;
import org.activiti.engine.impl.bpmn.parser.handler.ManualTaskParseHandler;
import org.activiti.engine.impl.bpmn.parser.handler.MessageEventDefinitionParseHandler;
import org.activiti.engine.impl.bpmn.parser.handler.ParallelGatewayParseHandler;
import org.activiti.engine.impl.bpmn.parser.handler.ProcessParseHandler;
import org.activiti.engine.impl.bpmn.parser.handler.ReceiveTaskParseHandler;
import org.activiti.engine.impl.bpmn.parser.handler.ScriptTaskParseHandler;
import org.activiti.engine.impl.bpmn.parser.handler.SendTaskParseHandler;
import org.activiti.engine.impl.bpmn.parser.handler.SequenceFlowParseHandler;
import org.activiti.engine.impl.bpmn.parser.handler.ServiceTaskParseHandler;
import org.activiti.engine.impl.bpmn.parser.handler.SignalEventDefinitionParseHandler;
import org.activiti.engine.impl.bpmn.parser.handler.StartEventParseHandler;
import org.activiti.engine.impl.bpmn.parser.handler.SubProcessParseHandler;
import org.activiti.engine.impl.bpmn.parser.handler.TaskParseHandler;
import org.activiti.engine.impl.bpmn.parser.handler.TimerEventDefinitionParseHandler;
import org.activiti.engine.impl.bpmn.parser.handler.TransactionParseHandler;
import org.activiti.engine.impl.bpmn.parser.handler.UserTaskParseHandler;
import org.activiti.engine.impl.bpmn.webservice.MessageInstance;
import org.activiti.engine.impl.calendar.BusinessCalendarManager;
import org.activiti.engine.impl.calendar.CycleBusinessCalendar;
import org.activiti.engine.impl.calendar.DueDateBusinessCalendar;
import org.activiti.engine.impl.calendar.DurationBusinessCalendar;
import org.activiti.engine.impl.calendar.MapBusinessCalendarManager;
import org.activiti.engine.impl.cfg.standalone.StandaloneMybatisTransactionContextFactory;
import org.activiti.engine.impl.cmd.ValidateExecutionRelatedEntityCountCfgCmd;
import org.activiti.engine.impl.db.DbIdGenerator;
import org.activiti.engine.impl.db.DbSqlSessionFactory;
import org.activiti.engine.impl.db.IbatisVariableTypeHandler;
import org.activiti.engine.impl.delegate.invocation.DefaultDelegateInterceptor;
import org.activiti.engine.impl.el.ExpressionManager;
import org.activiti.engine.impl.event.CompensationEventHandler;
import org.activiti.engine.impl.event.EventHandler;
import org.activiti.engine.impl.event.EventSubscriptionPayloadMappingProvider;
import org.activiti.engine.impl.event.MessageEventHandler;
import org.activiti.engine.impl.event.SignalEventHandler;
import org.activiti.engine.impl.event.logger.EventLogger;
import org.activiti.engine.impl.history.DefaultHistoryManager;
import org.activiti.engine.impl.history.HistoryLevel;
import org.activiti.engine.impl.history.HistoryManager;
import org.activiti.engine.impl.interceptor.CommandConfig;
import org.activiti.engine.impl.interceptor.CommandContextFactory;
import org.activiti.engine.impl.interceptor.CommandContextInterceptor;
import org.activiti.engine.impl.interceptor.CommandExecutor;
import org.activiti.engine.impl.interceptor.CommandInterceptor;
import org.activiti.engine.impl.interceptor.CommandInvoker;
import org.activiti.engine.impl.interceptor.DebugCommandInvoker;
import org.activiti.engine.impl.interceptor.DelegateInterceptor;
import org.activiti.engine.impl.interceptor.LogInterceptor;
import org.activiti.engine.impl.interceptor.SessionFactory;
import org.activiti.engine.impl.interceptor.TransactionContextInterceptor;
import org.activiti.engine.impl.jobexecutor.AsyncContinuationJobHandler;
import org.activiti.engine.impl.jobexecutor.DefaultFailedJobCommandFactory;
import org.activiti.engine.impl.jobexecutor.FailedJobCommandFactory;
import org.activiti.engine.impl.jobexecutor.JobHandler;
import org.activiti.engine.impl.jobexecutor.ProcessEventJobHandler;
import org.activiti.engine.impl.jobexecutor.TimerActivateProcessDefinitionHandler;
import org.activiti.engine.impl.jobexecutor.TimerStartEventJobHandler;
import org.activiti.engine.impl.jobexecutor.TimerSuspendProcessDefinitionHandler;
import org.activiti.engine.impl.jobexecutor.TriggerTimerEventJobHandler;
import org.activiti.engine.impl.persistence.GenericManagerFactory;
import org.activiti.engine.impl.persistence.cache.EntityCache;
import org.activiti.engine.impl.persistence.cache.EntityCacheImpl;
import org.activiti.engine.impl.persistence.deploy.DefaultDeploymentCache;
import org.activiti.engine.impl.persistence.deploy.Deployer;
import org.activiti.engine.impl.persistence.deploy.DeploymentCache;
import org.activiti.engine.impl.persistence.deploy.DeploymentManager;
import org.activiti.engine.impl.persistence.deploy.ProcessDefinitionCacheEntry;
import org.activiti.engine.impl.persistence.deploy.ProcessDefinitionInfoCache;
import org.activiti.engine.impl.persistence.entity.AttachmentEntityManager;
import org.activiti.engine.impl.persistence.entity.AttachmentEntityManagerImpl;
import org.activiti.engine.impl.persistence.entity.ByteArrayEntityManager;
import org.activiti.engine.impl.persistence.entity.ByteArrayEntityManagerImpl;
import org.activiti.engine.impl.persistence.entity.CommentEntityManager;
import org.activiti.engine.impl.persistence.entity.CommentEntityManagerImpl;
import org.activiti.engine.impl.persistence.entity.DeadLetterJobEntityManager;
import org.activiti.engine.impl.persistence.entity.DeadLetterJobEntityManagerImpl;
import org.activiti.engine.impl.persistence.entity.DeploymentEntityManager;
import org.activiti.engine.impl.persistence.entity.DeploymentEntityManagerImpl;
import org.activiti.engine.impl.persistence.entity.EventLogEntryEntityManager;
import org.activiti.engine.impl.persistence.entity.EventLogEntryEntityManagerImpl;
import org.activiti.engine.impl.persistence.entity.EventSubscriptionEntityManager;
import org.activiti.engine.impl.persistence.entity.EventSubscriptionEntityManagerImpl;
import org.activiti.engine.impl.persistence.entity.ExecutionEntityManager;
import org.activiti.engine.impl.persistence.entity.ExecutionEntityManagerImpl;
import org.activiti.engine.impl.persistence.entity.HistoricActivityInstanceEntityManager;
import org.activiti.engine.impl.persistence.entity.HistoricActivityInstanceEntityManagerImpl;
import org.activiti.engine.impl.persistence.entity.HistoricDetailEntityManager;
import org.activiti.engine.impl.persistence.entity.HistoricDetailEntityManagerImpl;
import org.activiti.engine.impl.persistence.entity.HistoricIdentityLinkEntityManager;
import org.activiti.engine.impl.persistence.entity.HistoricIdentityLinkEntityManagerImpl;
import org.activiti.engine.impl.persistence.entity.HistoricProcessInstanceEntityManager;
import org.activiti.engine.impl.persistence.entity.HistoricProcessInstanceEntityManagerImpl;
import org.activiti.engine.impl.persistence.entity.HistoricTaskInstanceEntityManager;
import org.activiti.engine.impl.persistence.entity.HistoricTaskInstanceEntityManagerImpl;
import org.activiti.engine.impl.persistence.entity.HistoricVariableInstanceEntityManager;
import org.activiti.engine.impl.persistence.entity.HistoricVariableInstanceEntityManagerImpl;
import org.activiti.engine.impl.persistence.entity.IdentityLinkEntityManager;
import org.activiti.engine.impl.persistence.entity.IdentityLinkEntityManagerImpl;
import org.activiti.engine.impl.persistence.entity.JobEntityManager;
import org.activiti.engine.impl.persistence.entity.JobEntityManagerImpl;
import org.activiti.engine.impl.persistence.entity.ModelEntityManager;
import org.activiti.engine.impl.persistence.entity.ModelEntityManagerImpl;
import org.activiti.engine.impl.persistence.entity.ProcessDefinitionEntityManager;
import org.activiti.engine.impl.persistence.entity.ProcessDefinitionEntityManagerImpl;
import org.activiti.engine.impl.persistence.entity.ProcessDefinitionInfoEntityManager;
import org.activiti.engine.impl.persistence.entity.ProcessDefinitionInfoEntityManagerImpl;
import org.activiti.engine.impl.persistence.entity.PropertyEntityManager;
import org.activiti.engine.impl.persistence.entity.PropertyEntityManagerImpl;
import org.activiti.engine.impl.persistence.entity.ResourceEntityManager;
import org.activiti.engine.impl.persistence.entity.ResourceEntityManagerImpl;
import org.activiti.engine.impl.persistence.entity.SuspendedJobEntityManager;
import org.activiti.engine.impl.persistence.entity.SuspendedJobEntityManagerImpl;
import org.activiti.engine.impl.persistence.entity.TableDataManager;
import org.activiti.engine.impl.persistence.entity.TableDataManagerImpl;
import org.activiti.engine.impl.persistence.entity.TaskEntityManager;
import org.activiti.engine.impl.persistence.entity.TaskEntityManagerImpl;
import org.activiti.engine.impl.persistence.entity.TimerJobEntityManager;
import org.activiti.engine.impl.persistence.entity.TimerJobEntityManagerImpl;
import org.activiti.engine.impl.persistence.entity.VariableInstanceEntityManager;
import org.activiti.engine.impl.persistence.entity.VariableInstanceEntityManagerImpl;
import org.activiti.engine.impl.persistence.entity.data.AttachmentDataManager;
import org.activiti.engine.impl.persistence.entity.data.ByteArrayDataManager;
import org.activiti.engine.impl.persistence.entity.data.CommentDataManager;
import org.activiti.engine.impl.persistence.entity.data.DeadLetterJobDataManager;
import org.activiti.engine.impl.persistence.entity.data.DeploymentDataManager;
import org.activiti.engine.impl.persistence.entity.data.EventLogEntryDataManager;
import org.activiti.engine.impl.persistence.entity.data.EventSubscriptionDataManager;
import org.activiti.engine.impl.persistence.entity.data.ExecutionDataManager;
import org.activiti.engine.impl.persistence.entity.data.HistoricActivityInstanceDataManager;
import org.activiti.engine.impl.persistence.entity.data.HistoricDetailDataManager;
import org.activiti.engine.impl.persistence.entity.data.HistoricIdentityLinkDataManager;
import org.activiti.engine.impl.persistence.entity.data.HistoricProcessInstanceDataManager;
import org.activiti.engine.impl.persistence.entity.data.HistoricTaskInstanceDataManager;
import org.activiti.engine.impl.persistence.entity.data.HistoricVariableInstanceDataManager;
import org.activiti.engine.impl.persistence.entity.data.IdentityLinkDataManager;
import org.activiti.engine.impl.persistence.entity.data.JobDataManager;
import org.activiti.engine.impl.persistence.entity.data.ModelDataManager;
import org.activiti.engine.impl.persistence.entity.data.ProcessDefinitionDataManager;
import org.activiti.engine.impl.persistence.entity.data.ProcessDefinitionInfoDataManager;
import org.activiti.engine.impl.persistence.entity.data.PropertyDataManager;
import org.activiti.engine.impl.persistence.entity.data.ResourceDataManager;
import org.activiti.engine.impl.persistence.entity.data.SuspendedJobDataManager;
import org.activiti.engine.impl.persistence.entity.data.TaskDataManager;
import org.activiti.engine.impl.persistence.entity.data.TimerJobDataManager;
import org.activiti.engine.impl.persistence.entity.data.VariableInstanceDataManager;
import org.activiti.engine.impl.persistence.entity.data.impl.MybatisAttachmentDataManager;
import org.activiti.engine.impl.persistence.entity.data.impl.MybatisByteArrayDataManager;
import org.activiti.engine.impl.persistence.entity.data.impl.MybatisCommentDataManager;
import org.activiti.engine.impl.persistence.entity.data.impl.MybatisDeadLetterJobDataManager;
import org.activiti.engine.impl.persistence.entity.data.impl.MybatisDeploymentDataManager;
import org.activiti.engine.impl.persistence.entity.data.impl.MybatisEventLogEntryDataManager;
import org.activiti.engine.impl.persistence.entity.data.impl.MybatisEventSubscriptionDataManager;
import org.activiti.engine.impl.persistence.entity.data.impl.MybatisExecutionDataManager;
import org.activiti.engine.impl.persistence.entity.data.impl.MybatisHistoricActivityInstanceDataManager;
import org.activiti.engine.impl.persistence.entity.data.impl.MybatisHistoricDetailDataManager;
import org.activiti.engine.impl.persistence.entity.data.impl.MybatisHistoricIdentityLinkDataManager;
import org.activiti.engine.impl.persistence.entity.data.impl.MybatisHistoricProcessInstanceDataManager;
import org.activiti.engine.impl.persistence.entity.data.impl.MybatisHistoricTaskInstanceDataManager;
import org.activiti.engine.impl.persistence.entity.data.impl.MybatisHistoricVariableInstanceDataManager;
import org.activiti.engine.impl.persistence.entity.data.impl.MybatisIdentityLinkDataManager;
import org.activiti.engine.impl.persistence.entity.data.impl.MybatisJobDataManager;
import org.activiti.engine.impl.persistence.entity.data.impl.MybatisModelDataManager;
import org.activiti.engine.impl.persistence.entity.data.impl.MybatisProcessDefinitionDataManager;
import org.activiti.engine.impl.persistence.entity.data.impl.MybatisProcessDefinitionInfoDataManager;
import org.activiti.engine.impl.persistence.entity.data.impl.MybatisPropertyDataManager;
import org.activiti.engine.impl.persistence.entity.data.impl.MybatisResourceDataManager;
import org.activiti.engine.impl.persistence.entity.data.impl.MybatisSuspendedJobDataManager;
import org.activiti.engine.impl.persistence.entity.data.impl.MybatisTaskDataManager;
import org.activiti.engine.impl.persistence.entity.data.impl.MybatisTimerJobDataManager;
import org.activiti.engine.impl.persistence.entity.data.impl.MybatisVariableInstanceDataManager;
import org.activiti.engine.impl.persistence.entity.data.integration.IntegrationContextDataManager;
import org.activiti.engine.impl.persistence.entity.data.integration.MybatisIntegrationContextDataManager;
import org.activiti.engine.impl.persistence.entity.integration.IntegrationContextManager;
import org.activiti.engine.impl.persistence.entity.integration.IntegrationContextManagerImpl;
import org.activiti.engine.impl.scripting.BeansResolverFactory;
import org.activiti.engine.impl.scripting.ResolverFactory;
import org.activiti.engine.impl.scripting.ScriptBindingsFactory;
import org.activiti.engine.impl.scripting.ScriptingEngines;
import org.activiti.engine.impl.scripting.VariableScopeResolverFactory;
import org.activiti.engine.impl.util.DefaultClockImpl;
import org.activiti.engine.impl.util.IoUtil;
import org.activiti.engine.impl.util.ProcessInstanceHelper;
import org.activiti.engine.impl.util.ReflectUtil;
import org.activiti.engine.impl.variable.BigDecimalType;
import org.activiti.engine.impl.variable.BooleanType;
import org.activiti.engine.impl.variable.ByteArrayType;
import org.activiti.engine.impl.variable.CustomObjectType;
import org.activiti.engine.impl.variable.DateType;
import org.activiti.engine.impl.variable.DefaultVariableTypes;
import org.activiti.engine.impl.variable.DoubleType;
import org.activiti.engine.impl.variable.EntityManagerSession;
import org.activiti.engine.impl.variable.EntityManagerSessionFactory;
import org.activiti.engine.impl.variable.IntegerType;
import org.activiti.engine.impl.variable.JPAEntityListVariableType;
import org.activiti.engine.impl.variable.JPAEntityVariableType;
import org.activiti.engine.impl.variable.JodaDateTimeType;
import org.activiti.engine.impl.variable.JodaDateType;
import org.activiti.engine.impl.variable.JsonType;
import org.activiti.engine.impl.variable.JsonTypeConverter;
import org.activiti.engine.impl.variable.LocalDateTimeType;
import org.activiti.engine.impl.variable.LocalDateType;
import org.activiti.engine.impl.variable.LongJsonType;
import org.activiti.engine.impl.variable.LongStringType;
import org.activiti.engine.impl.variable.LongType;
import org.activiti.engine.impl.variable.NullType;
import org.activiti.engine.impl.variable.SerializableType;
import org.activiti.engine.impl.variable.ShortType;
import org.activiti.engine.impl.variable.StringType;
import org.activiti.engine.impl.variable.UUIDType;
import org.activiti.engine.impl.variable.VariableType;
import org.activiti.engine.impl.variable.VariableTypes;
import org.activiti.engine.integration.IntegrationContextService;
import org.activiti.engine.integration.IntegrationContextServiceImpl;
import org.activiti.engine.parse.BpmnParseHandler;
import org.activiti.engine.runtime.Clock;
import org.activiti.validation.ProcessValidator;
import org.activiti.validation.ProcessValidatorFactory;
import org.apache.ibatis.builder.xml.XMLConfigBuilder;
import org.apache.ibatis.builder.xml.XMLMapperBuilder;
import org.apache.ibatis.datasource.pooled.PooledDataSource;
import org.apache.ibatis.mapping.Environment;
import org.apache.ibatis.session.Configuration;
import org.apache.ibatis.session.SqlSessionFactory;
import org.apache.ibatis.session.defaults.DefaultSqlSessionFactory;
import org.apache.ibatis.transaction.TransactionFactory;
import org.apache.ibatis.transaction.jdbc.JdbcTransactionFactory;
import org.apache.ibatis.transaction.managed.ManagedTransactionFactory;
import org.apache.ibatis.type.JdbcType;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public abstract class ProcessEngineConfigurationImpl extends ProcessEngineConfiguration {

    private static Logger log = LoggerFactory.getLogger(ProcessEngineConfigurationImpl.class);

    public static final String DB_SCHEMA_UPDATE_CREATE = "create";

    public static final String DB_SCHEMA_UPDATE_DROP_CREATE = "drop-create";

    public static final String DEFAULT_WS_SYNC_FACTORY = "org.activiti.engine.impl.webservice.CxfWebServiceClientFactory";

    public static final String DEFAULT_MYBATIS_MAPPING_FILE = "org/activiti/db/mapping/mappings.xml";

    public static final int DEFAULT_GENERIC_MAX_LENGTH_STRING = 4000;

    public static final int DEFAULT_ORACLE_MAX_LENGTH_STRING = 2000;

    // SERVICES /////////////////////////////////////////////////////////////////
    protected RepositoryService repositoryService = new RepositoryServiceImpl();

    protected RuntimeService runtimeService = new RuntimeServiceImpl();

    protected HistoryService historyService = new HistoryServiceImpl(this);

    protected TaskService taskService = new TaskServiceImpl(this);

    protected ManagementService managementService = new ManagementServiceImpl();

    protected DynamicBpmnService dynamicBpmnService = new DynamicBpmnServiceImpl(this);

    protected UserGroupManager userGroupManager;

    private IntegrationContextService integrationContextService;

    // COMMAND EXECUTORS ////////////////////////////////////////////////////////
    protected CommandConfig defaultCommandConfig;

    protected CommandConfig schemaCommandConfig;

    protected CommandInterceptor commandInvoker;

    /**
     * the configurable list which will be {@link #initInterceptorChain(java.util.List) processed} to build the {@link #commandExecutor}
     */
    protected List<CommandInterceptor> customPreCommandInterceptors;

    protected List<CommandInterceptor> customPostCommandInterceptors;

    protected List<CommandInterceptor> commandInterceptors;

    /**
     * this will be initialized during the configurationComplete()
     */
    protected CommandExecutor commandExecutor;

    // DATA MANAGERS /////////////////////////////////////////////////////////////
    protected AttachmentDataManager attachmentDataManager;

    protected ByteArrayDataManager byteArrayDataManager;

    protected CommentDataManager commentDataManager;

    protected DeploymentDataManager deploymentDataManager;

    protected EventLogEntryDataManager eventLogEntryDataManager;

    protected EventSubscriptionDataManager eventSubscriptionDataManager;

    protected ExecutionDataManager executionDataManager;

    protected HistoricActivityInstanceDataManager historicActivityInstanceDataManager;

    protected HistoricDetailDataManager historicDetailDataManager;

    protected HistoricIdentityLinkDataManager historicIdentityLinkDataManager;

    protected HistoricProcessInstanceDataManager historicProcessInstanceDataManager;

    protected HistoricTaskInstanceDataManager historicTaskInstanceDataManager;

    protected HistoricVariableInstanceDataManager historicVariableInstanceDataManager;

    protected IdentityLinkDataManager identityLinkDataManager;

    protected JobDataManager jobDataManager;

    protected TimerJobDataManager timerJobDataManager;

    protected SuspendedJobDataManager suspendedJobDataManager;

    protected DeadLetterJobDataManager deadLetterJobDataManager;

    protected ModelDataManager modelDataManager;

    protected ProcessDefinitionDataManager processDefinitionDataManager;

    protected ProcessDefinitionInfoDataManager processDefinitionInfoDataManager;

    protected PropertyDataManager propertyDataManager;

    protected ResourceDataManager resourceDataManager;

    protected TaskDataManager taskDataManager;

    protected VariableInstanceDataManager variableInstanceDataManager;

    private IntegrationContextDataManager integrationContextDataManager;

    // ENTITY MANAGERS ///////////////////////////////////////////////////////////
    protected AttachmentEntityManager attachmentEntityManager;

    protected ByteArrayEntityManager byteArrayEntityManager;

    protected CommentEntityManager commentEntityManager;

    protected DeploymentEntityManager deploymentEntityManager;

    protected EventLogEntryEntityManager eventLogEntryEntityManager;

    protected EventSubscriptionEntityManager eventSubscriptionEntityManager;

    protected ExecutionEntityManager executionEntityManager;

    protected HistoricActivityInstanceEntityManager historicActivityInstanceEntityManager;

    protected HistoricDetailEntityManager historicDetailEntityManager;

    protected HistoricIdentityLinkEntityManager historicIdentityLinkEntityManager;

    protected HistoricProcessInstanceEntityManager historicProcessInstanceEntityManager;

    protected HistoricTaskInstanceEntityManager historicTaskInstanceEntityManager;

    protected HistoricVariableInstanceEntityManager historicVariableInstanceEntityManager;

    protected IdentityLinkEntityManager identityLinkEntityManager;

    protected JobEntityManager jobEntityManager;

    protected TimerJobEntityManager timerJobEntityManager;

    protected SuspendedJobEntityManager suspendedJobEntityManager;

    protected DeadLetterJobEntityManager deadLetterJobEntityManager;

    protected ModelEntityManager modelEntityManager;

    protected ProcessDefinitionEntityManager processDefinitionEntityManager;

    protected ProcessDefinitionInfoEntityManager processDefinitionInfoEntityManager;

    protected PropertyEntityManager propertyEntityManager;

    protected ResourceEntityManager resourceEntityManager;

    protected TableDataManager tableDataManager;

    protected TaskEntityManager taskEntityManager;

    protected VariableInstanceEntityManager variableInstanceEntityManager;

    private IntegrationContextManager integrationContextManager;

    private EventSubscriptionPayloadMappingProvider eventSubscriptionPayloadMappingProvider = new EventSubscriptionPayloadMappingProvider() {
    };

    // History Manager
    protected HistoryManager historyManager;

    // Job Manager
    protected JobManager jobManager;

    // SESSION FACTORIES /////////////////////////////////////////////////////////
    protected List<SessionFactory> customSessionFactories;

    protected DbSqlSessionFactory dbSqlSessionFactory;

    protected Map<Class<?>, SessionFactory> sessionFactories;

    // CONFIGURATORS ////////////////////////////////////////////////////////////
    // Enabled by default. In certain environments this should be set to false (eg osgi)
    protected boolean enableConfiguratorServiceLoader = true;

    // The injected configurators
    protected List<ProcessEngineConfigurator> configurators;

    // Including auto-discovered configurators
    protected List<ProcessEngineConfigurator> allConfigurators;

    // DEPLOYERS //////////////////////////////////////////////////////////////////
    protected BpmnDeployer bpmnDeployer;

    protected BpmnParser bpmnParser;

    protected ParsedDeploymentBuilderFactory parsedDeploymentBuilderFactory;

    protected TimerManager timerManager;

    protected EventSubscriptionManager eventSubscriptionManager;

    protected BpmnDeploymentHelper bpmnDeploymentHelper;

    protected CachingAndArtifactsManager cachingAndArtifactsManager;

    protected List<Deployer> customPreDeployers;

    protected List<Deployer> customPostDeployers;

    protected List<Deployer> deployers;

    protected DeploymentManager deploymentManager;

    // By default, no limit
    protected int processDefinitionCacheLimit = -1;

    protected DeploymentCache<ProcessDefinitionCacheEntry> processDefinitionCache;

    // By default, no limit
    protected int processDefinitionInfoCacheLimit = -1;

    protected ProcessDefinitionInfoCache processDefinitionInfoCache;

    protected int knowledgeBaseCacheLimit = -1;

    protected DeploymentCache<Object> knowledgeBaseCache;

    // JOB EXECUTOR /////////////////////////////////////////////////////////////
    protected List<JobHandler> customJobHandlers;

    protected Map<String, JobHandler> jobHandlers;

    // HELPERS //////////////////////////////////////////////////////////////////
    protected ProcessInstanceHelper processInstanceHelper;

    protected ListenerNotificationHelper listenerNotificationHelper;

    // ASYNC EXECUTOR ///////////////////////////////////////////////////////////
    /**
     * The number of retries for a job.
     */
    protected int asyncExecutorNumberOfRetries = 3;

    /**
     * The minimal number of threads that are kept alive in the threadpool for job
     * execution. Default value = 2. (This property is only applicable when using
     * the {@link DefaultAsyncJobExecutor}).
     */
    protected int asyncExecutorCorePoolSize = 2;

    /**
     * The maximum number of threads that are created in the threadpool for job
     * execution. Default value = 10. (This property is only applicable when using
     * the {@link DefaultAsyncJobExecutor}).
     */
    protected int asyncExecutorMaxPoolSize = 10;

    /**
     * The time (in milliseconds) a thread used for job execution must be kept
     * alive before it is destroyed. Default setting is 5 seconds. Having a
     * setting > 0 takes resources, but in the case of many job executions it
     * avoids creating new threads all the time. If 0, threads will be destroyed
     * after they've been used for job execution.
     *
     * (This property is only applicable when using the
     * {@link DefaultAsyncJobExecutor}).
     */
    protected long asyncExecutorThreadKeepAliveTime = 5000L;

    /**
     * The size of the queue on which jobs to be executed are placed, before they
     * are actually executed. Default value = 100. (This property is only
     * applicable when using the {@link DefaultAsyncJobExecutor}).
     */
    protected int asyncExecutorThreadPoolQueueSize = 100;

    /**
     * The queue onto which jobs will be placed before they are actually executed.
     * Threads form the async executor threadpool will take work from this queue.
     *
     * By default null. If null, an {@link ArrayBlockingQueue} will be created of
     * size {@link #asyncExecutorThreadPoolQueueSize}.
     *
     * When the queue is full, the job will be executed by the calling thread
     * (ThreadPoolExecutor.CallerRunsPolicy())
     *
     * (This property is only applicable when using the
     * {@link DefaultAsyncJobExecutor}).
     */
    protected BlockingQueue<Runnable> asyncExecutorThreadPoolQueue;

    /**
     * The time (in seconds) that is waited to gracefully shut down the threadpool
     * used for job execution when the a shutdown on the executor (or process
     * engine) is requested. Default value = 60.
     *
     * (This property is only applicable when using the
     * {@link DefaultAsyncJobExecutor}).
     */
    protected long asyncExecutorSecondsToWaitOnShutdown = 60L;

    /**
     * The number of timer jobs that are acquired during one query (before a job
     * is executed, an acquirement thread fetches jobs from the database and puts
     * them on the queue).
     *
     * Default value = 1, as this lowers the potential on optimistic locking
     * exceptions. Change this value if you know what you are doing.
     *
     * (This property is only applicable when using the
     * {@link DefaultAsyncJobExecutor}).
     */
    protected int asyncExecutorMaxTimerJobsPerAcquisition = 1;

    /**
     * The number of async jobs that are acquired during one query (before a job
     * is executed, an acquirement thread fetches jobs from the database and puts
     * them on the queue).
     *
     * Default value = 1, as this lowers the potential on optimistic locking
     * exceptions. Change this value if you know what you are doing.
     *
     * (This property is only applicable when using the
     * {@link DefaultAsyncJobExecutor}).
     */
    protected int asyncExecutorMaxAsyncJobsDuePerAcquisition = 1;

    /**
     * The time (in milliseconds) the timer acquisition thread will wait to
     * execute the next acquirement query. This happens when no new timer jobs
     * were found or when less timer jobs have been fetched than set in
     * {@link #asyncExecutorMaxTimerJobsPerAcquisition}. Default value = 10
     * seconds.
     *
     * (This property is only applicable when using the
     * {@link DefaultAsyncJobExecutor}).
     */
    protected int asyncExecutorDefaultTimerJobAcquireWaitTime = 10 * 1000;

    /**
     * The time (in milliseconds) the async job acquisition thread will wait to
     * execute the next acquirement query. This happens when no new async jobs
     * were found or when less async jobs have been fetched than set in
     * {@link #asyncExecutorMaxAsyncJobsDuePerAcquisition}. Default value = 10
     * seconds.
     *
     * (This property is only applicable when using the
     * {@link DefaultAsyncJobExecutor}).
     */
    protected int asyncExecutorDefaultAsyncJobAcquireWaitTime = 10 * 1000;

    /**
     * The time (in milliseconds) the async job (both timer and async continuations) acquisition thread will
     * wait when the queueu is full to execute the next query. By default set to 0 (for backwards compatibility)
     */
    protected int asyncExecutorDefaultQueueSizeFullWaitTime = 0;

    /**
     * When a job is acquired, it is locked so other async executors can't lock
     * and execute it. While doing this, the 'name' of the lock owner is written
     * into a column of the job.
     *
     * By default, a random UUID will be generated when the executor is created.
     *
     * It is important that each async executor instance in a cluster of Activiti
     * engines has a different name!
     *
     * (This property is only applicable when using the
     * {@link DefaultAsyncJobExecutor}).
     */
    protected String asyncExecutorLockOwner;

    /**
     * The amount of time (in milliseconds) a timer job is locked when acquired by
     * the async executor. During this period of time, no other async executor
     * will try to acquire and lock this job.
     *
     * Default value = 5 minutes;
     *
     * (This property is only applicable when using the
     * {@link DefaultAsyncJobExecutor}).
     */
    protected int asyncExecutorTimerLockTimeInMillis = 5 * 60 * 1000;

    /**
     * The amount of time (in milliseconds) an async job is locked when acquired
     * by the async executor. During this period of time, no other async executor
     * will try to acquire and lock this job.
     *
     * Default value = 5 minutes;
     *
     * (This property is only applicable when using the
     * {@link DefaultAsyncJobExecutor}).
     */
    protected int asyncExecutorAsyncJobLockTimeInMillis = 5 * 60 * 1000;

    /**
     * The amount of time (in milliseconds) that is between two consecutive checks
     * of 'expired jobs'. Expired jobs are jobs that were locked (a lock owner + time
     * was written by some executor, but the job was never completed).
     *
     * During such a check, jobs that are expired are again made available,
     * meaning the lock owner and lock time will be removed. Other executors
     * will now be able to pick it up.
     *
     * A job is deemed expired if the lock time is before the current date.
     *
     * By default one minute.
     */
    protected int asyncExecutorResetExpiredJobsInterval = 60 * 1000;

    /**
     * The {@link AsyncExecutor} has a 'cleanup' thread that resets expired jobs
     * so they can be re-acquired by other executors. This setting defines the size
     * of the page being used when fetching these expired jobs.
     */
    protected int asyncExecutorResetExpiredJobsPageSize = 3;

    /**
     * Experimental!
     *
     * Set this to true when using the message queue based job executor.
     */
    protected boolean asyncExecutorMessageQueueMode;

    /**
     * Allows to define a custom factory for creating the {@link Runnable} that is executed by the async executor.
     *
     * (This property is only applicable when using the {@link DefaultAsyncJobExecutor}).
     */
    protected ExecuteAsyncRunnableFactory asyncExecutorExecuteAsyncRunnableFactory;

    // MYBATIS SQL SESSION FACTORY //////////////////////////////////////////////
    protected SqlSessionFactory sqlSessionFactory;

    protected TransactionFactory transactionFactory;

    protected Set<Class<?>> customMybatisMappers;

    protected Set<String> customMybatisXMLMappers;

    // ID GENERATOR ///////////////////////////////////////////////////////////////
    protected IdGenerator idGenerator;

    protected DataSource idGeneratorDataSource;

    protected String idGeneratorDataSourceJndiName;

    // BPMN PARSER //////////////////////////////////////////////////////////////
    protected List<BpmnParseHandler> preBpmnParseHandlers;

    protected List<BpmnParseHandler> postBpmnParseHandlers;

    protected List<BpmnParseHandler> customDefaultBpmnParseHandlers;

    protected ActivityBehaviorFactory activityBehaviorFactory;

    protected ListenerFactory listenerFactory;

    protected BpmnParseFactory bpmnParseFactory;

    // PROCESS VALIDATION //////////////////////////////////////////////////////////////
    protected ProcessValidator processValidator;

    // OTHER //////////////////////////////////////////////////////////////////////
    protected List<VariableType> customPreVariableTypes;

    protected List<VariableType> customPostVariableTypes;

    protected VariableTypes variableTypes;

    /**
     * This flag determines whether variables of the type 'serializable' will be tracked.
     * This means that, when true, in a JavaDelegate you can write
     *
     * MySerializableVariable myVariable = (MySerializableVariable) execution.getVariable("myVariable");
     * myVariable.setNumber(123);
     *
     * And the changes to the java object will be reflected in the database.
     * Otherwise, a manual call to setVariable will be needed.
     *
     * By default true for backwards compatibility.
     */
    protected boolean serializableVariableTypeTrackDeserializedObjects = true;

    protected boolean serializePOJOsInVariablesToJson = false;

    protected String javaClassFieldForJackson = JsonTypeInfo.Id.CLASS.getDefaultPropertyName();

    protected ExpressionManager expressionManager;

    protected List<String> customScriptingEngineClasses;

    protected ScriptingEngines scriptingEngines;

    protected List<ResolverFactory> resolverFactories;

    protected List<CustomFunctionProvider> customFunctionProviders;

    private List<ELResolver> customELResolvers;

    protected BusinessCalendarManager businessCalendarManager;

    protected int executionQueryLimit = 20000;

    protected int taskQueryLimit = 20000;

    protected int historicTaskQueryLimit = 20000;

    protected int historicProcessInstancesQueryLimit = 20000;

    protected String wsSyncFactoryClassName = DEFAULT_WS_SYNC_FACTORY;

    protected ConcurrentMap<QName, URL> wsOverridenEndpointAddresses = new ConcurrentHashMap<QName, URL>();

    protected CommandContextFactory commandContextFactory;

    protected TransactionContextFactory transactionContextFactory;

    protected boolean isRollbackDeployment;

    protected Map<Object, Object> beans;

    protected DelegateInterceptor delegateInterceptor;

    protected Map<String, EventHandler> eventHandlers;

    protected List<EventHandler> customEventHandlers;

    protected FailedJobCommandFactory failedJobCommandFactory;

    /**
     * Set this to true if you want to have extra checks on the BPMN xml that is parsed. See http://www.jorambarrez.be/blog/2013/02/19/uploading-a-funny-xml -can-bring-down-your-server/
     *
     * Unfortunately, this feature is not available on some platforms (JDK 6, JBoss), hence the reason why it is disabled by default. If your platform allows the use of StaxSource during XML parsing, do
     * enable it.
     */
    protected boolean enableSafeBpmnXml;

    /**
     * The following settings will determine the amount of entities loaded at once when the engine needs to load multiple entities (eg. when suspending a process definition with all its process
     * instances).
     *
     * The default setting is quite low, as not to surprise anyone with sudden memory spikes. Change it to something higher if the environment Activiti runs in allows it.
     */
    protected int batchSizeProcessInstances = 25;

    protected int batchSizeTasks = 25;

    protected boolean enableEventDispatcher = true;

    protected ActivitiEventDispatcher eventDispatcher;

    protected List<ActivitiEventListener> eventListeners;

    protected Map<String, List<ActivitiEventListener>> typedEventListeners;

    // Event logging to database
    protected boolean enableDatabaseEventLogging;

    /**
     * Using field injection together with a delegate expression for a service
     * task / execution listener / task listener is not thread-sade , see user
     * guide section 'Field Injection' for more information.
     *
     * Set this flag to false to throw an exception at runtime when a field is
     * injected and a delegateExpression is used.
     *
     * @since 5.21
     */
    protected DelegateExpressionFieldInjectionMode delegateExpressionFieldInjectionMode = DelegateExpressionFieldInjectionMode.MIXED;

    /**
     *  Define a max length for storing String variable types in the database.
     *  Mainly used for the Oracle NVARCHAR2 limit of 2000 characters
     */
    protected int maxLengthStringVariableType = -1;

    /**
     * If set to true, enables bulk insert (grouping sql inserts together).
     * Default true. For some databases (eg DB2 on Zos: https://activiti.atlassian.net/browse/ACT-4042) needs to be set to false
     */
    protected boolean isBulkInsertEnabled = true;

    /**
     * Some databases have a limit of how many parameters one sql insert can have (eg SQL Server, 2000 params (!= insert statements) ).
     * Tweak this parameter in case of exceptions indicating too much is being put into one bulk insert,
     * or make it higher if your database can cope with it and there are inserts with a huge amount of data.
     *
     * By default: 100 (75 for mssql server as it has a hard limit of 2000 parameters in a statement)
     */
    protected int maxNrOfStatementsInBulkInsert = 100;

    // currently Execution has most params (28). 2000 / 28 = 71.
    public int DEFAULT_MAX_NR_OF_STATEMENTS_BULK_INSERT_SQL_SERVER = 70;

    protected ObjectMapper objectMapper = new ObjectMapper();

    /**
     * Flag that can be set to configure or nota relational database is used.
     * This is useful for custom implementations that do not use relational databases at all.
     *
     * If true (default), the {@link ProcessEngineConfiguration#getDatabaseSchemaUpdate()} value will be used to determine
     * what needs to happen wrt the database schema.
     *
     * If false, no validation or schema creation will be done. That means that the database schema must have been
     * created 'manually' before but the engine does not validate whether the schema is correct.
     * The {@link ProcessEngineConfiguration#getDatabaseSchemaUpdate()} value will not be used.
     */
    protected boolean usingRelationalDatabase = true;

    /**
     * Enabled a very verbose debug output of the execution tree whilst executing operations.
     * Most useful for core engine developers or people fiddling around with the execution tree.
     */
    protected boolean enableVerboseExecutionTreeLogging;

    protected PerformanceSettings performanceSettings = new PerformanceSettings();

    protected ProcessDefinitionHelper processDefinitionHelper;

    // buildProcessEngine
    // ///////////////////////////////////////////////////////
    @Override
    public ProcessEngine buildProcessEngine() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // init
    // /////////////////////////////////////////////////////////////////////
    public void init() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // failedJobCommandFactory
    // ////////////////////////////////////////////////////////
    public void initFailedJobCommandFactory() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // command executors
    // ////////////////////////////////////////////////////////
    public void initCommandExecutors() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void initDefaultCommandConfig() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void initSchemaCommandConfig() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void initCommandInvoker() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void initCommandInterceptors() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Collection<? extends CommandInterceptor> getDefaultCommandInterceptors() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void initCommandExecutor() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CommandInterceptor initInterceptorChain(List<CommandInterceptor> chain) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public abstract CommandInterceptor createTransactionInterceptor();

    // services
    // /////////////////////////////////////////////////////////////////
    public void initServices() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void initService(Object service) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // DataSource
    // ///////////////////////////////////////////////////////////////
    public void initDataSource() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected static Properties databaseVendorMappings = getDefaultDatabaseTypeMappings();

    public static final String DATABASE_TYPE_H2 = "h2";

    public static final String DATABASE_TYPE_HSQL = "hsql";

    public static final String DATABASE_TYPE_MYSQL = "mysql";

    public static final String DATABASE_TYPE_ORACLE = "oracle";

    public static final String DATABASE_TYPE_POSTGRES = "postgres";

    public static final String DATABASE_TYPE_MSSQL = "mssql";

    public static final String DATABASE_TYPE_MARIADB = "mariadb";

    public static final String DATABASE_TYPE_DB2 = "db2";

    public static Properties getDefaultDatabaseTypeMappings() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void initDatabaseType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // myBatis SqlSessionFactory
    // ////////////////////////////////////////////////
    public void initTransactionFactory() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void initSqlSessionFactory() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Configuration initMybatisConfiguration(Environment environment, Reader reader, Properties properties) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void initMybatisTypeHandlers(Configuration configuration) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void initCustomMybatisMappers(Configuration configuration) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Configuration parseMybatisConfiguration(Configuration configuration, XMLConfigBuilder parser) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Configuration parseCustomMybatisXMLMappers(Configuration configuration) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected InputStream getResourceAsStream(String resource) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public InputStream getMyBatisXmlConfigurationStream() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Set<Class<?>> getCustomMybatisMappers() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setCustomMybatisMappers(Set<Class<?>> customMybatisMappers) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Set<String> getCustomMybatisXMLMappers() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setCustomMybatisXMLMappers(Set<String> customMybatisXMLMappers) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // Data managers ///////////////////////////////////////////////////////////
    public void initDataManagers() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // Entity managers //////////////////////////////////////////////////////////
    public void initEntityManagers() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // History manager ///////////////////////////////////////////////////////////
    public void initHistoryManager() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // Job manager ///////////////////////////////////////////////////////////
    public void initJobManager() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // session factories ////////////////////////////////////////////////////////
    public void initSessionFactories() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void initDbSqlSessionFactory() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public DbSqlSessionFactory createDbSqlSessionFactory() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addSessionFactory(SessionFactory sessionFactory) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void initConfigurators() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void configuratorsBeforeInit() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void configuratorsAfterInit() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // deployers
    // ////////////////////////////////////////////////////////////////
    public void initProcessDefinitionCache() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void initProcessDefinitionInfoCache() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void initKnowledgeBaseCache() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void initDeployers() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void initBpmnDeployerDependencies() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Collection<? extends Deployer> getDefaultDeployers() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void initListenerFactory() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void initBehaviorFactory() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void initBpmnParser() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<BpmnParseHandler> getDefaultBpmnParseHandlers() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void initClock() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void initAgendaFactory() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void initJobHandlers() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // async executor
    // /////////////////////////////////////////////////////////////
    public void initAsyncExecutor() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // history
    // //////////////////////////////////////////////////////////////////
    public void initHistoryLevel() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // id generator
    // /////////////////////////////////////////////////////////////
    public void initIdGenerator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // OTHER
    // ////////////////////////////////////////////////////////////////////
    public void initCommandContextFactory() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void initTransactionContextFactory() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void initHelpers() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void initVariableTypes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getMaxLengthString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void initScriptingEngines() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void initExpressionManager() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setCustomELResolvers(List<ELResolver> customELResolvers) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<ELResolver> getCustomELResolvers() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void initBusinessCalendarManager() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void initDelegateInterceptor() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void initEventHandlers() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // JPA
    // //////////////////////////////////////////////////////////////////////
    public void initJpa() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void initBeans() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void initEventDispatcher() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void initProcessValidator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void initDatabaseEventLogging() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void postProcessEngineInitialisation() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // getters and setters
    // //////////////////////////////////////////////////////
    public CommandConfig getDefaultCommandConfig() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setDefaultCommandConfig(CommandConfig defaultCommandConfig) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CommandConfig getSchemaCommandConfig() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setSchemaCommandConfig(CommandConfig schemaCommandConfig) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CommandInterceptor getCommandInvoker() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setCommandInvoker(CommandInterceptor commandInvoker) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<CommandInterceptor> getCustomPreCommandInterceptors() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfigurationImpl setCustomPreCommandInterceptors(List<CommandInterceptor> customPreCommandInterceptors) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<CommandInterceptor> getCustomPostCommandInterceptors() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfigurationImpl setCustomPostCommandInterceptors(List<CommandInterceptor> customPostCommandInterceptors) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<CommandInterceptor> getCommandInterceptors() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfigurationImpl setCommandInterceptors(List<CommandInterceptor> commandInterceptors) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CommandExecutor getCommandExecutor() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfigurationImpl setCommandExecutor(CommandExecutor commandExecutor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RepositoryService getRepositoryService() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfigurationImpl setRepositoryService(RepositoryService repositoryService) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RuntimeService getRuntimeService() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfigurationImpl setRuntimeService(RuntimeService runtimeService) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public HistoryService getHistoryService() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfigurationImpl setHistoryService(HistoryService historyService) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public TaskService getTaskService() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfigurationImpl setTaskService(TaskService taskService) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ManagementService getManagementService() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfigurationImpl setManagementService(ManagementService managementService) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public DynamicBpmnService getDynamicBpmnService() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfigurationImpl setDynamicBpmnService(DynamicBpmnService dynamicBpmnService) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setUserGroupManager(UserGroupManager userGroupManager) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public UserGroupManager getUserGroupManager() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public IntegrationContextManager getIntegrationContextManager() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private IntegrationContextDataManager getIntegrationContextDataManager() {
        if (integrationContextDataManager == null) {
            integrationContextDataManager = new MybatisIntegrationContextDataManager(this);
        }
        return integrationContextDataManager;
    }

    @Override
    public IntegrationContextService getIntegrationContextService() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ProcessEngineConfigurationImpl getProcessEngineConfiguration() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<Class<?>, SessionFactory> getSessionFactories() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfigurationImpl setSessionFactories(Map<Class<?>, SessionFactory> sessionFactories) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<ProcessEngineConfigurator> getConfigurators() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfigurationImpl addConfigurator(ProcessEngineConfigurator configurator) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfigurationImpl setConfigurators(List<ProcessEngineConfigurator> configurators) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setEnableConfiguratorServiceLoader(boolean enableConfiguratorServiceLoader) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<ProcessEngineConfigurator> getAllConfigurators() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public BpmnDeployer getBpmnDeployer() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfigurationImpl setBpmnDeployer(BpmnDeployer bpmnDeployer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public BpmnParser getBpmnParser() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfigurationImpl setBpmnParser(BpmnParser bpmnParser) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ParsedDeploymentBuilderFactory getParsedDeploymentBuilderFactory() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfigurationImpl setParsedDeploymentBuilderFactory(ParsedDeploymentBuilderFactory parsedDeploymentBuilderFactory) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TimerManager getTimerManager() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setTimerManager(TimerManager timerManager) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public EventSubscriptionManager getEventSubscriptionManager() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setEventSubscriptionManager(EventSubscriptionManager eventSubscriptionManager) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public BpmnDeploymentHelper getBpmnDeploymentHelper() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfigurationImpl setBpmnDeploymentHelper(BpmnDeploymentHelper bpmnDeploymentHelper) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CachingAndArtifactsManager getCachingAndArtifactsManager() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setCachingAndArtifactsManager(CachingAndArtifactsManager cachingAndArtifactsManager) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<Deployer> getDeployers() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfigurationImpl setDeployers(List<Deployer> deployers) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public IdGenerator getIdGenerator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfigurationImpl setIdGenerator(IdGenerator idGenerator) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getWsSyncFactoryClassName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfigurationImpl setWsSyncFactoryClassName(String wsSyncFactoryClassName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfiguration addWsEndpointAddress(QName endpointName, URL address) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfiguration removeWsEndpointAddress(QName endpointName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ConcurrentMap<QName, URL> getWsOverridenEndpointAddresses() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfiguration setWsOverridenEndpointAddresses(final ConcurrentMap<QName, URL> wsOverridenEndpointAddress) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ScriptingEngines getScriptingEngines() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfigurationImpl setScriptingEngines(ScriptingEngines scriptingEngines) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public VariableTypes getVariableTypes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfigurationImpl setVariableTypes(VariableTypes variableTypes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isSerializableVariableTypeTrackDeserializedObjects() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setSerializableVariableTypeTrackDeserializedObjects(boolean serializableVariableTypeTrackDeserializedObjects) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isSerializePOJOsInVariablesToJson() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setSerializePOJOsInVariablesToJson(boolean serializePOJOsInVariablesToJson) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getJavaClassFieldForJackson() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setJavaClassFieldForJackson(String javaClassFieldForJackson) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ExpressionManager getExpressionManager() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfigurationImpl setExpressionManager(ExpressionManager expressionManager) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public BusinessCalendarManager getBusinessCalendarManager() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfigurationImpl setBusinessCalendarManager(BusinessCalendarManager businessCalendarManager) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getExecutionQueryLimit() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfigurationImpl setExecutionQueryLimit(int executionQueryLimit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getTaskQueryLimit() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfigurationImpl setTaskQueryLimit(int taskQueryLimit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getHistoricTaskQueryLimit() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfigurationImpl setHistoricTaskQueryLimit(int historicTaskQueryLimit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getHistoricProcessInstancesQueryLimit() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfigurationImpl setHistoricProcessInstancesQueryLimit(int historicProcessInstancesQueryLimit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CommandContextFactory getCommandContextFactory() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfigurationImpl setCommandContextFactory(CommandContextFactory commandContextFactory) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TransactionContextFactory getTransactionContextFactory() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfigurationImpl setTransactionContextFactory(TransactionContextFactory transactionContextFactory) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<Deployer> getCustomPreDeployers() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfigurationImpl setCustomPreDeployers(List<Deployer> customPreDeployers) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<Deployer> getCustomPostDeployers() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfigurationImpl setCustomPostDeployers(List<Deployer> customPostDeployers) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<String, JobHandler> getJobHandlers() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfigurationImpl setJobHandlers(Map<String, JobHandler> jobHandlers) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessInstanceHelper getProcessInstanceHelper() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfigurationImpl setProcessInstanceHelper(ProcessInstanceHelper processInstanceHelper) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ListenerNotificationHelper getListenerNotificationHelper() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfigurationImpl setListenerNotificationHelper(ListenerNotificationHelper listenerNotificationHelper) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SqlSessionFactory getSqlSessionFactory() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfigurationImpl setSqlSessionFactory(SqlSessionFactory sqlSessionFactory) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public DbSqlSessionFactory getDbSqlSessionFactory() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfigurationImpl setDbSqlSessionFactory(DbSqlSessionFactory dbSqlSessionFactory) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TransactionFactory getTransactionFactory() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfigurationImpl setTransactionFactory(TransactionFactory transactionFactory) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<SessionFactory> getCustomSessionFactories() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfigurationImpl setCustomSessionFactories(List<SessionFactory> customSessionFactories) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<JobHandler> getCustomJobHandlers() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfigurationImpl setCustomJobHandlers(List<JobHandler> customJobHandlers) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<String> getCustomScriptingEngineClasses() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfigurationImpl setCustomScriptingEngineClasses(List<String> customScriptingEngineClasses) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<VariableType> getCustomPreVariableTypes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfigurationImpl setCustomPreVariableTypes(List<VariableType> customPreVariableTypes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<VariableType> getCustomPostVariableTypes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfigurationImpl setCustomPostVariableTypes(List<VariableType> customPostVariableTypes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<BpmnParseHandler> getPreBpmnParseHandlers() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfigurationImpl setPreBpmnParseHandlers(List<BpmnParseHandler> preBpmnParseHandlers) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<BpmnParseHandler> getCustomDefaultBpmnParseHandlers() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfigurationImpl setCustomDefaultBpmnParseHandlers(List<BpmnParseHandler> customDefaultBpmnParseHandlers) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<BpmnParseHandler> getPostBpmnParseHandlers() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfigurationImpl setPostBpmnParseHandlers(List<BpmnParseHandler> postBpmnParseHandlers) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ActivityBehaviorFactory getActivityBehaviorFactory() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfigurationImpl setActivityBehaviorFactory(ActivityBehaviorFactory activityBehaviorFactory) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ListenerFactory getListenerFactory() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfigurationImpl setListenerFactory(ListenerFactory listenerFactory) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public BpmnParseFactory getBpmnParseFactory() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfigurationImpl setBpmnParseFactory(BpmnParseFactory bpmnParseFactory) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<Object, Object> getBeans() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfigurationImpl setBeans(Map<Object, Object> beans) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<ResolverFactory> getResolverFactories() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfigurationImpl setResolverFactories(List<ResolverFactory> resolverFactories) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<CustomFunctionProvider> getCustomFunctionProviders() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfigurationImpl setCustomFunctionProviders(List<CustomFunctionProvider> customFunctionProviders) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfigurationImpl addCustomFunctionProvider(CustomFunctionProvider customFunctionProvider) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public DeploymentManager getDeploymentManager() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfigurationImpl setDeploymentManager(DeploymentManager deploymentManager) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfigurationImpl setDelegateInterceptor(DelegateInterceptor delegateInterceptor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public DelegateInterceptor getDelegateInterceptor() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public EventHandler getEventHandler(String eventType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfigurationImpl setEventHandlers(Map<String, EventHandler> eventHandlers) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<String, EventHandler> getEventHandlers() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<EventHandler> getCustomEventHandlers() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfigurationImpl setCustomEventHandlers(List<EventHandler> customEventHandlers) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public FailedJobCommandFactory getFailedJobCommandFactory() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfigurationImpl setFailedJobCommandFactory(FailedJobCommandFactory failedJobCommandFactory) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public DataSource getIdGeneratorDataSource() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfigurationImpl setIdGeneratorDataSource(DataSource idGeneratorDataSource) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getIdGeneratorDataSourceJndiName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfigurationImpl setIdGeneratorDataSourceJndiName(String idGeneratorDataSourceJndiName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getBatchSizeProcessInstances() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfigurationImpl setBatchSizeProcessInstances(int batchSizeProcessInstances) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getBatchSizeTasks() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfigurationImpl setBatchSizeTasks(int batchSizeTasks) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getProcessDefinitionCacheLimit() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfigurationImpl setProcessDefinitionCacheLimit(int processDefinitionCacheLimit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public DeploymentCache<ProcessDefinitionCacheEntry> getProcessDefinitionCache() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfigurationImpl setProcessDefinitionCache(DeploymentCache<ProcessDefinitionCacheEntry> processDefinitionCache) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getKnowledgeBaseCacheLimit() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfigurationImpl setKnowledgeBaseCacheLimit(int knowledgeBaseCacheLimit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public DeploymentCache<Object> getKnowledgeBaseCache() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfigurationImpl setKnowledgeBaseCache(DeploymentCache<Object> knowledgeBaseCache) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isEnableSafeBpmnXml() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfigurationImpl setEnableSafeBpmnXml(boolean enableSafeBpmnXml) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ActivitiEventDispatcher getEventDispatcher() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfigurationImpl setEventDispatcher(ActivitiEventDispatcher eventDispatcher) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfigurationImpl setEnableEventDispatcher(boolean enableEventDispatcher) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<String, List<ActivitiEventListener>> getTypedEventListeners() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfigurationImpl setTypedEventListeners(Map<String, List<ActivitiEventListener>> typedListeners) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<ActivitiEventListener> getEventListeners() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfigurationImpl setEventListeners(List<ActivitiEventListener> eventListeners) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessValidator getProcessValidator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfigurationImpl setProcessValidator(ProcessValidator processValidator) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isEnableEventDispatcher() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isEnableDatabaseEventLogging() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfigurationImpl setEnableDatabaseEventLogging(boolean enableDatabaseEventLogging) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getMaxLengthStringVariableType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfigurationImpl setMaxLengthStringVariableType(int maxLengthStringVariableType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isBulkInsertEnabled() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfigurationImpl setBulkInsertEnabled(boolean isBulkInsertEnabled) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getMaxNrOfStatementsInBulkInsert() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfigurationImpl setMaxNrOfStatementsInBulkInsert(int maxNrOfStatementsInBulkInsert) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isUsingRelationalDatabase() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfigurationImpl setUsingRelationalDatabase(boolean usingRelationalDatabase) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isEnableVerboseExecutionTreeLogging() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfigurationImpl setEnableVerboseExecutionTreeLogging(boolean enableVerboseExecutionTreeLogging) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfigurationImpl setEnableEagerExecutionTreeFetching(boolean enableEagerExecutionTreeFetching) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfigurationImpl setEnableExecutionRelationshipCounts(boolean enableExecutionRelationshipCounts) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public PerformanceSettings getPerformanceSettings() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setPerformanceSettings(PerformanceSettings performanceSettings) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfigurationImpl setEnableLocalization(boolean enableLocalization) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public AttachmentDataManager getAttachmentDataManager() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfigurationImpl setAttachmentDataManager(AttachmentDataManager attachmentDataManager) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ByteArrayDataManager getByteArrayDataManager() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfigurationImpl setByteArrayDataManager(ByteArrayDataManager byteArrayDataManager) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CommentDataManager getCommentDataManager() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfigurationImpl setCommentDataManager(CommentDataManager commentDataManager) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public DeploymentDataManager getDeploymentDataManager() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfigurationImpl setDeploymentDataManager(DeploymentDataManager deploymentDataManager) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public EventLogEntryDataManager getEventLogEntryDataManager() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfigurationImpl setEventLogEntryDataManager(EventLogEntryDataManager eventLogEntryDataManager) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public EventSubscriptionDataManager getEventSubscriptionDataManager() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfigurationImpl setEventSubscriptionDataManager(EventSubscriptionDataManager eventSubscriptionDataManager) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ExecutionDataManager getExecutionDataManager() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfigurationImpl setExecutionDataManager(ExecutionDataManager executionDataManager) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricActivityInstanceDataManager getHistoricActivityInstanceDataManager() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfigurationImpl setHistoricActivityInstanceDataManager(HistoricActivityInstanceDataManager historicActivityInstanceDataManager) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricDetailDataManager getHistoricDetailDataManager() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfigurationImpl setHistoricDetailDataManager(HistoricDetailDataManager historicDetailDataManager) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricIdentityLinkDataManager getHistoricIdentityLinkDataManager() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfigurationImpl setHistoricIdentityLinkDataManager(HistoricIdentityLinkDataManager historicIdentityLinkDataManager) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricProcessInstanceDataManager getHistoricProcessInstanceDataManager() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfigurationImpl setHistoricProcessInstanceDataManager(HistoricProcessInstanceDataManager historicProcessInstanceDataManager) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricTaskInstanceDataManager getHistoricTaskInstanceDataManager() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfigurationImpl setHistoricTaskInstanceDataManager(HistoricTaskInstanceDataManager historicTaskInstanceDataManager) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricVariableInstanceDataManager getHistoricVariableInstanceDataManager() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfigurationImpl setHistoricVariableInstanceDataManager(HistoricVariableInstanceDataManager historicVariableInstanceDataManager) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public IdentityLinkDataManager getIdentityLinkDataManager() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfigurationImpl setIdentityLinkDataManager(IdentityLinkDataManager identityLinkDataManager) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public JobDataManager getJobDataManager() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfigurationImpl setJobDataManager(JobDataManager jobDataManager) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TimerJobDataManager getTimerJobDataManager() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfigurationImpl setTimerJobDataManager(TimerJobDataManager timerJobDataManager) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SuspendedJobDataManager getSuspendedJobDataManager() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfigurationImpl setSuspendedJobDataManager(SuspendedJobDataManager suspendedJobDataManager) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public DeadLetterJobDataManager getDeadLetterJobDataManager() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfigurationImpl setDeadLetterJobDataManager(DeadLetterJobDataManager deadLetterJobDataManager) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ModelDataManager getModelDataManager() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfigurationImpl setModelDataManager(ModelDataManager modelDataManager) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessDefinitionDataManager getProcessDefinitionDataManager() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfigurationImpl setProcessDefinitionDataManager(ProcessDefinitionDataManager processDefinitionDataManager) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessDefinitionInfoDataManager getProcessDefinitionInfoDataManager() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfigurationImpl setProcessDefinitionInfoDataManager(ProcessDefinitionInfoDataManager processDefinitionInfoDataManager) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public PropertyDataManager getPropertyDataManager() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfigurationImpl setPropertyDataManager(PropertyDataManager propertyDataManager) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ResourceDataManager getResourceDataManager() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfigurationImpl setResourceDataManager(ResourceDataManager resourceDataManager) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TaskDataManager getTaskDataManager() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfigurationImpl setTaskDataManager(TaskDataManager taskDataManager) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public VariableInstanceDataManager getVariableInstanceDataManager() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfigurationImpl setVariableInstanceDataManager(VariableInstanceDataManager variableInstanceDataManager) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isEnableConfiguratorServiceLoader() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public AttachmentEntityManager getAttachmentEntityManager() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfigurationImpl setAttachmentEntityManager(AttachmentEntityManager attachmentEntityManager) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ByteArrayEntityManager getByteArrayEntityManager() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfigurationImpl setByteArrayEntityManager(ByteArrayEntityManager byteArrayEntityManager) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CommentEntityManager getCommentEntityManager() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfigurationImpl setCommentEntityManager(CommentEntityManager commentEntityManager) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public DeploymentEntityManager getDeploymentEntityManager() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfigurationImpl setDeploymentEntityManager(DeploymentEntityManager deploymentEntityManager) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public EventLogEntryEntityManager getEventLogEntryEntityManager() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfigurationImpl setEventLogEntryEntityManager(EventLogEntryEntityManager eventLogEntryEntityManager) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public EventSubscriptionEntityManager getEventSubscriptionEntityManager() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfigurationImpl setEventSubscriptionEntityManager(EventSubscriptionEntityManager eventSubscriptionEntityManager) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ExecutionEntityManager getExecutionEntityManager() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfigurationImpl setExecutionEntityManager(ExecutionEntityManager executionEntityManager) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricActivityInstanceEntityManager getHistoricActivityInstanceEntityManager() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfigurationImpl setHistoricActivityInstanceEntityManager(HistoricActivityInstanceEntityManager historicActivityInstanceEntityManager) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricDetailEntityManager getHistoricDetailEntityManager() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfigurationImpl setHistoricDetailEntityManager(HistoricDetailEntityManager historicDetailEntityManager) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricIdentityLinkEntityManager getHistoricIdentityLinkEntityManager() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfigurationImpl setHistoricIdentityLinkEntityManager(HistoricIdentityLinkEntityManager historicIdentityLinkEntityManager) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricProcessInstanceEntityManager getHistoricProcessInstanceEntityManager() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfigurationImpl setHistoricProcessInstanceEntityManager(HistoricProcessInstanceEntityManager historicProcessInstanceEntityManager) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricTaskInstanceEntityManager getHistoricTaskInstanceEntityManager() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfigurationImpl setHistoricTaskInstanceEntityManager(HistoricTaskInstanceEntityManager historicTaskInstanceEntityManager) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricVariableInstanceEntityManager getHistoricVariableInstanceEntityManager() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfigurationImpl setHistoricVariableInstanceEntityManager(HistoricVariableInstanceEntityManager historicVariableInstanceEntityManager) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public IdentityLinkEntityManager getIdentityLinkEntityManager() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfigurationImpl setIdentityLinkEntityManager(IdentityLinkEntityManager identityLinkEntityManager) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public JobEntityManager getJobEntityManager() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfigurationImpl setJobEntityManager(JobEntityManager jobEntityManager) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TimerJobEntityManager getTimerJobEntityManager() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfigurationImpl setTimerJobEntityManager(TimerJobEntityManager timerJobEntityManager) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SuspendedJobEntityManager getSuspendedJobEntityManager() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfigurationImpl setSuspendedJobEntityManager(SuspendedJobEntityManager suspendedJobEntityManager) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public DeadLetterJobEntityManager getDeadLetterJobEntityManager() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfigurationImpl setDeadLetterJobEntityManager(DeadLetterJobEntityManager deadLetterJobEntityManager) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ModelEntityManager getModelEntityManager() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfigurationImpl setModelEntityManager(ModelEntityManager modelEntityManager) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessDefinitionEntityManager getProcessDefinitionEntityManager() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfigurationImpl setProcessDefinitionEntityManager(ProcessDefinitionEntityManager processDefinitionEntityManager) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessDefinitionInfoEntityManager getProcessDefinitionInfoEntityManager() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfigurationImpl setProcessDefinitionInfoEntityManager(ProcessDefinitionInfoEntityManager processDefinitionInfoEntityManager) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public PropertyEntityManager getPropertyEntityManager() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfigurationImpl setPropertyEntityManager(PropertyEntityManager propertyEntityManager) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ResourceEntityManager getResourceEntityManager() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfigurationImpl setResourceEntityManager(ResourceEntityManager resourceEntityManager) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TaskEntityManager getTaskEntityManager() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfigurationImpl setTaskEntityManager(TaskEntityManager taskEntityManager) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public VariableInstanceEntityManager getVariableInstanceEntityManager() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfigurationImpl setVariableInstanceEntityManager(VariableInstanceEntityManager variableInstanceEntityManager) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TableDataManager getTableDataManager() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfigurationImpl setTableDataManager(TableDataManager tableDataManager) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoryManager getHistoryManager() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfigurationImpl setHistoryManager(HistoryManager historyManager) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public JobManager getJobManager() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfigurationImpl setJobManager(JobManager jobManager) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ProcessEngineConfigurationImpl setClock(Clock clock) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void resetClock() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public DelegateExpressionFieldInjectionMode getDelegateExpressionFieldInjectionMode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfigurationImpl setDelegateExpressionFieldInjectionMode(DelegateExpressionFieldInjectionMode delegateExpressionFieldInjectionMode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ObjectMapper getObjectMapper() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfigurationImpl setObjectMapper(ObjectMapper objectMapper) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getAsyncExecutorCorePoolSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfigurationImpl setAsyncExecutorCorePoolSize(int asyncExecutorCorePoolSize) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getAsyncExecutorNumberOfRetries() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfigurationImpl setAsyncExecutorNumberOfRetries(int asyncExecutorNumberOfRetries) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getAsyncExecutorMaxPoolSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfigurationImpl setAsyncExecutorMaxPoolSize(int asyncExecutorMaxPoolSize) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getAsyncExecutorThreadKeepAliveTime() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfigurationImpl setAsyncExecutorThreadKeepAliveTime(long asyncExecutorThreadKeepAliveTime) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getAsyncExecutorThreadPoolQueueSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfigurationImpl setAsyncExecutorThreadPoolQueueSize(int asyncExecutorThreadPoolQueueSize) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public BlockingQueue<Runnable> getAsyncExecutorThreadPoolQueue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfigurationImpl setAsyncExecutorThreadPoolQueue(BlockingQueue<Runnable> asyncExecutorThreadPoolQueue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getAsyncExecutorSecondsToWaitOnShutdown() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfigurationImpl setAsyncExecutorSecondsToWaitOnShutdown(long asyncExecutorSecondsToWaitOnShutdown) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getAsyncExecutorMaxTimerJobsPerAcquisition() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfigurationImpl setAsyncExecutorMaxTimerJobsPerAcquisition(int asyncExecutorMaxTimerJobsPerAcquisition) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getAsyncExecutorMaxAsyncJobsDuePerAcquisition() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfigurationImpl setAsyncExecutorMaxAsyncJobsDuePerAcquisition(int asyncExecutorMaxAsyncJobsDuePerAcquisition) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getAsyncExecutorDefaultTimerJobAcquireWaitTime() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfigurationImpl setAsyncExecutorDefaultTimerJobAcquireWaitTime(int asyncExecutorDefaultTimerJobAcquireWaitTime) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getAsyncExecutorDefaultAsyncJobAcquireWaitTime() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfigurationImpl setAsyncExecutorDefaultAsyncJobAcquireWaitTime(int asyncExecutorDefaultAsyncJobAcquireWaitTime) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getAsyncExecutorDefaultQueueSizeFullWaitTime() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfigurationImpl setAsyncExecutorDefaultQueueSizeFullWaitTime(int asyncExecutorDefaultQueueSizeFullWaitTime) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getAsyncExecutorLockOwner() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfigurationImpl setAsyncExecutorLockOwner(String asyncExecutorLockOwner) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getAsyncExecutorTimerLockTimeInMillis() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfigurationImpl setAsyncExecutorTimerLockTimeInMillis(int asyncExecutorTimerLockTimeInMillis) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getAsyncExecutorAsyncJobLockTimeInMillis() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfigurationImpl setAsyncExecutorAsyncJobLockTimeInMillis(int asyncExecutorAsyncJobLockTimeInMillis) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getAsyncExecutorResetExpiredJobsInterval() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfigurationImpl setAsyncExecutorResetExpiredJobsInterval(int asyncExecutorResetExpiredJobsInterval) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ExecuteAsyncRunnableFactory getAsyncExecutorExecuteAsyncRunnableFactory() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfigurationImpl setAsyncExecutorExecuteAsyncRunnableFactory(ExecuteAsyncRunnableFactory asyncExecutorExecuteAsyncRunnableFactory) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getAsyncExecutorResetExpiredJobsPageSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfigurationImpl setAsyncExecutorResetExpiredJobsPageSize(int asyncExecutorResetExpiredJobsPageSize) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isAsyncExecutorIsMessageQueueMode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfigurationImpl setAsyncExecutorMessageQueueMode(boolean asyncExecutorMessageQueueMode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isRollbackDeployment() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setRollbackDeployment(boolean rollbackDeployment) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public EventSubscriptionPayloadMappingProvider getEventSubscriptionPayloadMappingProvider() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setEventSubscriptionPayloadMappingProvider(EventSubscriptionPayloadMappingProvider eventSubscriptionPayloadMappingProvider) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessDefinitionHelper getProcessDefinitionHelper() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfigurationImpl setProcessDefinitionHelper(ProcessDefinitionHelper processDefinitionHelper) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
