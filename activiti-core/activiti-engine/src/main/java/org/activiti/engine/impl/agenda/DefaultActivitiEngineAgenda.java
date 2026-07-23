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
package org.activiti.engine.impl.agenda;

import java.util.LinkedList;
import org.activiti.engine.ActivitiEngineAgenda;
import org.activiti.engine.impl.interceptor.CommandContext;
import org.activiti.engine.impl.persistence.entity.ExecutionEntity;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 */
public class DefaultActivitiEngineAgenda implements ActivitiEngineAgenda {

    private static final Logger logger = LoggerFactory.getLogger(DefaultActivitiEngineAgenda.class);

    protected LinkedList<Runnable> operations = new LinkedList<Runnable>();

    protected CommandContext commandContext;

    public DefaultActivitiEngineAgenda(CommandContext commandContext) {
        this.commandContext = commandContext;
    }

    @Override
    public boolean isEmpty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Runnable getNextOperation() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void planOperation(Runnable operation) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void planContinueProcessOperation(ExecutionEntity execution) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void planContinueProcessSynchronousOperation(ExecutionEntity execution) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void planContinueProcessInCompensation(ExecutionEntity execution) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void planContinueMultiInstanceOperation(ExecutionEntity execution) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void planTakeOutgoingSequenceFlowsOperation(ExecutionEntity execution, boolean evaluateConditions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void planEndExecutionOperation(ExecutionEntity execution) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void planTriggerExecutionOperation(ExecutionEntity execution) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void planDestroyScopeOperation(ExecutionEntity execution) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void planExecuteInactiveBehaviorsOperation() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
