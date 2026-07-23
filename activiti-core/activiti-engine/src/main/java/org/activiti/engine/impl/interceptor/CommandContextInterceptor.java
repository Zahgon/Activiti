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

import org.activiti.engine.impl.cfg.ProcessEngineConfigurationImpl;
import org.activiti.engine.impl.context.Context;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 */
public class CommandContextInterceptor extends AbstractCommandInterceptor {

    private static final Logger log = LoggerFactory.getLogger(CommandContextInterceptor.class);

    protected CommandContextFactory commandContextFactory;

    protected ProcessEngineConfigurationImpl processEngineConfiguration;

    public CommandContextInterceptor() {
    }

    public CommandContextInterceptor(CommandContextFactory commandContextFactory, ProcessEngineConfigurationImpl processEngineConfiguration) {
        this.commandContextFactory = commandContextFactory;
        this.processEngineConfiguration = processEngineConfiguration;
    }

    public <T> T execute(CommandConfig config, Command<T> command) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CommandContextFactory getCommandContextFactory() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setCommandContextFactory(CommandContextFactory commandContextFactory) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfigurationImpl getProcessEngineConfiguration() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setProcessEngineContext(ProcessEngineConfigurationImpl processEngineContext) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
