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
import org.activiti.engine.impl.asyncexecutor.AsyncExecutor;
import org.activiti.engine.impl.asyncexecutor.DefaultAsyncJobExecutor;
import org.activiti.engine.impl.asyncexecutor.JobManager;
import org.activiti.engine.impl.cfg.ProcessEngineConfigurationImpl;
import org.activiti.engine.impl.cfg.multitenant.TenantInfoHolder;
import org.activiti.engine.runtime.Job;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * An {@link AsyncExecutor} that has one {@link AsyncExecutor} per tenant.
 * So each tenant has its own acquiring threads and it's own threadpool for executing jobs.
 */
public class ExecutorPerTenantAsyncExecutor implements TenantAwareAsyncExecutor {

    private static final Logger logger = LoggerFactory.getLogger(ExecutorPerTenantAsyncExecutor.class);

    protected TenantInfoHolder tenantInfoHolder;

    protected TenantAwareAsyncExecutorFactory tenantAwareAyncExecutorFactory;

    protected Map<String, AsyncExecutor> tenantExecutors = new HashMap<String, AsyncExecutor>();

    protected ProcessEngineConfigurationImpl processEngineConfiguration;

    protected boolean active;

    protected boolean autoActivate;

    public ExecutorPerTenantAsyncExecutor(TenantInfoHolder tenantInfoHolder) {
        this(tenantInfoHolder, null);
    }

    public ExecutorPerTenantAsyncExecutor(TenantInfoHolder tenantInfoHolder, TenantAwareAsyncExecutorFactory tenantAwareAyncExecutorFactory) {
        this.tenantInfoHolder = tenantInfoHolder;
        this.tenantAwareAyncExecutorFactory = tenantAwareAyncExecutorFactory;
    }

    @Override
    public Set<String> getTenantIds() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addTenantAsyncExecutor(String tenantId, boolean startExecutor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void removeTenantAsyncExecutor(String tenantId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected AsyncExecutor determineAsyncExecutor() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean executeAsyncJob(Job job) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public JobManager getJobManager() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setProcessEngineConfiguration(ProcessEngineConfigurationImpl processEngineConfiguration) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ProcessEngineConfigurationImpl getProcessEngineConfiguration() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isAutoActivate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setAutoActivate(boolean isAutoActivate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isActive() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void start() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public synchronized void shutdown() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void shutdownTenantExecutor(String tenantId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getLockOwner() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getTimerLockTimeInMillis() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setTimerLockTimeInMillis(int lockTimeInMillis) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getAsyncJobLockTimeInMillis() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setAsyncJobLockTimeInMillis(int lockTimeInMillis) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getDefaultTimerJobAcquireWaitTimeInMillis() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setDefaultTimerJobAcquireWaitTimeInMillis(int waitTimeInMillis) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getDefaultAsyncJobAcquireWaitTimeInMillis() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setDefaultAsyncJobAcquireWaitTimeInMillis(int waitTimeInMillis) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getDefaultQueueSizeFullWaitTimeInMillis() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setDefaultQueueSizeFullWaitTimeInMillis(int defaultQueueSizeFullWaitTimeInMillis) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getMaxAsyncJobsDuePerAcquisition() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setMaxAsyncJobsDuePerAcquisition(int maxJobs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getMaxTimerJobsPerAcquisition() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setMaxTimerJobsPerAcquisition(int maxJobs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getRetryWaitTimeInMillis() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setRetryWaitTimeInMillis(int retryWaitTimeInMillis) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getResetExpiredJobsInterval() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setResetExpiredJobsInterval(int resetExpiredJobsInterval) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getResetExpiredJobsPageSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setResetExpiredJobsPageSize(int resetExpiredJobsPageSize) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
