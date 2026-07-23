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
package org.activiti.engine.impl.persistence.entity;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.activiti.bpmn.model.ActivitiListener;
import org.activiti.engine.ActivitiException;
import org.activiti.engine.ProcessEngineConfiguration;
import org.activiti.engine.delegate.event.ActivitiEventType;
import org.activiti.engine.delegate.event.impl.ActivitiEventBuilder;
import org.activiti.engine.impl.context.Context;
import org.activiti.engine.impl.db.BulkDeleteable;
import org.activiti.engine.impl.interceptor.CommandContext;
import org.activiti.engine.task.DelegationState;
import org.activiti.engine.task.IdentityLink;
import org.activiti.engine.task.IdentityLinkType;

/**
 */
public class TaskEntityImpl extends VariableScopeImpl implements TaskEntity, Serializable, BulkDeleteable {

    public static final String DELETE_REASON_COMPLETED = "completed";

    public static final String DELETE_REASON_DELETED = "deleted";

    private static final long serialVersionUID = 1L;

    protected String owner;

    // needed for v5 compatibility
    protected int assigneeUpdatedCount;

    // needed for v5 compatibility
    protected String originalAssignee;

    protected String assignee;

    protected DelegationState delegationState;

    protected String parentTaskId;

    protected String name;

    protected String localizedName;

    protected String description;

    protected String localizedDescription;

    protected int priority = DEFAULT_PRIORITY;

    // The time when the task has been created
    protected Date createTime;

    protected Date dueDate;

    protected int suspensionState = SuspensionState.ACTIVE.getStateCode();

    protected String category;

    protected boolean isIdentityLinksInitialized;

    protected List<IdentityLinkEntity> taskIdentityLinkEntities = new ArrayList<IdentityLinkEntity>();

    protected String executionId;

    protected ExecutionEntity execution;

    protected String processInstanceId;

    protected String taskProcessRootProcessInstanceId;

    protected ExecutionEntity processInstance;

    protected String processDefinitionId;

    protected String taskDefinitionKey;

    protected String formKey;

    protected boolean isDeleted;

    protected boolean isCanceled;

    protected String eventName;

    protected ActivitiListener currentActivitiListener;

    protected String tenantId = ProcessEngineConfiguration.NO_TENANT_ID;

    protected List<VariableInstanceEntity> queryVariables;

    protected boolean forcedUpdate;

    protected Date claimTime;

    protected Integer appVersion;

    protected String businessKey;

    public TaskEntityImpl() {
    }

    public Object getPersistentState() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getRevisionNext() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void forceUpdate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // variables //////////////////////////////////////////////////////////////////
    @Override
    protected VariableScopeImpl getParentVariableScope() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected void initializeVariableInstanceBackPointer(VariableInstanceEntity variableInstance) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected List<VariableInstanceEntity> loadVariableInstances() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected VariableInstanceEntity createVariableInstance(String variableName, Object value, ExecutionEntity sourceActivityExecution) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected void updateVariableInstance(VariableInstanceEntity variableInstance, Object value, ExecutionEntity sourceActivityExecution) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // execution //////////////////////////////////////////////////////////////////
    public ExecutionEntity getExecution() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // task assignment ////////////////////////////////////////////////////////////
    @Override
    public void addCandidateUser(String userId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void addCandidateUsers(Collection<String> candidateUsers) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void addCandidateGroup(String groupId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void addCandidateGroups(Collection<String> candidateGroups) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void addUserIdentityLink(String userId, String identityLinkType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void addUserIdentityLink(String userId, String identityLinkType, byte[] details) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void addGroupIdentityLink(String groupId, String identityLinkType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Set<IdentityLink> getCandidates() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void deleteCandidateGroup(String groupId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void deleteCandidateUser(String userId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void deleteGroupIdentityLink(String groupId, String identityLinkType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void deleteUserIdentityLink(String userId, String identityLinkType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<IdentityLinkEntity> getIdentityLinks() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setExecutionVariables(Map<String, Object> parameters) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setName(String taskName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setDescription(String description) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setAssignee(String assignee) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setOwner(String owner) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setDueDate(Date dueDate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setPriority(int priority) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setCategory(String category) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setParentTaskId(String parentTaskId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setBusinessKey(String businessKey) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getFormKey() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setFormKey(String formKey) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // Override from VariableScopeImpl
    @Override
    protected boolean isActivityIdUsedForDetails() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // Overridden to avoid fetching *all* variables (as is the case in the super // call)
    @Override
    protected VariableInstanceEntity getSpecificVariable(String variableName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected List<VariableInstanceEntity> getSpecificVariables(Collection<String> variableNames) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // regular getters and setters ////////////////////////////////////////////////////////
    public int getRevision() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setRevision(int revision) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getLocalizedName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setLocalizedName(String localizedName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getDescription() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getLocalizedDescription() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setLocalizedDescription(String localizedDescription) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Date getDueDate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getPriority() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Date getCreateTime() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setCreateTime(Date createTime) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getExecutionId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getProcessInstanceId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getTaskProcessRootProcessInstanceId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getProcessDefinitionId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setProcessDefinitionId(String processDefinitionId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getAssignee() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getOriginalAssignee() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getTaskDefinitionKey() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setTaskDefinitionKey(String taskDefinitionKey) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getEventName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setEventName(String eventName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ActivitiListener getCurrentActivitiListener() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setCurrentActivitiListener(ActivitiListener currentActivitiListener) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setExecutionId(String executionId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ExecutionEntity getProcessInstance() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setProcessInstance(ExecutionEntity processInstance) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setExecution(ExecutionEntity execution) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setProcessInstanceId(String processInstanceId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setTaskProcessRootProcessInstanceId(String taskProcessRootProcessInstanceId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getOwner() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public DelegationState getDelegationState() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setDelegationState(DelegationState delegationState) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getDelegationStateString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setDelegationStateString(String delegationStateString) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isDeleted() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setDeleted(boolean isDeleted) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isCanceled() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setCanceled(boolean isCanceled) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getParentTaskId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getBusinessKey() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<String, VariableInstanceEntity> getVariableInstanceEntities() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getSuspensionState() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setSuspensionState(int suspensionState) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getCategory() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isSuspended() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<String, Object> getTaskLocalVariables() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<String, Object> getProcessVariables() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getTenantId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setTenantId(String tenantId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<VariableInstanceEntity> getQueryVariables() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setQueryVariables(List<VariableInstanceEntity> queryVariables) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Date getClaimTime() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setClaimTime(Date claimTime) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Integer getAppVersion() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setAppVersion(Integer appVersion) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private String truncate(String string, int maxLength) {
        if (string != null) {
            return string.length() > maxLength ? string.substring(0, maxLength) : string;
        }
        return null;
    }
}
