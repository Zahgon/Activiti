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
package org.activiti.engine.impl.asyncexecutor.multitenant;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import org.activiti.engine.impl.asyncexecutor.AsyncExecutor;
import org.activiti.engine.impl.asyncexecutor.DefaultAsyncJobExecutor;
import org.activiti.engine.impl.asyncexecutor.ExecuteAsyncRunnableFactory;
import org.activiti.engine.impl.cfg.ProcessEngineConfigurationImpl;
import org.activiti.engine.impl.cfg.multitenant.TenantInfoHolder;
import org.activiti.engine.runtime.Job;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Multi tenant {@link AsyncExecutor}.
 *
 * For each tenant, there will be acquire threads, but only one {@link ExecutorService} will be used
 * once the jobs are acquired.
 */
public class SharedExecutorServiceAsyncExecutor extends DefaultAsyncJobExecutor implements TenantAwareAsyncExecutor {

    private static final Logger logger = LoggerFactory.getLogger(SharedExecutorServiceAsyncExecutor.class);

    protected TenantInfoHolder tenantInfoHolder;

    protected Map<String, Thread> timerJobAcquisitionThreads = new HashMap<String, Thread>();

    protected Map<String, TenantAwareAcquireTimerJobsRunnable> timerJobAcquisitionRunnables = new HashMap<String, TenantAwareAcquireTimerJobsRunnable>();

    protected Map<String, Thread> asyncJobAcquisitionThreads = new HashMap<String, Thread>();

    protected Map<String, TenantAwareAcquireAsyncJobsDueRunnable> asyncJobAcquisitionRunnables = new HashMap<String, TenantAwareAcquireAsyncJobsDueRunnable>();

    protected Map<String, Thread> resetExpiredJobsThreads = new HashMap<String, Thread>();

    protected Map<String, TenantAwareResetExpiredJobsRunnable> resetExpiredJobsRunnables = new HashMap<String, TenantAwareResetExpiredJobsRunnable>();

    public SharedExecutorServiceAsyncExecutor(TenantInfoHolder tenantInfoHolder) {
        this.tenantInfoHolder = tenantInfoHolder;
        setExecuteAsyncRunnableFactory(new ExecuteAsyncRunnableFactory() {

            @Override
            public Runnable createExecuteAsyncRunnable(Job job, ProcessEngineConfigurationImpl processEngineConfiguration) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        });
    }

    @Override
    public Set<String> getTenantIds() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addTenantAsyncExecutor(String tenantId, boolean startExecutor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void startThreadsForTenant(String tenantId) {
        startTimerJobAcquisitionForTenant(tenantId);
        startAsyncJobAcquisitionForTenant(tenantId);
        startResetExpiredJobsForTenant(tenantId);
    }

    @Override
    public void removeTenantAsyncExecutor(String tenantId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void start() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void startTimerJobAcquisitionForTenant(String tenantId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void startAsyncJobAcquisitionForTenant(String tenantId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void startResetExpiredJobsForTenant(String tenantId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected void stopJobAcquisitionThread() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void stopThreadsForTenant(String tenantId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
