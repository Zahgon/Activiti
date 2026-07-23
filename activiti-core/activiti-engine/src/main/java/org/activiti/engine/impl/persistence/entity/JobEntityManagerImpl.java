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

import java.util.List;
import org.activiti.engine.delegate.event.ActivitiEventType;
import org.activiti.engine.delegate.event.impl.ActivitiEventBuilder;
import org.activiti.engine.impl.JobQueryImpl;
import org.activiti.engine.impl.Page;
import org.activiti.engine.impl.cfg.ProcessEngineConfigurationImpl;
import org.activiti.engine.impl.persistence.CountingExecutionEntity;
import org.activiti.engine.impl.persistence.entity.data.DataManager;
import org.activiti.engine.impl.persistence.entity.data.JobDataManager;
import org.activiti.engine.runtime.Job;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class JobEntityManagerImpl extends AbstractEntityManager<JobEntity> implements JobEntityManager {

    protected JobDataManager jobDataManager;

    public JobEntityManagerImpl(ProcessEngineConfigurationImpl processEngineConfiguration, JobDataManager jobDataManager) {
        super(processEngineConfiguration);
        this.jobDataManager = jobDataManager;
    }

    @Override
    protected DataManager<JobEntity> getDataManager() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean insertJobEntity(JobEntity timerJobEntity) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void insert(JobEntity jobEntity, boolean fireCreateEvent) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected boolean doInsert(JobEntity jobEntity, boolean fireCreateEvent) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<JobEntity> findJobsToExecute(Page page) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<JobEntity> findJobsByExecutionId(String executionId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<JobEntity> findJobsByProcessDefinitionId(String processDefinitionId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<JobEntity> findJobsByTypeAndProcessDefinitionId(String jobTypeTimer, String id) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<JobEntity> findJobsByProcessInstanceId(String processInstanceId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<JobEntity> findExpiredJobs(Page page) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void resetExpiredJob(String jobId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<Job> findJobsByQueryCriteria(JobQueryImpl jobQuery, Page page) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long findJobCountByQueryCriteria(JobQueryImpl jobQuery) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void updateJobTenantIdForDeployment(String deploymentId, String newTenantId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void delete(JobEntity jobEntity) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void delete(JobEntity entity, boolean fireDeleteEvent) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void removeExecutionLink(JobEntity jobEntity) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void deleteExceptionByteArrayRef(JobEntity jobEntity) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public JobDataManager getJobDataManager() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setJobDataManager(JobDataManager jobDataManager) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
