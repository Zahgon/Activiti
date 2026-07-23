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
package org.activiti.engine.impl.persistence.entity;

import static java.util.Arrays.asList;
import java.util.Date;
import java.util.List;
import org.activiti.engine.delegate.VariableScope;
import org.activiti.engine.delegate.event.ActivitiEventType;
import org.activiti.engine.delegate.event.impl.ActivitiEventBuilder;
import org.activiti.engine.impl.Page;
import org.activiti.engine.impl.TimerJobQueryImpl;
import org.activiti.engine.impl.calendar.BusinessCalendar;
import org.activiti.engine.impl.calendar.CycleBusinessCalendar;
import org.activiti.engine.impl.cfg.ProcessEngineConfigurationImpl;
import org.activiti.engine.impl.context.Context;
import org.activiti.engine.impl.jobexecutor.TimerEventHandler;
import org.activiti.engine.impl.persistence.CountingExecutionEntity;
import org.activiti.engine.impl.persistence.entity.data.TimerJobDataManager;
import org.activiti.engine.runtime.Job;
import org.apache.commons.lang3.StringUtils;

public class TimerJobEntityManagerImpl extends AbstractEntityManager<TimerJobEntity> implements TimerJobEntityManager {

    protected TimerJobDataManager jobDataManager;

    public TimerJobEntityManagerImpl(ProcessEngineConfigurationImpl processEngineConfiguration, TimerJobDataManager jobDataManager) {
        super(processEngineConfiguration);
        this.jobDataManager = jobDataManager;
    }

    @Override
    public TimerJobEntity createAndCalculateNextTimer(JobEntity timerEntity, VariableScope variableScope) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<TimerJobEntity> findTimerJobsToExecute(Page page) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<TimerJobEntity> findTimerStartEvents() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<TimerJobEntity> findJobsByTypeAndProcessDefinitionId(String jobHandlerType, String processDefinitionId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<TimerJobEntity> findJobsByTypeAndProcessDefinitionKeyNoTenantId(String jobHandlerType, String processDefinitionKey) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<TimerJobEntity> findJobsByTypeAndProcessDefinitionKeyAndTenantId(String jobHandlerType, String processDefinitionKey, String tenantId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<TimerJobEntity> findJobsByExecutionId(String id) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<TimerJobEntity> findJobsByProcessInstanceId(String id) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<Job> findJobsByQueryCriteria(TimerJobQueryImpl jobQuery, Page page) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long findJobCountByQueryCriteria(TimerJobQueryImpl jobQuery) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void updateJobTenantIdForDeployment(String deploymentId, String newTenantId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean insertTimerJobEntity(TimerJobEntity timerJobEntity) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void insert(TimerJobEntity jobEntity) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void insert(TimerJobEntity jobEntity, boolean fireCreateEvent) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected boolean doInsert(TimerJobEntity jobEntity, boolean fireCreateEvent) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void delete(TimerJobEntity jobEntity) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void removeExecutionLink(TimerJobEntity jobEntity) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void deleteExceptionByteArrayRef(TimerJobEntity jobEntity) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected TimerJobEntity createTimer(JobEntity te) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void setNewRepeat(JobEntity timerEntity, int newRepeatValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected boolean isValidTime(JobEntity timerEntity, Date newTimerDate, VariableScope variableScope) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected Date calculateNextTimer(JobEntity timerEntity, VariableScope variableScope) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected int calculateRepeatValue(JobEntity timerEntity) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected String getBusinessCalendarName(String calendarName, VariableScope variableScope) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected TimerJobDataManager getDataManager() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setJobDataManager(TimerJobDataManager jobDataManager) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
