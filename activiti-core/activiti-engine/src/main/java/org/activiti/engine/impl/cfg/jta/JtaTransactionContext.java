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
package org.activiti.engine.impl.cfg.jta;

import jakarta.transaction.RollbackException;
import jakarta.transaction.Status;
import jakarta.transaction.Synchronization;
import jakarta.transaction.SystemException;
import jakarta.transaction.Transaction;
import jakarta.transaction.TransactionManager;
import org.activiti.engine.ActivitiException;
import org.activiti.engine.impl.cfg.TransactionContext;
import org.activiti.engine.impl.cfg.TransactionListener;
import org.activiti.engine.impl.cfg.TransactionState;
import org.activiti.engine.impl.context.Context;
import org.activiti.engine.impl.interceptor.CommandContext;

/**
 */
public class JtaTransactionContext implements TransactionContext {

    protected final TransactionManager transactionManager;

    public JtaTransactionContext(TransactionManager transactionManager) {
        this.transactionManager = transactionManager;
    }

    public void commit() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void rollback() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected Transaction getTransaction() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addTransactionListener(TransactionState transactionState, final TransactionListener transactionListener) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static class TransactionStateSynchronization implements Synchronization {

        protected final TransactionListener transactionListener;

        protected final TransactionState transactionState;

        private final CommandContext commandContext;

        public TransactionStateSynchronization(TransactionState transactionState, TransactionListener transactionListener, CommandContext commandContext) {
            this.transactionState = transactionState;
            this.transactionListener = transactionListener;
            this.commandContext = commandContext;
        }

        public void beforeCompletion() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void afterCompletion(int status) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
