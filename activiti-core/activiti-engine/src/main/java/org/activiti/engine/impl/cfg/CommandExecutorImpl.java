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
package org.activiti.engine.impl.cfg;

import org.activiti.engine.impl.interceptor.Command;
import org.activiti.engine.impl.interceptor.CommandConfig;
import org.activiti.engine.impl.interceptor.CommandExecutor;
import org.activiti.engine.impl.interceptor.CommandInterceptor;

/**
 * Command executor that passes commands to the first interceptor in the chain. If no {@link CommandConfig} is passed, the default configuration will be used.
 */
public class CommandExecutorImpl implements CommandExecutor {

    protected CommandConfig defaultConfig;

    protected CommandInterceptor first;

    public CommandExecutorImpl(CommandConfig defaultConfig, CommandInterceptor first) {
        this.defaultConfig = defaultConfig;
        this.first = first;
    }

    public CommandInterceptor getFirst() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setFirst(CommandInterceptor commandInterceptor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public CommandConfig getDefaultConfig() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <T> T execute(Command<T> command) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <T> T execute(CommandConfig config, Command<T> command) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
