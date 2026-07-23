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
package org.activiti.engine.impl.interceptor;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import org.activiti.engine.ActivitiEngineAgenda;
import org.activiti.engine.ActivitiException;
import org.activiti.engine.ActivitiOptimisticLockingException;
import org.activiti.engine.ActivitiTaskAlreadyClaimedException;
import org.activiti.engine.ApplicationStatusHolder;
import org.activiti.engine.JobNotFoundException;
import org.activiti.engine.delegate.BpmnError;
import org.activiti.engine.delegate.event.ActivitiEventDispatcher;
import org.activiti.engine.impl.asyncexecutor.JobManager;
import org.activiti.engine.impl.cfg.ProcessEngineConfigurationImpl;
import org.activiti.engine.impl.db.DbSqlSession;
import org.activiti.engine.impl.history.HistoryManager;
import org.activiti.engine.impl.jobexecutor.FailedJobCommandFactory;
import org.activiti.engine.impl.persistence.cache.EntityCache;
import org.activiti.engine.impl.persistence.entity.AttachmentEntityManager;
import org.activiti.engine.impl.persistence.entity.ByteArrayEntityManager;
import org.activiti.engine.impl.persistence.entity.CommentEntityManager;
import org.activiti.engine.impl.persistence.entity.DeadLetterJobEntityManager;
import org.activiti.engine.impl.persistence.entity.DeploymentEntityManager;
import org.activiti.engine.impl.persistence.entity.EventLogEntryEntityManager;
import org.activiti.engine.impl.persistence.entity.EventSubscriptionEntityManager;
import org.activiti.engine.impl.persistence.entity.ExecutionEntity;
import org.activiti.engine.impl.persistence.entity.ExecutionEntityManager;
import org.activiti.engine.impl.persistence.entity.HistoricActivityInstanceEntityManager;
import org.activiti.engine.impl.persistence.entity.HistoricDetailEntityManager;
import org.activiti.engine.impl.persistence.entity.HistoricIdentityLinkEntityManager;
import org.activiti.engine.impl.persistence.entity.HistoricProcessInstanceEntityManager;
import org.activiti.engine.impl.persistence.entity.HistoricTaskInstanceEntityManager;
import org.activiti.engine.impl.persistence.entity.HistoricVariableInstanceEntityManager;
import org.activiti.engine.impl.persistence.entity.IdentityLinkEntityManager;
import org.activiti.engine.impl.persistence.entity.JobEntityManager;
import org.activiti.engine.impl.persistence.entity.ModelEntityManager;
import org.activiti.engine.impl.persistence.entity.ProcessDefinitionEntityManager;
import org.activiti.engine.impl.persistence.entity.ProcessDefinitionInfoEntityManager;
import org.activiti.engine.impl.persistence.entity.PropertyEntityManager;
import org.activiti.engine.impl.persistence.entity.ResourceEntityManager;
import org.activiti.engine.impl.persistence.entity.SuspendedJobEntityManager;
import org.activiti.engine.impl.persistence.entity.TableDataManager;
import org.activiti.engine.impl.persistence.entity.TaskEntityManager;
import org.activiti.engine.impl.persistence.entity.TimerJobEntityManager;
import org.activiti.engine.impl.persistence.entity.VariableInstanceEntityManager;
import org.activiti.engine.logging.LogMDC;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class CommandContext {

    private static Logger log = LoggerFactory.getLogger(CommandContext.class);

    protected Command<?> command;

    protected Map<Class<?>, SessionFactory> sessionFactories;

    protected Map<Class<?>, Session> sessions = new HashMap<>();

    protected Throwable exception;

    protected ProcessEngineConfigurationImpl processEngineConfiguration;

    protected FailedJobCommandFactory failedJobCommandFactory;

    protected List<CommandContextCloseListener> closeListeners;

    // General-purpose storing of anything during the lifetime of a command context
    protected Map<String, Object> attributes;

    protected boolean reused;

    protected ActivitiEngineAgenda agenda;

    // The executions involved with the command
    protected Map<String, ExecutionEntity> involvedExecutions = new HashMap<>(1);

    // needs to be a stack, as JavaDelegates can do api calls again
    protected LinkedList<Object> resultStack = new LinkedList<>();

    public CommandContext(Command<?> command, ProcessEngineConfigurationImpl processEngineConfiguration) {
        this.command = command;
        this.processEngineConfiguration = processEngineConfiguration;
        this.failedJobCommandFactory = processEngineConfiguration.getFailedJobCommandFactory();
        this.sessionFactories = processEngineConfiguration.getSessionFactories();
        this.agenda = processEngineConfiguration.getEngineAgendaFactory().createAgenda(this);
    }

    public void close() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void logException() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void rethrowExceptionIfNeeded() throws Error {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addCloseListener(CommandContextCloseListener commandContextCloseListener) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<CommandContextCloseListener> getCloseListeners() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasCloseListener(Class<?> type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void executeCloseListenersClosing() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void executeCloseListenersAfterSessionFlushed() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void executeCloseListenersClosed() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void executeCloseListenersCloseFailure() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void flushSessions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void closeSessions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void exception(Throwable exception) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addAttribute(String key, Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Object getAttribute(String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public <T> T getGenericAttribute(String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings({ "unchecked" })
    public <T> T getSession(Class<T> sessionClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<Class<?>, SessionFactory> getSessionFactories() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public DbSqlSession getDbSqlSession() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public EntityCache getEntityCache() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public DeploymentEntityManager getDeploymentEntityManager() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ResourceEntityManager getResourceEntityManager() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ByteArrayEntityManager getByteArrayEntityManager() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessDefinitionEntityManager getProcessDefinitionEntityManager() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ModelEntityManager getModelEntityManager() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessDefinitionInfoEntityManager getProcessDefinitionInfoEntityManager() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ExecutionEntityManager getExecutionEntityManager() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TaskEntityManager getTaskEntityManager() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public IdentityLinkEntityManager getIdentityLinkEntityManager() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public VariableInstanceEntityManager getVariableInstanceEntityManager() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricProcessInstanceEntityManager getHistoricProcessInstanceEntityManager() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricDetailEntityManager getHistoricDetailEntityManager() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricVariableInstanceEntityManager getHistoricVariableInstanceEntityManager() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricActivityInstanceEntityManager getHistoricActivityInstanceEntityManager() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricTaskInstanceEntityManager getHistoricTaskInstanceEntityManager() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricIdentityLinkEntityManager getHistoricIdentityLinkEntityManager() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public EventLogEntryEntityManager getEventLogEntryEntityManager() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public JobEntityManager getJobEntityManager() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TimerJobEntityManager getTimerJobEntityManager() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SuspendedJobEntityManager getSuspendedJobEntityManager() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public DeadLetterJobEntityManager getDeadLetterJobEntityManager() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public AttachmentEntityManager getAttachmentEntityManager() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TableDataManager getTableDataManager() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CommentEntityManager getCommentEntityManager() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public PropertyEntityManager getPropertyEntityManager() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public EventSubscriptionEntityManager getEventSubscriptionEntityManager() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoryManager getHistoryManager() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public JobManager getJobManager() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // Involved executions ////////////////////////////////////////////////////////
    public void addInvolvedExecution(ExecutionEntity executionEntity) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasInvolvedExecutions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Collection<ExecutionEntity> getInvolvedExecutions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // getters and setters
    // //////////////////////////////////////////////////////
    public Command<?> getCommand() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<Class<?>, Session> getSessions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Throwable getException() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public FailedJobCommandFactory getFailedJobCommandFactory() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfigurationImpl getProcessEngineConfiguration() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ActivitiEventDispatcher getEventDispatcher() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ActivitiEngineAgenda getAgenda() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Object getResult() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setResult(Object result) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isReused() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setReused(boolean reused) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
