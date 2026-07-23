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

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import org.activiti.api.runtime.shared.identity.UserGroupManager;
import org.activiti.engine.ActivitiException;
import org.activiti.engine.ActivitiIllegalArgumentException;
import org.activiti.engine.DynamicBpmnConstants;
import org.activiti.engine.impl.context.Context;
import org.activiti.engine.impl.interceptor.CommandContext;
import org.activiti.engine.impl.interceptor.CommandExecutor;
import org.activiti.engine.impl.persistence.entity.SuspensionState;
import org.activiti.engine.impl.variable.VariableTypes;
import org.activiti.engine.task.DelegationState;
import org.activiti.engine.task.Task;
import org.activiti.engine.task.TaskQuery;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 */
public class TaskQueryImpl extends AbstractVariableQueryImpl<TaskQuery, Task> implements TaskQuery {

    private static final long serialVersionUID = 1L;

    private static final Logger log = LoggerFactory.getLogger(TaskQueryImpl.class);

    protected String taskId;

    protected String name;

    protected String nameLike;

    protected String nameLikeIgnoreCase;

    protected String taskParentTaskId;

    protected List<String> nameList;

    protected List<String> nameListIgnoreCase;

    protected String description;

    protected String descriptionLike;

    protected String descriptionLikeIgnoreCase;

    protected Integer priority;

    protected Integer minPriority;

    protected Integer maxPriority;

    protected String assignee;

    protected String assigneeLike;

    protected String assigneeLikeIgnoreCase;

    protected List<String> assigneeIds;

    protected String involvedUser;

    protected List<String> involvedGroups;

    protected String owner;

    protected String ownerLike;

    protected String ownerLikeIgnoreCase;

    protected boolean unassigned;

    protected boolean noDelegationState;

    protected DelegationState delegationState;

    protected String candidateUser;

    protected String candidateGroup;

    protected List<String> candidateGroups;

    protected String tenantId;

    protected String tenantIdLike;

    protected boolean withoutTenantId;

    protected String processInstanceId;

    protected List<String> processInstanceIds;

    protected String executionId;

    protected Date createTime;

    protected Date createTimeBefore;

    protected Date createTimeAfter;

    protected String category;

    protected String key;

    protected String keyLike;

    protected String processDefinitionKey;

    protected String processDefinitionKeyLike;

    protected String processDefinitionKeyLikeIgnoreCase;

    protected List<String> processDefinitionKeys;

    protected String processDefinitionId;

    protected String processDefinitionName;

    protected String processDefinitionNameLike;

    protected List<String> processCategoryInList;

    protected List<String> processCategoryNotInList;

    protected String deploymentId;

    protected List<String> deploymentIds;

    protected String processInstanceBusinessKey;

    protected String processInstanceBusinessKeyLike;

    protected String processInstanceBusinessKeyLikeIgnoreCase;

    protected Date dueDate;

    protected Date dueBefore;

    protected Date dueAfter;

    protected boolean withoutDueDate;

    protected SuspensionState suspensionState;

    protected boolean excludeSubtasks;

    protected boolean includeTaskLocalVariables;

    protected boolean includeProcessVariables;

    protected Integer taskVariablesLimit;

    protected String userIdForCandidateAndAssignee;

    protected boolean bothCandidateAndAssigned;

    protected String locale;

    protected boolean withLocalizationFallback;

    protected boolean orActive;

    protected List<TaskQueryImpl> orQueryObjects = new ArrayList<TaskQueryImpl>();

    protected TaskQueryImpl currentOrQueryObject = null;

    public TaskQueryImpl() {
    }

    public TaskQueryImpl(CommandContext commandContext) {
        super(commandContext);
    }

    public TaskQueryImpl(CommandExecutor commandExecutor) {
        super(commandExecutor);
    }

    public TaskQueryImpl(CommandExecutor commandExecutor, String databaseType) {
        super(commandExecutor);
        this.databaseType = databaseType;
    }

    public TaskQueryImpl taskId(String taskId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TaskQueryImpl taskName(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public TaskQuery taskNameIn(List<String> nameList) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public TaskQuery taskNameInIgnoreCase(List<String> nameList) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TaskQueryImpl taskNameLike(String nameLike) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TaskQuery taskNameLikeIgnoreCase(String nameLikeIgnoreCase) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TaskQueryImpl taskDescription(String description) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TaskQuery taskDescriptionLike(String descriptionLike) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TaskQuery taskDescriptionLikeIgnoreCase(String descriptionLikeIgnoreCase) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TaskQuery taskPriority(Integer priority) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TaskQuery taskMinPriority(Integer minPriority) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TaskQuery taskMaxPriority(Integer maxPriority) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TaskQueryImpl taskAssignee(String assignee) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TaskQueryImpl taskAssigneeLike(String assigneeLike) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TaskQuery taskAssigneeLikeIgnoreCase(String assigneeLikeIgnoreCase) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public TaskQuery taskAssigneeIds(List<String> assigneeIds) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TaskQueryImpl taskOwner(String owner) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TaskQueryImpl taskOwnerLike(String ownerLike) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TaskQuery taskOwnerLikeIgnoreCase(String ownerLikeIgnoreCase) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TaskQuery taskUnassigned() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TaskQuery taskDelegationState(DelegationState delegationState) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TaskQueryImpl taskCandidateUser(String candidateUser) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TaskQueryImpl taskCandidateUser(String candidateUser, List<String> usersGroups) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TaskQueryImpl taskInvolvedUser(String involvedUser) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TaskQueryImpl taskInvolvedGroupsIn(List<String> involvedGroups) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TaskQueryImpl taskCandidateGroup(String candidateGroup) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public TaskQuery taskCandidateOrAssigned(String userIdForCandidateAndAssignee) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public TaskQuery taskCandidateOrAssigned(String userIdForCandidateAndAssignee, List<String> usersGroups) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TaskQuery taskCandidateGroupIn(List<String> candidateGroups) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TaskQuery taskTenantId(String tenantId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TaskQuery taskTenantIdLike(String tenantIdLike) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TaskQuery taskWithoutTenantId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TaskQuery taskParentTaskId(String parentTaskId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TaskQueryImpl processInstanceId(String processInstanceId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public TaskQuery processInstanceIdIn(List<String> processInstanceIds) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TaskQueryImpl processInstanceBusinessKey(String processInstanceBusinessKey) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TaskQueryImpl processInstanceBusinessKeyLike(String processInstanceBusinessKeyLike) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TaskQuery processInstanceBusinessKeyLikeIgnoreCase(String processInstanceBusinessKeyLikeIgnoreCase) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TaskQueryImpl executionId(String executionId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TaskQueryImpl taskCreatedOn(Date createTime) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TaskQuery taskCreatedBefore(Date before) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TaskQuery taskCreatedAfter(Date after) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TaskQuery taskCategory(String category) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TaskQuery taskDefinitionKey(String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TaskQuery taskDefinitionKeyLike(String keyLike) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TaskQuery taskVariableValueEquals(String variableName, Object variableValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TaskQuery taskVariableValueEquals(Object variableValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TaskQuery taskVariableValueEqualsIgnoreCase(String name, String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TaskQuery taskVariableValueNotEqualsIgnoreCase(String name, String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TaskQuery taskVariableValueNotEquals(String variableName, Object variableValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TaskQuery taskVariableValueGreaterThan(String name, Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TaskQuery taskVariableValueGreaterThanOrEqual(String name, Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TaskQuery taskVariableValueLessThan(String name, Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TaskQuery taskVariableValueLessThanOrEqual(String name, Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TaskQuery taskVariableValueLike(String name, String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TaskQuery taskVariableValueLikeIgnoreCase(String name, String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TaskQuery processVariableValueEquals(String variableName, Object variableValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TaskQuery processVariableValueNotEquals(String variableName, Object variableValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TaskQuery processVariableValueEquals(Object variableValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TaskQuery processVariableValueEqualsIgnoreCase(String name, String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TaskQuery processVariableValueNotEqualsIgnoreCase(String name, String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TaskQuery processVariableValueGreaterThan(String name, Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TaskQuery processVariableValueGreaterThanOrEqual(String name, Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TaskQuery processVariableValueLessThan(String name, Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TaskQuery processVariableValueLessThanOrEqual(String name, Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TaskQuery processVariableValueLike(String name, String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TaskQuery processVariableValueLikeIgnoreCase(String name, String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TaskQuery processDefinitionKey(String processDefinitionKey) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TaskQuery processDefinitionKeyLike(String processDefinitionKeyLike) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TaskQuery processDefinitionKeyLikeIgnoreCase(String processDefinitionKeyLikeIgnoreCase) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TaskQuery processDefinitionKeyIn(List<String> processDefinitionKeys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TaskQuery processDefinitionId(String processDefinitionId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TaskQuery processDefinitionName(String processDefinitionName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TaskQuery processDefinitionNameLike(String processDefinitionNameLike) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public TaskQuery processCategoryIn(List<String> processCategoryInList) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public TaskQuery processCategoryNotIn(List<String> processCategoryNotInList) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TaskQuery deploymentId(String deploymentId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TaskQuery deploymentIdIn(List<String> deploymentIds) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TaskQuery dueDate(Date dueDate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public TaskQuery taskDueDate(Date dueDate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TaskQuery dueBefore(Date dueBefore) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public TaskQuery taskDueBefore(Date dueDate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TaskQuery dueAfter(Date dueAfter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TaskQuery taskDueAfter(Date dueDate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TaskQuery withoutDueDate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public TaskQuery withoutTaskDueDate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TaskQuery excludeSubtasks() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TaskQuery suspended() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TaskQuery active() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TaskQuery locale(String locale) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TaskQuery withLocalizationFallback() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TaskQuery includeTaskLocalVariables() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TaskQuery includeProcessVariables() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TaskQuery limitTaskVariables(Integer taskVariablesLimit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Integer getTaskVariablesLimit() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<String> getCandidateGroups() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected List<String> getGroupsForCandidateUser(String candidateUser) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void ensureVariablesInitialized() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // or query ////////////////////////////////////////////////////////////////
    @Override
    public TaskQuery or() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public TaskQuery endOr() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // ordering ////////////////////////////////////////////////////////////////
    public TaskQuery orderByTaskId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TaskQuery orderByTaskName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TaskQuery orderByTaskDescription() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TaskQuery orderByTaskPriority() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TaskQuery orderByProcessInstanceId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TaskQuery orderByExecutionId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public TaskQuery orderByProcessDefinitionId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TaskQuery orderByTaskAssignee() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public TaskQuery orderByTaskOwner() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TaskQuery orderByTaskCreateTime() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TaskQuery orderByDueDate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public TaskQuery orderByTaskDueDate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public TaskQuery orderByTaskDefinitionKey() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TaskQuery orderByDueDateNullsFirst() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public TaskQuery orderByDueDateNullsLast() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public TaskQuery orderByTenantId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getMssqlOrDB2OrderBy() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // results ////////////////////////////////////////////////////////////////
    public List<Task> executeList(CommandContext commandContext, Page page) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long executeCount(CommandContext commandContext) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void localize(Task task) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // getters ////////////////////////////////////////////////////////////////
    public String getName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getNameLike() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<String> getNameList() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<String> getNameListIgnoreCase() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getAssignee() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean getUnassigned() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public DelegationState getDelegationState() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean getNoDelegationState() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getDelegationStateString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getCandidateUser() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getCandidateGroup() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getProcessInstanceId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<String> getProcessInstanceIds() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getExecutionId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getTaskId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getDescription() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getDescriptionLike() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Integer getPriority() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Date getCreateTime() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Date getCreateTimeBefore() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Date getCreateTimeAfter() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getKey() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getKeyLike() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getProcessDefinitionKey() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getProcessDefinitionId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getProcessDefinitionName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getProcessInstanceBusinessKey() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean getExcludeSubtasks() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getTenantId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getTenantIdLike() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isWithoutTenantId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getUserIdForCandidateAndAssignee() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<TaskQueryImpl> getOrQueryObjects() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setOrQueryObjects(List<TaskQueryImpl> orQueryObjects) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Integer getMinPriority() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Integer getMaxPriority() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getAssigneeLike() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<String> getAssigneeIds() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getInvolvedUser() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<String> getInvolvedGroups() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getOwner() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getOwnerLike() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getTaskParentTaskId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getCategory() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getProcessDefinitionKeyLike() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<String> getProcessDefinitionKeys() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getProcessDefinitionNameLike() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<String> getProcessCategoryInList() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<String> getProcessCategoryNotInList() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getDeploymentId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<String> getDeploymentIds() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getProcessInstanceBusinessKeyLike() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Date getDueDate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Date getDueBefore() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Date getDueAfter() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isWithoutDueDate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SuspensionState getSuspensionState() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isIncludeTaskLocalVariables() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isIncludeProcessVariables() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isBothCandidateAndAssigned() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getNameLikeIgnoreCase() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getDescriptionLikeIgnoreCase() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getAssigneeLikeIgnoreCase() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getOwnerLikeIgnoreCase() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getProcessInstanceBusinessKeyLikeIgnoreCase() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getProcessDefinitionKeyLikeIgnoreCase() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getLocale() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isOrActive() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
