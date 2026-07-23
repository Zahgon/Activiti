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

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import org.activiti.bpmn.model.Activity;
import org.activiti.bpmn.model.AdhocSubProcess;
import org.activiti.bpmn.model.BoundaryEvent;
import org.activiti.bpmn.model.CancelEventDefinition;
import org.activiti.bpmn.model.FlowElement;
import org.activiti.bpmn.model.FlowNode;
import org.activiti.bpmn.model.Gateway;
import org.activiti.bpmn.model.SequenceFlow;
import org.activiti.bpmn.model.SubProcess;
import org.activiti.bpmn.model.ThrowEvent;
import org.activiti.bpmn.model.helper.LinkThrowEventFlowNodeHelper;
import org.activiti.engine.ActivitiException;
import org.activiti.engine.delegate.ExecutionListener;
import org.activiti.engine.delegate.Expression;
import org.activiti.engine.delegate.event.ActivitiEventType;
import org.activiti.engine.delegate.event.impl.ActivitiEventBuilder;
import org.activiti.engine.impl.Condition;
import org.activiti.engine.impl.bpmn.behavior.MultiInstanceActivityBehavior;
import org.activiti.engine.impl.bpmn.helper.SkipExpressionUtil;
import org.activiti.engine.impl.context.Context;
import org.activiti.engine.impl.el.UelExpressionCondition;
import org.activiti.engine.impl.interceptor.CommandContext;
import org.activiti.engine.impl.persistence.entity.ExecutionEntity;
import org.activiti.engine.impl.persistence.entity.ExecutionEntityManager;
import org.activiti.engine.impl.util.CollectionUtil;
import org.activiti.engine.impl.util.condition.ConditionUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Operation that leaves the {@link FlowElement} where the {@link ExecutionEntity} is currently at
 * and leaves it following the sequence flow.
 */
public class TakeOutgoingSequenceFlowsOperation extends AbstractOperation {

    private static final Logger logger = LoggerFactory.getLogger(TakeOutgoingSequenceFlowsOperation.class);

    protected boolean evaluateConditions;

    public TakeOutgoingSequenceFlowsOperation(CommandContext commandContext, ExecutionEntity executionEntity, boolean evaluateConditions) {
        super(commandContext, executionEntity);
        this.evaluateConditions = evaluateConditions;
    }

    @Override
    public void run() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void handleFlowNode(FlowNode flowNode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void handleActivityEnd(FlowNode flowNode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void leaveFlowNode(FlowNode flowNode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void handleAdhocSubProcess(FlowNode flowNode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void handleSequenceFlow() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void cleanupCompensation() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void cleanupExecutions(FlowElement currentFlowElement) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // Compensation helper methods
    protected ExecutionEntity findNextParentScopeExecutionWithAllEndedChildExecutions(ExecutionEntity executionEntity, ExecutionEntity executionEntityToIgnore) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected boolean allChildExecutionsEnded(ExecutionEntity parentExecutionEntity, ExecutionEntity executionEntityToIgnore) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void handleBoundaryEvent(FlowNode flowNode) {
        if (flowNode instanceof BoundaryEvent) {
            BoundaryEvent event = (BoundaryEvent) flowNode;
            final Activity activity = event.getAttachedToRef();
            if (CollectionUtil.isNotEmpty(activity.getExecutionListeners())) {
                executeExecutionListeners(activity, ExecutionListener.EVENTNAME_END);
            }
        }
    }
}
