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
package org.activiti.spring;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.DisposableBean;
import org.springframework.context.SmartLifecycle;

public abstract class AbstractActivitiSmartLifeCycle implements SmartLifecycle, DisposableBean {

    private static Logger logger = LoggerFactory.getLogger(AbstractActivitiSmartLifeCycle.class);

    private Object lifeCycleMonitor = new Object();

    private boolean autoStartup = true;

    private int phase = DEFAULT_PHASE;

    private volatile boolean running = false;

    public AbstractActivitiSmartLifeCycle() {
    }

    public abstract void doStart();

    public abstract void doStop();

    public void setAutoStartup(boolean autoStartup) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isAutoStartup() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setPhase(int phase) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getPhase() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void start() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void stop() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void stop(Runnable callback) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isRunning() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void destroy() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
