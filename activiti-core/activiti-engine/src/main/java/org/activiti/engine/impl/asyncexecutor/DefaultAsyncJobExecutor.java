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

import java.util.LinkedList;
import java.util.UUID;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import org.activiti.engine.impl.cfg.ProcessEngineConfigurationImpl;
import org.activiti.engine.impl.context.Context;
import org.activiti.engine.impl.interceptor.Command;
import org.activiti.engine.impl.interceptor.CommandContext;
import org.activiti.engine.runtime.Job;
import org.apache.commons.lang3.concurrent.BasicThreadFactory;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 */
public class DefaultAsyncJobExecutor implements AsyncExecutor {

    private static Logger log = LoggerFactory.getLogger(DefaultAsyncJobExecutor.class);

    /**
     * The minimal number of threads that are kept alive in the threadpool for job execution
     */
    protected int corePoolSize = 2;

    /**
     * The maximum number of threads that are kept alive in the threadpool for job execution
     */
    protected int maxPoolSize = 10;

    /**
     * The time (in milliseconds) a thread used for job execution must be kept alive before it is destroyed. Default setting is 0. Having a non-default setting of 0 takes resources, but in the case of
     * many job executions it avoids creating new threads all the time.
     */
    protected long keepAliveTime = 5000L;

    /**
     * The size of the queue on which jobs to be executed are placed
     */
    protected int queueSize = 100;

    /**
     * The queue used for job execution work
     */
    protected BlockingQueue<Runnable> threadPoolQueue;

    /**
     * The executor service used for job execution
     */
    protected ExecutorService executorService;

    /**
     * The time (in seconds) that is waited to gracefully shut down the threadpool used for job execution
     */
    protected long secondsToWaitOnShutdown = 60L;

    protected Thread timerJobAcquisitionThread;

    protected Thread asyncJobAcquisitionThread;

    protected Thread resetExpiredJobThread;

    protected AcquireTimerJobsRunnable timerJobRunnable;

    protected AcquireAsyncJobsDueRunnable asyncJobsDueRunnable;

    protected ResetExpiredJobsRunnable resetExpiredJobsRunnable;

    protected ExecuteAsyncRunnableFactory executeAsyncRunnableFactory;

    protected boolean isAutoActivate;

    protected boolean isActive;

    protected boolean isMessageQueueMode;

    protected int maxTimerJobsPerAcquisition = 1;

    protected int maxAsyncJobsDuePerAcquisition = 1;

    protected int defaultTimerJobAcquireWaitTimeInMillis = 10 * 1000;

    protected int defaultAsyncJobAcquireWaitTimeInMillis = 10 * 1000;

    protected int defaultQueueSizeFullWaitTime = 0;

    protected String lockOwner = UUID.randomUUID().toString();

    protected int timerLockTimeInMillis = 5 * 60 * 1000;

    protected int asyncJobLockTimeInMillis = 5 * 60 * 1000;

    protected int retryWaitTimeInMillis = 500;

    protected int resetExpiredJobsInterval = 60 * 1000;

    protected int resetExpiredJobsPageSize = 3;

    // Job queue used when async executor is not yet started and jobs are already added.
    // This is mainly used for testing purpose.
    protected LinkedList<Job> temporaryJobQueue = new LinkedList<Job>();

    protected ProcessEngineConfigurationImpl processEngineConfiguration;

    public boolean executeAsyncJob(final Job job) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected Runnable createRunnableForJob(final Job job) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void start() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void executeTemporaryJobs() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public synchronized void shutdown() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void initAsyncJobExecutionThreadPool() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void stopExecutingAsyncJobs() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void startJobAcquisitionThread() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void startTimerAcquisitionThread() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void stopJobAcquisitionThread() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void stopTimerAcquisitionThread() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void startResetExpiredJobsThread() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void stopResetExpiredJobsThread() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void applyConfig(ProcessEngineConfigurationImpl processEngineConfiguration) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void applyLockConfig(ProcessEngineConfigurationImpl processEngineConfiguration) {
        timerLockTimeInMillis = processEngineConfiguration.getAsyncExecutorTimerLockTimeInMillis();
        asyncJobLockTimeInMillis = processEngineConfiguration.getAsyncExecutorAsyncJobLockTimeInMillis();
        if (processEngineConfiguration.getAsyncExecutorLockOwner() != null) {
            lockOwner = processEngineConfiguration.getAsyncExecutorLockOwner();
        }
    }

    private void applyQueueConfig(ProcessEngineConfigurationImpl processEngineConfiguration) {
        if (processEngineConfiguration.getAsyncExecutorThreadPoolQueue() != null) {
            threadPoolQueue = processEngineConfiguration.getAsyncExecutorThreadPoolQueue();
        }
        queueSize = processEngineConfiguration.getAsyncExecutorThreadPoolQueueSize();
        defaultQueueSizeFullWaitTime = processEngineConfiguration.getAsyncExecutorDefaultQueueSizeFullWaitTime();
    }

    private void applyThreadPoolConfig(ProcessEngineConfigurationImpl processEngineConfiguration) {
        corePoolSize = processEngineConfiguration.getAsyncExecutorCorePoolSize();
        maxPoolSize = processEngineConfiguration.getAsyncExecutorMaxPoolSize();
        keepAliveTime = processEngineConfiguration.getAsyncExecutorThreadKeepAliveTime();
    }

    /* getters and setters */
    public ProcessEngineConfigurationImpl getProcessEngineConfiguration() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setProcessEngineConfiguration(ProcessEngineConfigurationImpl processEngineConfiguration) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Thread getTimerJobAcquisitionThread() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setTimerJobAcquisitionThread(Thread timerJobAcquisitionThread) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Thread getAsyncJobAcquisitionThread() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setAsyncJobAcquisitionThread(Thread asyncJobAcquisitionThread) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Thread getResetExpiredJobThread() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setResetExpiredJobThread(Thread resetExpiredJobThread) {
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

    public boolean isMessageQueueMode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setMessageQueueMode(boolean isMessageQueueMode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getQueueSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setQueueSize(int queueSize) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getCorePoolSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setCorePoolSize(int corePoolSize) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getMaxPoolSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setMaxPoolSize(int maxPoolSize) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getKeepAliveTime() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setKeepAliveTime(long keepAliveTime) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getSecondsToWaitOnShutdown() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setSecondsToWaitOnShutdown(long secondsToWaitOnShutdown) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public BlockingQueue<Runnable> getThreadPoolQueue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setThreadPoolQueue(BlockingQueue<Runnable> threadPoolQueue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ExecutorService getExecutorService() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setExecutorService(ExecutorService executorService) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getLockOwner() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setLockOwner(String lockOwner) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getTimerLockTimeInMillis() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setTimerLockTimeInMillis(int timerLockTimeInMillis) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getAsyncJobLockTimeInMillis() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setAsyncJobLockTimeInMillis(int asyncJobLockTimeInMillis) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getMaxTimerJobsPerAcquisition() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setMaxTimerJobsPerAcquisition(int maxTimerJobsPerAcquisition) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getMaxAsyncJobsDuePerAcquisition() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setMaxAsyncJobsDuePerAcquisition(int maxAsyncJobsDuePerAcquisition) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getDefaultTimerJobAcquireWaitTimeInMillis() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setDefaultTimerJobAcquireWaitTimeInMillis(int defaultTimerJobAcquireWaitTimeInMillis) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getDefaultAsyncJobAcquireWaitTimeInMillis() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setDefaultAsyncJobAcquireWaitTimeInMillis(int defaultAsyncJobAcquireWaitTimeInMillis) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setTimerJobRunnable(AcquireTimerJobsRunnable timerJobRunnable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getDefaultQueueSizeFullWaitTimeInMillis() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setDefaultQueueSizeFullWaitTimeInMillis(int defaultQueueSizeFullWaitTime) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setAsyncJobsDueRunnable(AcquireAsyncJobsDueRunnable asyncJobsDueRunnable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setResetExpiredJobsRunnable(ResetExpiredJobsRunnable resetExpiredJobsRunnable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getRetryWaitTimeInMillis() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setRetryWaitTimeInMillis(int retryWaitTimeInMillis) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getResetExpiredJobsInterval() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setResetExpiredJobsInterval(int resetExpiredJobsInterval) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getResetExpiredJobsPageSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setResetExpiredJobsPageSize(int resetExpiredJobsPageSize) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ExecuteAsyncRunnableFactory getExecuteAsyncRunnableFactory() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setExecuteAsyncRunnableFactory(ExecuteAsyncRunnableFactory executeAsyncRunnableFactory) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
