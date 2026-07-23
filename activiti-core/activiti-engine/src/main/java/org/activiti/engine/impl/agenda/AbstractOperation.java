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

import org.activiti.bpmn.model.FlowElement;
import org.activiti.bpmn.model.HasExecutionListeners;
import org.activiti.engine.Agenda;
import org.activiti.engine.delegate.ExecutionListener;
import org.activiti.engine.impl.interceptor.Command;
import org.activiti.engine.impl.interceptor.CommandContext;
import org.activiti.engine.impl.persistence.entity.ExecutionEntity;
import org.activiti.engine.impl.persistence.entity.ExecutionEntityManager;
import org.activiti.engine.impl.util.ProcessDefinitionUtil;

/**
 * Abstract superclass for all operation interfaces (which are {@link Runnable} instances),
 * exposing some shared helper methods and member fields to subclasses.
 *
 * An operations is a {@link Runnable} instance that is put on the {@link Agenda} during
 * the execution of a {@link Command}.
 */
public abstract class AbstractOperation implements Runnable {

    protected CommandContext commandContext;

    protected Agenda agenda;

    protected ExecutionEntity execution;

    public AbstractOperation() {
    }

    public AbstractOperation(CommandContext commandContext, ExecutionEntity execution) {
        this.commandContext = commandContext;
        this.execution = execution;
        this.agenda = commandContext.getAgenda();
    }

    protected FlowElement getCurrentFlowElement(final ExecutionEntity execution) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void executeExecutionListeners(HasExecutionListeners elementWithExecutionListeners, String eventType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void executeExecutionListeners(HasExecutionListeners elementWithExecutionListeners, ExecutionEntity executionEntity, String eventType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected ExecutionEntity findFirstParentScopeExecution(ExecutionEntity executionEntity) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CommandContext getCommandContext() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setCommandContext(CommandContext commandContext) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Agenda getAgenda() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setAgenda(DefaultActivitiEngineAgenda agenda) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ExecutionEntity getExecution() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setExecution(ExecutionEntity execution) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
