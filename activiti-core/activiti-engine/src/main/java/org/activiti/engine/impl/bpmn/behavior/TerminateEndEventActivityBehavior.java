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
package org.activiti.engine.impl.bpmn.behavior;

import java.util.List;
import org.activiti.bpmn.model.CallActivity;
import org.activiti.bpmn.model.FlowElement;
import org.activiti.bpmn.model.SubProcess;
import org.activiti.engine.delegate.DelegateExecution;
import org.activiti.engine.delegate.event.ActivitiEventType;
import org.activiti.engine.delegate.event.impl.ActivitiEventBuilder;
import org.activiti.engine.history.DeleteReason;
import org.activiti.engine.impl.cfg.ProcessEngineConfigurationImpl;
import org.activiti.engine.impl.context.Context;
import org.activiti.engine.impl.history.HistoryLevel;
import org.activiti.engine.impl.interceptor.CommandContext;
import org.activiti.engine.impl.persistence.entity.ExecutionEntity;
import org.activiti.engine.impl.persistence.entity.ExecutionEntityManager;
import org.activiti.engine.impl.persistence.entity.HistoricActivityInstanceEntity;

/**
 */
public class TerminateEndEventActivityBehavior extends FlowNodeActivityBehavior {

    private static final long serialVersionUID = 1L;

    protected boolean terminateAll;

    protected boolean terminateMultiInstance;

    public TerminateEndEventActivityBehavior() {
    }

    @Override
    public void execute(DelegateExecution execution) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void terminateAllBehaviour(DelegateExecution execution, CommandContext commandContext, ExecutionEntityManager executionEntityManager) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void defaultTerminateEndEventBehaviour(DelegateExecution execution, CommandContext commandContext, ExecutionEntityManager executionEntityManager) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void endAllHistoricActivities(String processInstanceId, String deleteReason) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void terminateMultiInstanceRoot(DelegateExecution execution, CommandContext commandContext, ExecutionEntityManager executionEntityManager) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void deleteExecutionEntities(ExecutionEntityManager executionEntityManager, ExecutionEntity rootExecutionEntity, String deleteReason) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void sendProcessInstanceCancelledEvent(DelegateExecution execution, FlowElement terminateEndEvent) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void dispatchExecutionCancelled(DelegateExecution execution, FlowElement terminateEndEvent) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String createDeleteReason(String activityId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isTerminateAll() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setTerminateAll(boolean terminateAll) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isTerminateMultiInstance() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setTerminateMultiInstance(boolean terminateMultiInstance) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
