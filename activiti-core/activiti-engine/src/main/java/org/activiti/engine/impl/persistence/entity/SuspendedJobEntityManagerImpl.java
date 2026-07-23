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
import org.activiti.engine.impl.Page;
import org.activiti.engine.impl.SuspendedJobQueryImpl;
import org.activiti.engine.impl.cfg.ProcessEngineConfigurationImpl;
import org.activiti.engine.impl.persistence.CountingExecutionEntity;
import org.activiti.engine.impl.persistence.entity.data.SuspendedJobDataManager;
import org.activiti.engine.runtime.Job;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class SuspendedJobEntityManagerImpl extends AbstractEntityManager<SuspendedJobEntity> implements SuspendedJobEntityManager {

    protected SuspendedJobDataManager jobDataManager;

    public SuspendedJobEntityManagerImpl(ProcessEngineConfigurationImpl processEngineConfiguration, SuspendedJobDataManager jobDataManager) {
        super(processEngineConfiguration);
        this.jobDataManager = jobDataManager;
    }

    @Override
    public List<SuspendedJobEntity> findJobsByExecutionId(String id) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<SuspendedJobEntity> findJobsByProcessInstanceId(String id) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<Job> findJobsByQueryCriteria(SuspendedJobQueryImpl jobQuery, Page page) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long findJobCountByQueryCriteria(SuspendedJobQueryImpl jobQuery) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void updateJobTenantIdForDeployment(String deploymentId, String newTenantId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void insert(SuspendedJobEntity jobEntity, boolean fireCreateEvent) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void insert(SuspendedJobEntity jobEntity) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void delete(SuspendedJobEntity jobEntity) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void deleteExceptionByteArrayRef(SuspendedJobEntity jobEntity) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected SuspendedJobEntity createSuspendedJob(AbstractJobEntity job) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected SuspendedJobDataManager getDataManager() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setJobDataManager(SuspendedJobDataManager jobDataManager) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
