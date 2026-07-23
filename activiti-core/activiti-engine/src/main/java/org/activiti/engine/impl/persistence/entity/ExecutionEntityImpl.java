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

import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.activiti.bpmn.model.ActivitiListener;
import org.activiti.bpmn.model.FlowElement;
import org.activiti.engine.ActivitiException;
import org.activiti.engine.ProcessEngineConfiguration;
import org.activiti.engine.delegate.event.ActivitiEventType;
import org.activiti.engine.delegate.event.impl.ActivitiEventBuilder;
import org.activiti.engine.impl.context.Context;
import org.activiti.engine.impl.interceptor.CommandContext;
import org.activiti.engine.impl.persistence.CountingExecutionEntity;
import org.activiti.engine.impl.util.ProcessDefinitionUtil;

public class ExecutionEntityImpl extends VariableScopeImpl implements ExecutionEntity, CountingExecutionEntity {

    private static final long serialVersionUID = 1L;

    // current position /////////////////////////////////////////////////////////
    protected FlowElement currentFlowElement;

    // Only set when executing an execution listener
    protected ActivitiListener currentActivitiListener;

    /**
     * the process instance. this is the root of the execution tree. the processInstance of a process instance is a self reference.
     */
    protected ExecutionEntityImpl processInstance;

    /**
     * the parent execution
     */
    protected ExecutionEntityImpl parent;

    /**
     * nested executions representing scopes or concurrent paths
     */
    protected List<ExecutionEntityImpl> executions;

    /**
     * super execution, not-null if this execution is part of a subprocess
     */
    protected ExecutionEntityImpl superExecution;

    /**
     * reference to a subprocessinstance, not-null if currently subprocess is started from this execution
     */
    protected ExecutionEntityImpl subProcessInstance;

    /**
     * The tenant identifier (if any)
     */
    protected String tenantId = ProcessEngineConfiguration.NO_TENANT_ID;

    protected String name;

    protected String description;

    protected String localizedName;

    protected String localizedDescription;

    protected Date lockTime;

    // state/type of execution //////////////////////////////////////////////////
    protected boolean isActive = true;

    protected boolean isScope = true;

    protected boolean isConcurrent;

    protected boolean isEnded;

    protected boolean isEventScope;

    protected boolean isMultiInstanceRoot;

    protected boolean isCountEnabled;

    // events ///////////////////////////////////////////////////////////////////
    // TODO: still needed in v6?
    protected String eventName;

    // associated entities /////////////////////////////////////////////////////
    // (we cache associated entities here to minimize db queries)
    protected List<EventSubscriptionEntity> eventSubscriptions;

    protected List<JobEntity> jobs;

    protected List<TimerJobEntity> timerJobs;

    protected List<TaskEntity> tasks;

    protected List<IdentityLinkEntity> identityLinks;

    // cascade deletion ////////////////////////////////////////////////////////
    protected String deleteReason;

    protected int suspensionState = SuspensionState.ACTIVE.getStateCode();

    protected String startUserId;

    protected Date startTime;

    // CountingExecutionEntity
    protected int eventSubscriptionCount;

    protected int taskCount;

    protected int jobCount;

    protected int timerJobCount;

    protected int suspendedJobCount;

    protected int deadLetterJobCount;

    protected int variableCount;

    protected int identityLinkCount;

    /**
     * persisted reference to the processDefinition.
     *
     * @see #processDefinition
     * @see #setProcessDefinition(ProcessDefinitionImpl)
     * @see #getProcessDefinition()
     */
    protected String processDefinitionId;

    /**
     * persisted reference to the process definition key.
     */
    protected String processDefinitionKey;

    /**
     * persisted reference to the process definition name.
     */
    protected String processDefinitionName;

    /**
     * persisted reference to the process definition version.
     */
    protected Integer processDefinitionVersion;

    /**
     * persisted reference to the deployment id.
     */
    protected String deploymentId;

    /**
     * persisted reference to the current position in the diagram within the {@link #processDefinition}.
     *
     * @see #activity
     * @see #setActivity(ActivityImpl)
     * @see #getActivity()
     */
    protected String activityId;

    /**
     * The name of the current activity position
     */
    protected String activityName;

    /**
     * persisted reference to the process instance.
     *
     * @see #getProcessInstance()
     */
    protected String processInstanceId;

    /**
     * persisted reference to the business key.
     */
    protected String businessKey;

    /**
     * persisted reference to the parent of this execution.
     *
     * @see #getParent()
     * @see #setParentId(String)
     */
    protected String parentId;

    /**
     * persisted reference to the super execution of this execution
     *
     * @See {@link #getSuperExecution()}
     * @see #setSuperExecution(ExecutionEntityImpl)
     */
    protected String superExecutionId;

    protected String rootProcessInstanceId;

    protected ExecutionEntityImpl rootProcessInstance;

    protected boolean forcedUpdate;

    protected List<VariableInstanceEntity> queryVariables;

    // TODO: should be in entity superclass probably
    protected boolean isDeleted;

    protected String parentProcessInstanceId;

    private Integer appVersion;

    public ExecutionEntityImpl() {
    }

    public static ExecutionEntityImpl createWithEmptyRelationshipCollections() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    //persistent state /////////////////////////////////////////////////////////
    public Object getPersistentState() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // The current flow element, will be filled during operation execution
    public FlowElement getCurrentFlowElement() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setCurrentFlowElement(FlowElement currentFlowElement) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ActivitiListener getCurrentActivitiListener() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setCurrentActivitiListener(ActivitiListener currentActivitiListener) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // executions ///////////////////////////////////////////////////////////////
    public List<ExecutionEntityImpl> getExecutions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void addChildExecution(ExecutionEntity executionEntity) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings({ "unchecked", "rawtypes" })
    protected void ensureExecutionsInitialized() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // business key ////////////////////////////////////////////////////////////
    public String getBusinessKey() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setBusinessKey(String businessKey) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getProcessInstanceBusinessKey() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // process definition ///////////////////////////////////////////////////////
    public void setProcessDefinitionId(String processDefinitionId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getProcessDefinitionId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getProcessDefinitionKey() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setProcessDefinitionKey(String processDefinitionKey) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getProcessDefinitionName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setProcessDefinitionName(String processDefinitionName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Integer getProcessDefinitionVersion() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setProcessDefinitionVersion(Integer processDefinitionVersion) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getDeploymentId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setDeploymentId(String deploymentId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // process instance /////////////////////////////////////////////////////////
    public ExecutionEntityImpl getProcessInstance() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void ensureProcessInstanceInitialized() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setProcessInstance(ExecutionEntity processInstance) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isProcessInstanceType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // parent ///////////////////////////////////////////////////////////////////
    public ExecutionEntityImpl getParent() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void ensureParentInitialized() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setParent(ExecutionEntity parent) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // parent process instance id      /////////////////////////////////////////
    public String getParentProcessInstanceId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setParentProcessInstanceId(String parentProcessInstanceId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // super- and subprocess executions /////////////////////////////////////////
    public String getSuperExecutionId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ExecutionEntityImpl getSuperExecution() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setSuperExecution(ExecutionEntity superExecution) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void ensureSuperExecutionInitialized() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ExecutionEntityImpl getSubProcessInstance() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setSubProcessInstance(ExecutionEntity subProcessInstance) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void ensureSubProcessInstanceInitialized() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ExecutionEntity getRootProcessInstance() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void ensureRootProcessInstanceInitialized() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setRootProcessInstance(ExecutionEntity rootProcessInstance) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getRootProcessInstanceId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setRootProcessInstanceId(String rootProcessInstanceId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isRootExecution() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // scopes ///////////////////////////////////////////////////////////////////
    public boolean isScope() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setScope(boolean isScope) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void forceUpdate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // VariableScopeImpl methods //////////////////////////////////////////////////////////////////
    // TODO: this should ideally move to another place
    @Override
    protected void initializeVariableInstanceBackPointer(VariableInstanceEntity variableInstance) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected Collection<VariableInstanceEntity> loadVariableInstances() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected VariableScopeImpl getParentVariableScope() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected ExecutionEntityImpl getSourceActivityExecution() {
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

    @Override
    protected VariableInstanceEntity getSpecificVariable(String variableName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected List<VariableInstanceEntity> getSpecificVariables(Collection<String> variableNames) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // event subscription support //////////////////////////////////////////////
    public List<EventSubscriptionEntity> getEventSubscriptions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void ensureEventSubscriptionsInitialized() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // referenced job entities //////////////////////////////////////////////////
    public List<JobEntity> getJobs() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void ensureJobsInitialized() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<TimerJobEntity> getTimerJobs() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void ensureTimerJobsInitialized() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // referenced task entities ///////////////////////////////////////////////////
    protected void ensureTasksInitialized() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<TaskEntity> getTasks() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // identity links ///////////////////////////////////////////////////////////
    public List<IdentityLinkEntity> getIdentityLinks() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void ensureIdentityLinksInitialized() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // getters and setters //////////////////////////////////////////////////////
    public String getProcessInstanceId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setProcessInstanceId(String processInstanceId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getParentId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setParentId(String parentId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getActivityId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isConcurrent() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setConcurrent(boolean isConcurrent) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isActive() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setActive(boolean isActive) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void inactivate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isEnded() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setEnded(boolean isEnded) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getEventName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setEventName(String eventName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getDeleteReason() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setDeleteReason(String deleteReason) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getSuspensionState() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setSuspensionState(int suspensionState) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isSuspended() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isEventScope() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setEventScope(boolean isEventScope) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isMultiInstanceRoot() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setMultiInstanceRoot(boolean isMultiInstanceRoot) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isCountEnabled() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setCountEnabled(boolean isCountEnabled) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getCurrentActivityId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setName(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getDescription() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setDescription(String description) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getLocalizedName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setLocalizedName(String localizedName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getLocalizedDescription() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setLocalizedDescription(String localizedDescription) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getTenantId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setTenantId(String tenantId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Date getLockTime() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setLockTime(Date lockTime) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<String, Object> getProcessVariables() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<VariableInstanceEntity> getQueryVariables() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setQueryVariables(List<VariableInstanceEntity> queryVariables) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isDeleted() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setDeleted(boolean isDeleted) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getActivityName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getStartUserId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setStartUserId(String startUserId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Date getStartTime() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setStartTime(Date startTime) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getEventSubscriptionCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setEventSubscriptionCount(int eventSubscriptionCount) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getTaskCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setTaskCount(int taskCount) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getJobCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setJobCount(int jobCount) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getTimerJobCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setTimerJobCount(int timerJobCount) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getSuspendedJobCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setSuspendedJobCount(int suspendedJobCount) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getDeadLetterJobCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setDeadLetterJobCount(int deadLetterJobCount) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getVariableCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setVariableCount(int variableCount) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getIdentityLinkCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setIdentityLinkCount(int identityLinkCount) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setAppVersion(Integer appVersion) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Integer getAppVersion() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    //toString /////////////////////////////////////////////////////////////////
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
