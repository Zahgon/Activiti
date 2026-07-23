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
package org.activiti.engine.impl.asyncexecutor;

import static java.util.Arrays.asList;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.List;
import java.util.Map;
import org.activiti.bpmn.model.Event;
import org.activiti.bpmn.model.EventDefinition;
import org.activiti.bpmn.model.FlowElement;
import org.activiti.bpmn.model.TimerEventDefinition;
import org.activiti.engine.ActivitiException;
import org.activiti.engine.ActivitiIllegalArgumentException;
import org.activiti.engine.delegate.Expression;
import org.activiti.engine.delegate.VariableScope;
import org.activiti.engine.delegate.event.ActivitiEventDispatcher;
import org.activiti.engine.delegate.event.ActivitiEventType;
import org.activiti.engine.delegate.event.impl.ActivitiEventBuilder;
import org.activiti.engine.impl.calendar.BusinessCalendar;
import org.activiti.engine.impl.calendar.CycleBusinessCalendar;
import org.activiti.engine.impl.cfg.ProcessEngineConfigurationImpl;
import org.activiti.engine.impl.cfg.TransactionContext;
import org.activiti.engine.impl.cfg.TransactionListener;
import org.activiti.engine.impl.cfg.TransactionState;
import org.activiti.engine.impl.context.Context;
import org.activiti.engine.impl.el.NoExecutionVariableScope;
import org.activiti.engine.impl.interceptor.CommandContext;
import org.activiti.engine.impl.jobexecutor.AsyncContinuationJobHandler;
import org.activiti.engine.impl.jobexecutor.AsyncJobAddedNotification;
import org.activiti.engine.impl.jobexecutor.JobHandler;
import org.activiti.engine.impl.jobexecutor.TimerEventHandler;
import org.activiti.engine.impl.jobexecutor.TimerStartEventJobHandler;
import org.activiti.engine.impl.jobexecutor.TriggerTimerEventJobHandler;
import org.activiti.engine.impl.persistence.entity.AbstractJobEntity;
import org.activiti.engine.impl.persistence.entity.DeadLetterJobEntity;
import org.activiti.engine.impl.persistence.entity.ExecutionEntity;
import org.activiti.engine.impl.persistence.entity.ExecutionEntityManager;
import org.activiti.engine.impl.persistence.entity.JobEntity;
import org.activiti.engine.impl.persistence.entity.SuspendedJobEntity;
import org.activiti.engine.impl.persistence.entity.TimerJobEntity;
import org.activiti.engine.impl.persistence.entity.TimerJobEntityManager;
import org.activiti.engine.impl.util.ProcessDefinitionUtil;
import org.activiti.engine.impl.util.TimerUtil;
import org.activiti.engine.runtime.Job;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class DefaultJobManager implements JobManager {

    private static Logger logger = LoggerFactory.getLogger(DefaultJobManager.class);

    protected ProcessEngineConfigurationImpl processEngineConfiguration;

    public DefaultJobManager() {
    }

    public DefaultJobManager(ProcessEngineConfigurationImpl processEngineConfiguration) {
        this.processEngineConfiguration = processEngineConfiguration;
    }

    @Override
    public JobEntity createAsyncJob(ExecutionEntity execution, boolean exclusive) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void scheduleAsyncJob(JobEntity jobEntity) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void triggerExecutorIfNeeded(JobEntity jobEntity) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public TimerJobEntity createTimerJob(TimerEventDefinition timerEventDefinition, boolean interrupting, ExecutionEntity execution, String timerEventType, String jobHandlerConfiguration) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void scheduleTimerJob(TimerJobEntity timerJob) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public JobEntity moveTimerJobToExecutableJob(TimerJobEntity timerJob) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public TimerJobEntity moveJobToTimerJob(AbstractJobEntity job) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public SuspendedJobEntity moveJobToSuspendedJob(AbstractJobEntity job) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public AbstractJobEntity activateSuspendedJob(SuspendedJobEntity job) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DeadLetterJobEntity moveJobToDeadLetterJob(AbstractJobEntity job) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public JobEntity moveDeadLetterJobToExecutableJob(DeadLetterJobEntity deadLetterJobEntity, int retries) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void execute(Job job) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void unacquire(Job job) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void executeMessageJob(JobEntity jobEntity) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void executeTimerJob(JobEntity timerEntity) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void executeJobHandler(JobEntity jobEntity) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void restoreExtraData(JobEntity timerEntity, VariableScope variableScope) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected int getMaxIterations(org.activiti.bpmn.model.Process process, String activityId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected int calculateMaxIterationsValue(String originalExpression) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected boolean isValidTime(JobEntity timerEntity, Date newTimerDate, VariableScope variableScope) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected String getBusinessCalendarName(String calendarName, VariableScope variableScope) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void hintAsyncExecutor(JobEntity job) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected JobEntity internalCreateAsyncJob(ExecutionEntity execution, boolean exclusive) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected JobEntity internalCreateLockedAsyncJob(ExecutionEntity execution, boolean exclusive) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void fillDefaultAsyncJobInfo(JobEntity jobEntity, ExecutionEntity execution, boolean exclusive) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected JobEntity createExecutableJobFromOtherJob(AbstractJobEntity job) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected TimerJobEntity createTimerJobFromOtherJob(AbstractJobEntity otherJob) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected SuspendedJobEntity createSuspendedJobFromOtherJob(AbstractJobEntity otherJob) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected DeadLetterJobEntity createDeadLetterJobFromOtherJob(AbstractJobEntity otherJob) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected AbstractJobEntity copyJobInfo(AbstractJobEntity copyToJob, AbstractJobEntity copyFromJob) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfigurationImpl getProcessEngineConfiguration() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setProcessEngineConfiguration(ProcessEngineConfigurationImpl processEngineConfiguration) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected boolean isAsyncExecutorActive() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected CommandContext getCommandContext() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected AsyncExecutor getAsyncExecutor() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected ExecutionEntityManager getExecutionEntityManager() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
