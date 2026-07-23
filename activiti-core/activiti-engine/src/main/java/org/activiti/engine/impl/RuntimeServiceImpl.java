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
package org.activiti.engine.impl;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.activiti.bpmn.model.FlowNode;
import org.activiti.engine.ActivitiIllegalArgumentException;
import org.activiti.engine.RuntimeService;
import org.activiti.engine.delegate.event.ActivitiEvent;
import org.activiti.engine.delegate.event.ActivitiEventListener;
import org.activiti.engine.delegate.event.ActivitiEventType;
import org.activiti.engine.impl.cmd.ActivateProcessInstanceCmd;
import org.activiti.engine.impl.cmd.AddEventListenerCommand;
import org.activiti.engine.impl.cmd.AddIdentityLinkForProcessInstanceCmd;
import org.activiti.engine.impl.cmd.CompleteAdhocSubProcessCmd;
import org.activiti.engine.impl.cmd.CreateProcessInstanceCmd;
import org.activiti.engine.impl.cmd.DeleteIdentityLinkForProcessInstanceCmd;
import org.activiti.engine.impl.cmd.DeleteProcessInstanceCmd;
import org.activiti.engine.impl.cmd.DispatchEventCommand;
import org.activiti.engine.impl.cmd.ExecuteActivityForAdhocSubProcessCmd;
import org.activiti.engine.impl.cmd.FindActiveActivityIdsCmd;
import org.activiti.engine.impl.cmd.GetDataObjectCmd;
import org.activiti.engine.impl.cmd.GetDataObjectsCmd;
import org.activiti.engine.impl.cmd.GetEnabledActivitiesForAdhocSubProcessCmd;
import org.activiti.engine.impl.cmd.GetExecutionVariableCmd;
import org.activiti.engine.impl.cmd.GetExecutionVariableInstanceCmd;
import org.activiti.engine.impl.cmd.GetExecutionVariableInstancesCmd;
import org.activiti.engine.impl.cmd.GetExecutionVariablesCmd;
import org.activiti.engine.impl.cmd.GetExecutionsVariablesCmd;
import org.activiti.engine.impl.cmd.GetIdentityLinksForProcessInstanceCmd;
import org.activiti.engine.impl.cmd.GetProcessInstanceEventsCmd;
import org.activiti.engine.impl.cmd.HasExecutionVariableCmd;
import org.activiti.engine.impl.cmd.MessageEventReceivedCmd;
import org.activiti.engine.impl.cmd.RemoveEventListenerCommand;
import org.activiti.engine.impl.cmd.RemoveExecutionVariablesCmd;
import org.activiti.engine.impl.cmd.SetExecutionVariablesCmd;
import org.activiti.engine.impl.cmd.SetProcessInstanceBusinessKeyCmd;
import org.activiti.engine.impl.cmd.SetProcessInstanceNameCmd;
import org.activiti.engine.impl.cmd.SignalEventReceivedCmd;
import org.activiti.engine.impl.cmd.StartCreatedProcessInstanceCmd;
import org.activiti.engine.impl.cmd.StartProcessInstanceByMessageCmd;
import org.activiti.engine.impl.cmd.StartProcessInstanceCmd;
import org.activiti.engine.impl.cmd.SuspendProcessInstanceCmd;
import org.activiti.engine.impl.cmd.TriggerCmd;
import org.activiti.engine.impl.persistence.entity.VariableInstance;
import org.activiti.engine.impl.runtime.ProcessInstanceBuilderImpl;
import org.activiti.engine.runtime.DataObject;
import org.activiti.engine.runtime.Execution;
import org.activiti.engine.runtime.ExecutionQuery;
import org.activiti.engine.runtime.NativeExecutionQuery;
import org.activiti.engine.runtime.NativeProcessInstanceQuery;
import org.activiti.engine.runtime.ProcessInstance;
import org.activiti.engine.runtime.ProcessInstanceBuilder;
import org.activiti.engine.runtime.ProcessInstanceQuery;
import org.activiti.engine.task.Event;
import org.activiti.engine.task.IdentityLink;
import org.activiti.engine.task.IdentityLinkType;

public class RuntimeServiceImpl extends ServiceImpl implements RuntimeService {

    public ProcessInstance startProcessInstanceByKey(String processDefinitionKey) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessInstance startProcessInstanceByKey(String processDefinitionKey, String businessKey) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessInstance startProcessInstanceByKey(String processDefinitionKey, Map<String, Object> variables) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessInstance startProcessInstanceByKey(String processDefinitionKey, String businessKey, Map<String, Object> variables) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessInstance startProcessInstanceByKeyAndTenantId(String processDefinitionKey, String tenantId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessInstance startProcessInstanceByKeyAndTenantId(String processDefinitionKey, String businessKey, String tenantId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessInstance startProcessInstanceByKeyAndTenantId(String processDefinitionKey, Map<String, Object> variables, String tenantId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessInstance startProcessInstanceByKeyAndTenantId(String processDefinitionKey, String businessKey, Map<String, Object> variables, String tenantId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessInstance startProcessInstanceById(String processDefinitionId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessInstance startProcessInstanceById(String processDefinitionId, String businessKey) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessInstance startProcessInstanceById(String processDefinitionId, Map<String, Object> variables) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessInstance startProcessInstanceById(String processDefinitionId, String businessKey, Map<String, Object> variables) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void deleteProcessInstance(String processInstanceId, String deleteReason) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ExecutionQuery createExecutionQuery() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public NativeExecutionQuery createNativeExecutionQuery() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public NativeProcessInstanceQuery createNativeProcessInstanceQuery() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void updateBusinessKey(String processInstanceId, String businessKey) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<String, Object> getVariables(String executionId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<String, VariableInstance> getVariableInstances(String executionId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<VariableInstance> getVariableInstancesByExecutionIds(Set<String> executionIds) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<String, Object> getVariablesLocal(String executionId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<String, VariableInstance> getVariableInstancesLocal(String executionId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<String, Object> getVariables(String executionId, Collection<String> variableNames) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<String, VariableInstance> getVariableInstances(String executionId, Collection<String> variableNames) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<String, Object> getVariablesLocal(String executionId, Collection<String> variableNames) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<String, VariableInstance> getVariableInstancesLocal(String executionId, Collection<String> variableNames) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Object getVariable(String executionId, String variableName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public VariableInstance getVariableInstance(String executionId, String variableName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public <T> T getVariable(String executionId, String variableName, Class<T> variableClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasVariable(String executionId, String variableName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Object getVariableLocal(String executionId, String variableName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public VariableInstance getVariableInstanceLocal(String executionId, String variableName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public <T> T getVariableLocal(String executionId, String variableName, Class<T> variableClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasVariableLocal(String executionId, String variableName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setVariable(String executionId, String variableName, Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setVariableLocal(String executionId, String variableName, Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setVariables(String executionId, Map<String, ? extends Object> variables) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setVariablesLocal(String executionId, Map<String, ? extends Object> variables) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void removeVariable(String executionId, String variableName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void removeVariableLocal(String executionId, String variableName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void removeVariables(String executionId, Collection<String> variableNames) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void removeVariablesLocal(String executionId, Collection<String> variableNames) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Map<String, DataObject> getDataObjects(String executionId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Map<String, DataObject> getDataObjects(String executionId, String locale, boolean withLocalizationFallback) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Map<String, DataObject> getDataObjectsLocal(String executionId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Map<String, DataObject> getDataObjectsLocal(String executionId, String locale, boolean withLocalizationFallback) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Map<String, DataObject> getDataObjects(String executionId, Collection<String> dataObjectNames) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Map<String, DataObject> getDataObjects(String executionId, Collection<String> dataObjectNames, String locale, boolean withLocalizationFallback) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Map<String, DataObject> getDataObjectsLocal(String executionId, Collection<String> dataObjects) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Map<String, DataObject> getDataObjectsLocal(String executionId, Collection<String> dataObjectNames, String locale, boolean withLocalizationFallback) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DataObject getDataObject(String executionId, String dataObject) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DataObject getDataObject(String executionId, String dataObjectName, String locale, boolean withLocalizationFallback) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DataObject getDataObjectLocal(String executionId, String dataObjectName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DataObject getDataObjectLocal(String executionId, String dataObjectName, String locale, boolean withLocalizationFallback) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void signal(String executionId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void trigger(String executionId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void signal(String executionId, Map<String, Object> processVariables) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void trigger(String executionId, Map<String, Object> processVariables) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void trigger(String executionId, Map<String, Object> processVariables, Map<String, Object> transientVariables) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addUserIdentityLink(String processInstanceId, String userId, String identityLinkType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addUserIdentityLink(String processInstanceId, String userId, String identityLinkType, byte[] details) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addGroupIdentityLink(String processInstanceId, String groupId, String identityLinkType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addParticipantUser(String processInstanceId, String userId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addParticipantGroup(String processInstanceId, String groupId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void deleteParticipantUser(String processInstanceId, String userId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void deleteParticipantGroup(String processInstanceId, String groupId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void deleteUserIdentityLink(String processInstanceId, String userId, String identityLinkType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void deleteGroupIdentityLink(String processInstanceId, String groupId, String identityLinkType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<IdentityLink> getIdentityLinksForProcessInstance(String processInstanceId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessInstanceQuery createProcessInstanceQuery() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<String> getActiveActivityIds(String executionId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void suspendProcessInstanceById(String processInstanceId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void activateProcessInstanceById(String processInstanceId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessInstance startProcessInstanceByMessage(String messageName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessInstance startProcessInstanceByMessageAndTenantId(String messageName, String tenantId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessInstance startProcessInstanceByMessage(String messageName, String businessKey) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessInstance startProcessInstanceByMessageAndTenantId(String messageName, String businessKey, String tenantId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessInstance startProcessInstanceByMessage(String messageName, Map<String, Object> processVariables) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessInstance startProcessInstanceByMessageAndTenantId(String messageName, Map<String, Object> processVariables, String tenantId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessInstance startProcessInstanceByMessage(String messageName, String businessKey, Map<String, Object> processVariables) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ProcessInstance startProcessInstanceByMessageAndTenantId(String messageName, String businessKey, Map<String, Object> processVariables, String tenantId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void signalEventReceived(String signalName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void signalEventReceivedWithTenantId(String signalName, String tenantId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void signalEventReceivedAsync(String signalName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void signalEventReceivedAsyncWithTenantId(String signalName, String tenantId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void signalEventReceived(String signalName, Map<String, Object> processVariables) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void signalEventReceivedWithTenantId(String signalName, Map<String, Object> processVariables, String tenantId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void signalEventReceived(String signalName, String executionId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void signalEventReceived(String signalName, String executionId, Map<String, Object> processVariables) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void signalEventReceivedAsync(String signalName, String executionId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void messageEventReceived(String messageName, String executionId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void messageEventReceived(String messageName, String executionId, Map<String, Object> processVariables) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void messageEventReceivedAsync(String messageName, String executionId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void addEventListener(ActivitiEventListener listenerToAdd) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void addEventListener(ActivitiEventListener listenerToAdd, ActivitiEventType... types) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void removeEventListener(ActivitiEventListener listenerToRemove) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void dispatchEvent(ActivitiEvent event) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setProcessInstanceName(String processInstanceId, String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<Event> getProcessInstanceEvents(String processInstanceId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<FlowNode> getEnabledActivitiesFromAdhocSubProcess(String executionId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Execution executeActivityInAdhocSubProcess(String executionId, String activityId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void completeAdhocSubProcess(String executionId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ProcessInstanceBuilder createProcessInstanceBuilder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ProcessInstance startCreatedProcessInstance(ProcessInstance createdProcessInstance, Map<String, Object> variables) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessInstance startProcessInstance(ProcessInstanceBuilderImpl processInstanceBuilder) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessInstance createProcessInstance(ProcessInstanceBuilderImpl processInstanceBuilder) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
