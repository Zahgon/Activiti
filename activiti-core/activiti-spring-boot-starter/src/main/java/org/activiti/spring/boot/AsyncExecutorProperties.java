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
package org.activiti.spring.boot;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "spring.activiti.async-executor")
public class AsyncExecutorProperties {

    private int retryWaitTimeInMillis = 500;

    /**
     * The number of retries for a job. Default value is 3.
     */
    private int numberOfRetries = 3;

    /**
     * The minimal number of threads that are kept alive in the threadpool for job
     * execution. Default value = 2.
     */
    private int corePoolSize = 2;

    /**
     * The maximum number of threads that are created in the threadpool for job
     * execution. Default value = 10.
     */
    private int maxPoolSize = 10;

    /**
     * The time (in milliseconds) a thread used for job execution must be kept
     * alive before it is destroyed. Default setting is 5 seconds. Having a
     * setting > 0 takes resources, but in the case of many job executions it
     * avoids creating new threads all the time. If 0, threads will be destroyed
     * after they've been used for job execution.
     */
    private long keepAliveTime = 5000L;

    /**
     * The size of the queue on which jobs to be executed are placed, before they
     * are actually executed. Default value = 100.
     */
    private int queueSize = 100;

    /**
     * The time (in seconds) that is waited to gracefully shut down the threadpool
     * used for job execution when the a shutdown on the executor (or process
     * engine) is requested. Default value = 60.
     */
    private long secondsToWaitOnShutdown = 60L;

    /**
     * The number of timer jobs that are acquired during one query (before a job
     * is executed, an acquirement thread fetches jobs from the database and puts
     * them on the queue).
     *
     * Default value = 1, as this lowers the potential on optimistic locking
     * exceptions. Change this value if you know what you are doing.
     */
    private int maxTimerJobsPerAcquisition = 1;

    /**
     * The number of async jobs that are acquired during one query (before a job
     * is executed, an acquirement thread fetches jobs from the database and puts
     * them on the queue).
     *
     * Default value = 1, as this lowers the potential on optimistic locking
     * exceptions. Change this value if you know what you are doing.
     */
    private int maxAsyncJobsDuePerAcquisition = 1;

    /**
     * The time (in milliseconds) the timer acquisition thread will wait to
     * execute the next acquirement query. This happens when no new timer jobs
     * were found or when less timer jobs have been fetched than set. Default value = 10
     * seconds.
     */
    private int defaultTimerJobAcquireWaitTimeInMillis = 10 * 1000;

    /**
     * The time (in milliseconds) the async job acquisition thread will wait to
     * execute the next acquirement query. This happens when no new async jobs
     * were found or when less async jobs have been fetched than set.
     *
     * Default value = 10 seconds.
     */
    private int defaultAsyncJobAcquireWaitTimeInMillis = 10 * 1000;

    /**
     * The time (in milliseconds) the async job (both timer and async continuations) acquisition thread will
     * wait when the queueu is full to execute the next query. By default set to 0 (for backwards compatibility)
     */
    private int defaultQueueSizeFullWaitTime = 0;

    /**
     * The amount of time (in milliseconds) a timer job is locked when acquired by
     * the async executor. During this period of time, no other async executor
     * will try to acquire and lock this job.
     *
     * Default value = 5 minutes;
     */
    private int timerLockTimeInMillis = 5 * 60 * 1000;

    /**
     * The amount of time (in milliseconds) an async job is locked when acquired
     * by the async executor. During this period of time, no other async executor
     * will try to acquire and lock this job.
     *
     * Default value = 5 minutes;
     */
    private int asyncJobLockTimeInMillis = 5 * 60 * 1000;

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
    private int resetExpiredJobsInterval = 60 * 1000;

    /**
     * The 'cleanup' thread resets expired jobs  so they can be re-acquired by other executors.
     * This setting defines the size of the page being used when fetching these expired jobs.
     */
    private int resetExpiredJobsPageSize = 3;

    /**
     * Set this to true when using the message queue based job executor. Default is false.
     */
    private boolean messageQueueMode = false;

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

    public int getQueueSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setQueueSize(int queueSize) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getSecondsToWaitOnShutdown() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setSecondsToWaitOnShutdown(long secondsToWaitOnShutdown) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isMessageQueueMode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setMessageQueueMode(boolean isMessageQueueMode) {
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

    public int getDefaultQueueSizeFullWaitTime() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setDefaultQueueSizeFullWaitTime(int defaultQueueSizeFullWaitTime) {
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

    public int getNumberOfRetries() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setNumberOfRetries(int numberOfRetries) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
