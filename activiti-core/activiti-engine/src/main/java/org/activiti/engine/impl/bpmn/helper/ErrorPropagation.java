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
package org.activiti.engine.impl.bpmn.helper;

import java.util.*;
import org.activiti.bpmn.model.*;
import org.activiti.bpmn.model.Error;
import org.activiti.bpmn.model.Process;
import org.activiti.engine.delegate.BpmnError;
import org.activiti.engine.delegate.DelegateExecution;
import org.activiti.engine.delegate.event.ActivitiEventType;
import org.activiti.engine.delegate.event.impl.ActivitiEventBuilder;
import org.activiti.engine.impl.context.Context;
import org.activiti.engine.impl.persistence.entity.ExecutionEntity;
import org.activiti.engine.impl.persistence.entity.ExecutionEntityManager;
import org.activiti.engine.impl.util.CollectionUtil;
import org.activiti.engine.impl.util.ProcessDefinitionUtil;
import org.activiti.engine.impl.util.ReflectUtil;
import org.apache.commons.lang3.StringUtils;

/**
 * This class is responsible for finding and executing error handlers for BPMN Errors.
 *
 * Possible error handlers include Error Intermediate Events and Error Event Sub-Processes.
 */
public class ErrorPropagation {

    public static void propagateError(BpmnError error, DelegateExecution execution) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void propagateError(String errorRef, DelegateExecution execution) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected static boolean executeCatch(Map<String, List<Event>> eventMap, DelegateExecution delegateExecution, Error error) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static boolean isCallActivity(DelegateExecution delegateExecution) {
        return !delegateExecution.getProcessInstanceId().equals(delegateExecution.getRootProcessInstanceId());
    }

    protected static boolean findCatchingEventsAndExecuteCatchForCallActivity(String errorRef, DelegateExecution execution) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static String getErrorCodeFromExecution(DelegateExecution execution, String errorRef) {
        if (execution == null || errorRef == null) {
            return null;
        }
        BpmnModel bpmnModel = ProcessDefinitionUtil.getBpmnModel(execution.getProcessDefinitionId());
        return bpmnModel != null ? bpmnModel.getErrorCode(errorRef) : null;
    }

    private static void deleteProcessInstanceEntity(String errorRef, DelegateExecution execution, ExecutionEntityManager executionEntityManager, String processInstanceId) {
        ExecutionEntity processInstanceEntity = executionEntityManager.findById(processInstanceId);
        executionEntityManager.deleteProcessInstanceExecutionEntity(processInstanceEntity.getId(), execution.getCurrentFlowElement() != null ? execution.getCurrentFlowElement().getId() : null, "ERROR_EVENT " + errorRef, false, false);
        dispatchProcessErroredEvent(processInstanceEntity);
    }

    private static void dispatchProcessErroredEvent(ExecutionEntity processInstanceEntity) {
        if (Context.getProcessEngineConfiguration() != null && Context.getProcessEngineConfiguration().getEventDispatcher().isEnabled()) {
            Context.getProcessEngineConfiguration().getEventDispatcher().dispatchEvent(ActivitiEventBuilder.createEntityEvent(ActivitiEventType.PROCESS_COMPLETED_WITH_ERROR_END_EVENT, processInstanceEntity));
        }
    }

    protected static void executeEventHandler(Event event, ExecutionEntity parentExecution, ExecutionEntity currentExecution, Error error) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected static Map<String, List<Event>> findCatchingEventsForProcess(String processDefinitionId, Error error) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static Map<String, List<Event>> findCatchingEventSubprocesses(Process process, BpmnModel bpmnModel, String compareErrorCode) {
        Map<String, List<Event>> eventMap = new LinkedHashMap<>();
        List<EventSubProcess> subProcesses = process.findFlowElementsOfType(EventSubProcess.class, true);
        List<EventSubProcess> eventSubprocessesWithoutErrorCode = new ArrayList<>();
        for (EventSubProcess eventSubProcess : subProcesses) {
            for (FlowElement flowElement : eventSubProcess.getFlowElements()) {
                if (flowElement instanceof StartEvent startEvent) {
                    startEvent.getErrorEventDefinition().ifPresent(errorEventDef -> {
                        String eventErrorCode = retrieveErrorCode(bpmnModel, errorEventDef.getErrorRef());
                        if (isErrorCodeMatching(eventErrorCode, compareErrorCode)) {
                            if (eventErrorCode == null) {
                                eventSubprocessesWithoutErrorCode.add(eventSubProcess);
                            } else {
                                addEventSubprocessToMap(eventMap, eventSubProcess, startEvent);
                            }
                        }
                    });
                }
            }
        }
        for (EventSubProcess eventSubProcess : eventSubprocessesWithoutErrorCode) {
            for (FlowElement flowElement : eventSubProcess.getFlowElements()) {
                if (flowElement instanceof StartEvent startEvent) {
                    startEvent.getErrorEventDefinition().ifPresent(errorEventDef -> {
                        addEventSubprocessToMap(eventMap, eventSubProcess, startEvent);
                    });
                }
            }
        }
        return eventMap;
    }

    private static void addEventSubprocessToMap(Map<String, List<Event>> eventMap, EventSubProcess eventSubProcess, StartEvent startEvent) {
        eventMap.computeIfAbsent(eventSubProcess.getId(), k -> new ArrayList<>()).add(startEvent);
    }

    private static Map<String, List<Event>> findCatchingBoundaryEvents(Process process, BpmnModel bpmnModel, String compareErrorCode) {
        Map<String, List<Event>> eventMap = new LinkedHashMap<>();
        List<BoundaryEvent> boundaryEvents = process.findFlowElementsOfType(BoundaryEvent.class, true);
        List<BoundaryEvent> boundaryEventsWithoutErrorCode = new ArrayList<>();
        for (BoundaryEvent boundaryEvent : boundaryEvents) {
            if (boundaryEvent.getAttachedToRefId() != null) {
                boundaryEvent.getErrorEventDefinition().ifPresent(errorEventDef -> {
                    String eventErrorCode = retrieveErrorCode(bpmnModel, errorEventDef.getErrorRef());
                    if (isErrorCodeMatching(eventErrorCode, compareErrorCode)) {
                        if (eventErrorCode == null) {
                            boundaryEventsWithoutErrorCode.add(boundaryEvent);
                        } else {
                            addBoundaryEventToMap(eventMap, boundaryEvent);
                        }
                    }
                });
            }
        }
        for (BoundaryEvent boundaryEvent : boundaryEventsWithoutErrorCode) {
            addBoundaryEventToMap(eventMap, boundaryEvent);
        }
        return eventMap;
    }

    private static void addBoundaryEventToMap(Map<String, List<Event>> eventMap, BoundaryEvent boundaryEvent) {
        eventMap.computeIfAbsent(boundaryEvent.getAttachedToRefId(), k -> new ArrayList<>()).add(boundaryEvent);
    }

    private static boolean isErrorCodeMatching(String eventErrorCode, String compareErrorCode) {
        return eventErrorCode == null || compareErrorCode == null || eventErrorCode.equals(compareErrorCode);
    }

    public static boolean mapException(Exception e, ExecutionEntity execution, List<MapExceptionEntry> exceptionMap) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected static String findMatchingExceptionMapping(Exception e, List<MapExceptionEntry> exceptionMap) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected static String retrieveErrorCode(BpmnModel bpmnModel, String errorRef) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
