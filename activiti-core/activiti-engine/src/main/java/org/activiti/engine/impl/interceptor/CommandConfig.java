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

import org.activiti.engine.impl.cfg.TransactionPropagation;

/**
 * Configuration settings for the command interceptor chain.
 *
 * Instances of this class are immutable, and thus thread- and share-safe.
 */
public class CommandConfig {

    private boolean contextReusePossible;

    private TransactionPropagation propagation;

    public CommandConfig() {
        this.contextReusePossible = true;
        this.propagation = TransactionPropagation.REQUIRED;
    }

    public CommandConfig(boolean contextReusePossible) {
        this.contextReusePossible = contextReusePossible;
        this.propagation = TransactionPropagation.REQUIRED;
    }

    public CommandConfig(boolean contextReusePossible, TransactionPropagation transactionPropagation) {
        this.contextReusePossible = contextReusePossible;
        this.propagation = transactionPropagation;
    }

    protected CommandConfig(CommandConfig commandConfig) {
        this.contextReusePossible = commandConfig.contextReusePossible;
        this.propagation = commandConfig.propagation;
    }

    public boolean isContextReusePossible() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TransactionPropagation getTransactionPropagation() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CommandConfig setContextReusePossible(boolean contextReusePossible) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CommandConfig transactionRequired() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CommandConfig transactionRequiresNew() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CommandConfig transactionNotSupported() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
