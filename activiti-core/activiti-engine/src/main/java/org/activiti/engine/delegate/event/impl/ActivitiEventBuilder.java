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
package org.activiti.engine.delegate.event.impl;

import java.util.Map;
import org.activiti.bpmn.model.FlowElement;
import org.activiti.bpmn.model.FlowNode;
import org.activiti.engine.ActivitiException;
import org.activiti.engine.delegate.DelegateExecution;
import org.activiti.engine.delegate.event.ActivitiActivityCancelledEvent;
import org.activiti.engine.delegate.event.ActivitiActivityEvent;
import org.activiti.engine.delegate.event.ActivitiEntityEvent;
import org.activiti.engine.delegate.event.ActivitiEntityWithVariablesEvent;
import org.activiti.engine.delegate.event.ActivitiErrorEvent;
import org.activiti.engine.delegate.event.ActivitiEvent;
import org.activiti.engine.delegate.event.ActivitiEventType;
import org.activiti.engine.delegate.event.ActivitiExceptionEvent;
import org.activiti.engine.delegate.event.ActivitiMembershipEvent;
import org.activiti.engine.delegate.event.ActivitiMessageEvent;
import org.activiti.engine.delegate.event.ActivitiProcessCancelledEvent;
import org.activiti.engine.delegate.event.ActivitiProcessStartedEvent;
import org.activiti.engine.delegate.event.ActivitiSequenceFlowTakenEvent;
import org.activiti.engine.delegate.event.ActivitiSignalEvent;
import org.activiti.engine.delegate.event.ActivitiVariableEvent;
import org.activiti.engine.impl.bpmn.behavior.TerminateEndEventActivityBehavior;
import org.activiti.engine.impl.cfg.ProcessEngineConfigurationImpl;
import org.activiti.engine.impl.context.Context;
import org.activiti.engine.impl.context.ExecutionContext;
import org.activiti.engine.impl.el.ExpressionManager;
import org.activiti.engine.impl.persistence.entity.ExecutionEntity;
import org.activiti.engine.impl.persistence.entity.IdentityLinkEntity;
import org.activiti.engine.impl.persistence.entity.VariableInstanceEntity;
import org.activiti.engine.impl.variable.VariableType;
import org.activiti.engine.repository.ProcessDefinition;
import org.activiti.engine.runtime.Job;
import org.activiti.engine.runtime.ProcessInstance;
import org.activiti.engine.task.Task;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Builder class used to create {@link ActivitiEvent} implementations.
 */
public class ActivitiEventBuilder {

    private static final Logger LOGGER = LoggerFactory.getLogger(ActivitiEventBuilder.class);

    public static ActivitiEvent createGlobalEvent(ActivitiEventType type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ActivitiEvent createEvent(ActivitiEventType type, String executionId, String processInstanceId, String processDefinitionId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ActivitiEntityEvent createEntityEvent(ActivitiEventType type, Object entity) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("rawtypes")
    public static ActivitiProcessStartedEvent createProcessStartedEvent(final Object entity, final Map variables, final boolean localScope) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("rawtypes")
    public static ActivitiProcessStartedEvent createProcessStartedEvent(final Object entity, final Map variables, final boolean localScope, final String linkedProcessInstanceId, final String linkedProcessInstanceType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("rawtypes")
    public static ActivitiEntityWithVariablesEvent createEntityWithVariablesEvent(ActivitiEventType type, Object entity, Map variables, boolean localScope) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ActivitiSequenceFlowTakenEvent createSequenceFlowTakenEvent(ExecutionEntity executionEntity, ActivitiEventType type, String sequenceFlowId, String sourceActivityId, String sourceActivityName, String sourceActivityType, Object sourceActivityBehavior, String targetActivityId, String targetActivityName, String targetActivityType, Object targetActivityBehavior) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ActivitiEntityEvent createEntityEvent(ActivitiEventType type, Object entity, String executionId, String processInstanceId, String processDefinitionId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ActivitiEntityEvent createEntityExceptionEvent(ActivitiEventType type, Object entity, Throwable cause) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ActivitiEntityEvent createEntityExceptionEvent(ActivitiEventType type, Object entity, Throwable cause, String executionId, String processInstanceId, String processDefinitionId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ActivitiActivityEvent createActivityEvent(ActivitiEventType type, String activityId, String activityName, String executionId, String processInstanceId, String processDefinitionId, FlowElement flowElement) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ActivitiActivityEvent createActivityEvent(ActivitiEventType type, DelegateExecution execution, FlowElement flowElement) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected static String mayBeResolveExpression(String expression, DelegateExecution execution) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected static String parseActivityType(FlowNode flowNode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected static String parseActivityBehavior(FlowNode flowNode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ActivitiActivityCancelledEvent createActivityCancelledEvent(String activityId, String activityName, String executionId, String processInstanceId, String processDefinitionId, String activityType, Object cause) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ActivitiActivityCancelledEvent createActivityCancelledEvent(ExecutionEntity execution, Object cause) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ActivitiProcessCancelledEvent createProcessCancelledEvent(ProcessInstance processInstance, Object cause) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ActivitiSignalEvent createActivitiySignalledEvent(DelegateExecution execution, String signalName, Object payload) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ActivitiMessageEvent createMessageReceivedEvent(DelegateExecution execution, String messageName, String correlationKey, Object payload) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ActivitiMessageEvent createMessageWaitingEvent(DelegateExecution execution, String messageName, String correlationKey) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ActivitiMessageEvent createMessageSentEvent(DelegateExecution execution, String messageName, String correlationKey, Object payload) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static ActivitiMessageEvent createMessageEvent(ActivitiEventType type, DelegateExecution execution, String messageName, String correlationKey, Object payload) {
        ActivitiMessageEventImpl newEvent = new ActivitiMessageEventImpl(type);
        newEvent.setMessageName(messageName);
        newEvent.setMessageCorrelationKey(correlationKey);
        newEvent.setMessageData(payload);
        newEvent.setMessageBusinessKey(execution.getProcessInstanceBusinessKey());
        applyExecution(newEvent, execution);
        return newEvent;
    }

    public static ActivitiErrorEvent createErrorEvent(ActivitiEventType type, String activityId, String errorId, String errorCode, String executionId, String processInstanceId, String processDefinitionId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ActivitiVariableEvent createVariableEvent(ActivitiEventType type, String variableName, Object variableValue, VariableType variableType, String taskId, String executionId, String processInstanceId, String processDefinitionId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ActivitiVariableUpdatedEventImpl createVariableUpdateEvent(VariableInstanceEntity variableInstance, Object previousValue, String processInstanceId, String processDefinitionId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ActivitiMembershipEvent createMembershipEvent(ActivitiEventType type, String groupId, String userId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected static void populateEventWithCurrentContextAndActor(ActivitiEventImpl event, String actor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected static void populateEventWithCurrentContext(ActivitiEventImpl event) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static ActivitiSignalEvent createSignalEvent(ActivitiEventType type, DelegateExecution execution, String signalName, Object payload) {
        ActivitiSignalEventImpl newEvent = new ActivitiSignalEventImpl(type);
        newEvent.setSignalName(signalName);
        newEvent.setSignalData(payload);
        applyExecution(newEvent, execution);
        return newEvent;
    }

    private static void applyExecution(ActivitiActivityEventImpl newEvent, DelegateExecution execution) {
        if (execution != null) {
            newEvent.setActivityId(execution.getCurrentActivityId());
            newEvent.setExecutionId(execution.getId());
            newEvent.setProcessDefinitionId(execution.getProcessDefinitionId());
            newEvent.setProcessInstanceId(execution.getProcessInstanceId());
            if (execution.getCurrentFlowElement() instanceof FlowNode) {
                FlowNode flowNode = (FlowNode) execution.getCurrentFlowElement();
                newEvent.setActivityType(parseActivityType(flowNode));
                newEvent.setBehaviorClass(parseActivityBehavior(flowNode));
                newEvent.setActivityName(flowNode.getName());
            }
        }
    }

    public static ActivitiEvent createEntityEventWithActor(ActivitiEventType type, ExecutionEntity entity, String actor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
