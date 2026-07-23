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

import org.activiti.engine.ActivitiException;
import org.activiti.engine.ActivitiOptimisticLockingException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Intercepts {@link ActivitiOptimisticLockingException} and tries to run the same command again. The number of retries and the time waited between retries is configurable.
 */
public class RetryInterceptor extends AbstractCommandInterceptor {

    private static Logger log = LoggerFactory.getLogger(RetryInterceptor.class);

    protected int numOfRetries = 3;

    protected int waitTimeInMs = 50;

    protected int waitIncreaseFactor = 5;

    public <T> T execute(CommandConfig config, Command<T> command) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void waitBeforeRetry(long waitTime) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setNumOfRetries(int numOfRetries) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setWaitIncreaseFactor(int waitIncreaseFactor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setWaitTimeInMs(int waitTimeInMs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getNumOfRetries() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getWaitIncreaseFactor() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getWaitTimeInMs() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
