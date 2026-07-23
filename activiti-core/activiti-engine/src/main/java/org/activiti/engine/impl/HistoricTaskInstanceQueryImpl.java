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
import org.activiti.engine.history.HistoricTaskInstance;
import org.activiti.engine.history.HistoricTaskInstanceQuery;
import org.activiti.engine.impl.context.Context;
import org.activiti.engine.impl.interceptor.CommandContext;
import org.activiti.engine.impl.interceptor.CommandExecutor;
import org.activiti.engine.impl.persistence.entity.HistoricTaskInstanceEntity;
import org.activiti.engine.impl.variable.VariableTypes;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class HistoricTaskInstanceQueryImpl extends AbstractVariableQueryImpl<HistoricTaskInstanceQuery, HistoricTaskInstance> implements HistoricTaskInstanceQuery {

    private static final long serialVersionUID = 1L;

    private static final Logger log = LoggerFactory.getLogger(HistoricTaskInstanceQueryImpl.class);

    protected String processDefinitionId;

    protected String processDefinitionKey;

    protected String processDefinitionKeyLike;

    protected String processDefinitionKeyLikeIgnoreCase;

    protected List<String> processDefinitionKeys;

    protected String processDefinitionName;

    protected String processDefinitionNameLike;

    protected List<String> processCategoryInList;

    protected List<String> processCategoryNotInList;

    protected String deploymentId;

    protected List<String> deploymentIds;

    protected String processInstanceId;

    protected List<String> processInstanceIds;

    protected String processInstanceBusinessKey;

    protected String processInstanceBusinessKeyLike;

    protected String processInstanceBusinessKeyLikeIgnoreCase;

    protected String executionId;

    protected String taskId;

    protected String taskName;

    protected String taskNameLike;

    protected String taskNameLikeIgnoreCase;

    protected List<String> taskNameList;

    protected List<String> taskNameListIgnoreCase;

    protected String taskParentTaskId;

    protected String taskDescription;

    protected String taskDescriptionLike;

    protected String taskDescriptionLikeIgnoreCase;

    protected String taskDeleteReason;

    protected String taskDeleteReasonLike;

    protected String taskOwner;

    protected String taskOwnerLike;

    protected String taskOwnerLikeIgnoreCase;

    protected String taskAssignee;

    protected String taskAssigneeLike;

    protected String taskAssigneeLikeIgnoreCase;

    protected List<String> taskAssigneeIds;

    protected String taskDefinitionKey;

    protected String taskDefinitionKeyLike;

    protected String candidateUser;

    protected String candidateGroup;

    private List<String> candidateGroups;

    protected String involvedUser;

    protected List<String> involvedGroups;

    protected Integer taskPriority;

    protected Integer taskMinPriority;

    protected Integer taskMaxPriority;

    protected boolean finished;

    protected boolean unfinished;

    protected boolean processFinished;

    protected boolean processUnfinished;

    protected Date dueDate;

    protected Date dueAfter;

    protected Date dueBefore;

    protected boolean withoutDueDate;

    protected Date creationDate;

    protected Date creationAfterDate;

    protected Date creationBeforeDate;

    protected Date completedDate;

    protected Date completedAfterDate;

    protected Date completedBeforeDate;

    protected String category;

    protected String tenantId;

    protected String tenantIdLike;

    protected boolean withoutTenantId;

    protected String locale;

    protected boolean withLocalizationFallback;

    protected boolean includeTaskLocalVariables = false;

    protected boolean includeProcessVariables = false;

    protected Integer taskVariablesLimit;

    protected List<HistoricTaskInstanceQueryImpl> orQueryObjects = new ArrayList<HistoricTaskInstanceQueryImpl>();

    protected HistoricTaskInstanceQueryImpl currentOrQueryObject = null;

    protected boolean inOrStatement = false;

    public HistoricTaskInstanceQueryImpl() {
    }

    public HistoricTaskInstanceQueryImpl(CommandExecutor commandExecutor) {
        super(commandExecutor);
    }

    public HistoricTaskInstanceQueryImpl(CommandExecutor commandExecutor, String databaseType) {
        super(commandExecutor);
        this.databaseType = databaseType;
    }

    @Override
    public long executeCount(CommandContext commandContext) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<HistoricTaskInstance> executeList(CommandContext commandContext, Page page) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricTaskInstanceQueryImpl processInstanceId(String processInstanceId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public HistoricTaskInstanceQueryImpl processInstanceIdIn(List<String> processInstanceIds) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricTaskInstanceQueryImpl processInstanceBusinessKey(String processInstanceBusinessKey) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricTaskInstanceQueryImpl processInstanceBusinessKeyLike(String processInstanceBusinessKeyLike) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricTaskInstanceQuery processInstanceBusinessKeyLikeIgnoreCase(String processInstanceBusinessKeyLikeIgnoreCase) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricTaskInstanceQueryImpl executionId(String executionId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricTaskInstanceQueryImpl processDefinitionId(String processDefinitionId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricTaskInstanceQuery processDefinitionKey(String processDefinitionKey) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricTaskInstanceQuery processDefinitionKeyLike(String processDefinitionKeyLike) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricTaskInstanceQuery processDefinitionKeyLikeIgnoreCase(String processDefinitionKeyLikeIgnoreCase) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricTaskInstanceQuery processDefinitionKeyIn(List<String> processDefinitionKeys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricTaskInstanceQuery processDefinitionName(String processDefinitionName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricTaskInstanceQuery processDefinitionNameLike(String processDefinitionNameLike) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public HistoricTaskInstanceQuery processCategoryIn(List<String> processCategoryInList) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public HistoricTaskInstanceQuery processCategoryNotIn(List<String> processCategoryNotInList) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricTaskInstanceQuery deploymentId(String deploymentId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricTaskInstanceQuery deploymentIdIn(List<String> deploymentIds) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricTaskInstanceQuery taskId(String taskId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricTaskInstanceQuery taskName(String taskName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricTaskInstanceQuery taskNameIn(List<String> taskNameList) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public HistoricTaskInstanceQuery taskNameInIgnoreCase(List<String> taskNameList) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricTaskInstanceQuery taskNameLike(String taskNameLike) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricTaskInstanceQuery taskNameLikeIgnoreCase(String taskNameLikeIgnoreCase) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricTaskInstanceQuery taskParentTaskId(String parentTaskId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricTaskInstanceQuery taskDescription(String taskDescription) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricTaskInstanceQuery taskDescriptionLike(String taskDescriptionLike) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricTaskInstanceQuery taskDescriptionLikeIgnoreCase(String taskDescriptionLikeIgnoreCase) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricTaskInstanceQuery taskDeleteReason(String taskDeleteReason) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricTaskInstanceQuery taskDeleteReasonLike(String taskDeleteReasonLike) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricTaskInstanceQuery taskAssignee(String taskAssignee) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricTaskInstanceQuery taskAssigneeLike(String taskAssigneeLike) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricTaskInstanceQuery taskAssigneeLikeIgnoreCase(String taskAssigneeLikeIgnoreCase) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public HistoricTaskInstanceQuery taskAssigneeIds(List<String> assigneeIds) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricTaskInstanceQuery taskOwner(String taskOwner) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricTaskInstanceQuery taskOwnerLike(String taskOwnerLike) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricTaskInstanceQuery taskOwnerLikeIgnoreCase(String taskOwnerLikeIgnoreCase) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricTaskInstanceQuery finished() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricTaskInstanceQuery unfinished() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricTaskInstanceQuery taskVariableValueEquals(String variableName, Object variableValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricTaskInstanceQuery taskVariableValueEquals(Object variableValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricTaskInstanceQuery taskVariableValueEqualsIgnoreCase(String name, String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricTaskInstanceQuery taskVariableValueNotEqualsIgnoreCase(String name, String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricTaskInstanceQuery taskVariableValueNotEquals(String variableName, Object variableValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricTaskInstanceQuery taskVariableValueGreaterThan(String name, Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricTaskInstanceQuery taskVariableValueGreaterThanOrEqual(String name, Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricTaskInstanceQuery taskVariableValueLessThan(String name, Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricTaskInstanceQuery taskVariableValueLessThanOrEqual(String name, Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricTaskInstanceQuery taskVariableValueLike(String name, String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricTaskInstanceQuery taskVariableValueLikeIgnoreCase(String name, String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricTaskInstanceQuery processVariableValueEquals(String variableName, Object variableValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricTaskInstanceQuery processVariableValueNotEquals(String variableName, Object variableValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricTaskInstanceQuery processVariableValueEquals(Object variableValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricTaskInstanceQuery processVariableValueEqualsIgnoreCase(String name, String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricTaskInstanceQuery processVariableValueNotEqualsIgnoreCase(String name, String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricTaskInstanceQuery processVariableValueGreaterThan(String name, Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricTaskInstanceQuery processVariableValueGreaterThanOrEqual(String name, Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricTaskInstanceQuery processVariableValueLessThan(String name, Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricTaskInstanceQuery processVariableValueLessThanOrEqual(String name, Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricTaskInstanceQuery processVariableValueLike(String name, String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricTaskInstanceQuery processVariableValueLikeIgnoreCase(String name, String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricTaskInstanceQuery taskDefinitionKey(String taskDefinitionKey) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricTaskInstanceQuery taskDefinitionKeyLike(String taskDefinitionKeyLike) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricTaskInstanceQuery taskPriority(Integer taskPriority) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricTaskInstanceQuery taskMinPriority(Integer taskMinPriority) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricTaskInstanceQuery taskMaxPriority(Integer taskMaxPriority) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricTaskInstanceQuery processFinished() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricTaskInstanceQuery processUnfinished() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void ensureVariablesInitialized() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricTaskInstanceQuery taskDueDate(Date dueDate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricTaskInstanceQuery taskDueAfter(Date dueAfter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricTaskInstanceQuery taskDueBefore(Date dueBefore) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricTaskInstanceQuery taskCreatedOn(Date creationDate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricTaskInstanceQuery taskCreatedBefore(Date creationBeforeDate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricTaskInstanceQuery taskCreatedAfter(Date creationAfterDate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricTaskInstanceQuery taskCompletedOn(Date completedDate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricTaskInstanceQuery taskCompletedBefore(Date completedBeforeDate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricTaskInstanceQuery taskCompletedAfter(Date completedAfterDate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricTaskInstanceQuery withoutTaskDueDate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricTaskInstanceQuery taskCategory(String category) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricTaskInstanceQuery taskCandidateUser(String candidateUser) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricTaskInstanceQuery taskCandidateUser(String candidateUser, List<String> usersGroups) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricTaskInstanceQuery taskCandidateGroup(String candidateGroup) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricTaskInstanceQuery taskCandidateGroupIn(List<String> candidateGroups) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public HistoricTaskInstanceQuery taskInvolvedUser(String involvedUser) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public HistoricTaskInstanceQuery taskInvolvedGroupsIn(List<String> involvedGroups) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricTaskInstanceQuery taskTenantId(String tenantId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricTaskInstanceQuery taskTenantIdLike(String tenantIdLike) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricTaskInstanceQuery taskWithoutTenantId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricTaskInstanceQuery locale(String locale) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricTaskInstanceQuery withLocalizationFallback() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricTaskInstanceQuery includeTaskLocalVariables() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricTaskInstanceQuery includeProcessVariables() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricTaskInstanceQuery limitTaskVariables(Integer taskVariablesLimit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Integer getTaskVariablesLimit() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricTaskInstanceQuery or() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricTaskInstanceQuery endOr() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void localize(HistoricTaskInstance task) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // ordering
    // /////////////////////////////////////////////////////////////////
    public HistoricTaskInstanceQueryImpl orderByTaskId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricTaskInstanceQueryImpl orderByHistoricActivityInstanceId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricTaskInstanceQueryImpl orderByProcessDefinitionId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricTaskInstanceQueryImpl orderByProcessInstanceId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricTaskInstanceQueryImpl orderByExecutionId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricTaskInstanceQueryImpl orderByHistoricTaskInstanceDuration() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricTaskInstanceQueryImpl orderByHistoricTaskInstanceEndTime() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricTaskInstanceQueryImpl orderByHistoricActivityInstanceStartTime() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricTaskInstanceQuery orderByHistoricTaskInstanceStartTime() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricTaskInstanceQuery orderByTaskCreateTime() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricTaskInstanceQueryImpl orderByTaskName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricTaskInstanceQueryImpl orderByTaskDescription() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricTaskInstanceQuery orderByTaskAssignee() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricTaskInstanceQuery orderByTaskOwner() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricTaskInstanceQuery orderByTaskDueDate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricTaskInstanceQuery orderByDueDateNullsFirst() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricTaskInstanceQuery orderByDueDateNullsLast() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricTaskInstanceQueryImpl orderByDeleteReason() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricTaskInstanceQuery orderByTaskDefinitionKey() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricTaskInstanceQuery orderByTaskPriority() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricTaskInstanceQuery orderByTenantId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected void checkQueryOk() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getMssqlOrDB2OrderBy() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<String> getCandidateGroups() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected List<String> getGroupsForCandidateUser(String candidateUser) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // getters and setters
    // //////////////////////////////////////////////////////
    public String getProcessInstanceId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<String> getProcessInstanceIds() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getProcessInstanceBusinessKey() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getExecutionId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getProcessDefinitionId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getProcessDefinitionKey() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getProcessDefinitionKeyLike() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<String> getProcessDefinitionKeys() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getProcessDefinitionName() {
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

    public String getTaskDefinitionKeyLike() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Integer getTaskPriority() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Integer getTaskMinPriority() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Integer getTaskMaxPriority() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isProcessFinished() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isProcessUnfinished() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Date getDueDate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Date getDueAfter() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Date getDueBefore() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isWithoutDueDate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Date getCreationAfterDate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Date getCreationBeforeDate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Date getCompletedDate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Date getCompletedAfterDate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Date getCompletedBeforeDate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getCategory() {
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

    public boolean isIncludeTaskLocalVariables() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isIncludeProcessVariables() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isInOrStatement() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isFinished() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isUnfinished() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getTaskName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getTaskNameLike() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<String> getTaskNameList() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<String> getTaskNameListIgnoreCase() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getTaskDescription() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getTaskDescriptionLike() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getTaskDeleteReason() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getTaskDeleteReasonLike() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<String> getTaskAssigneeIds() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getTaskAssignee() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getTaskAssigneeLike() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getTaskId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getTaskDefinitionKey() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getTaskOwnerLike() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getTaskOwner() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getTaskParentTaskId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Date getCreationDate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getCandidateUser() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getCandidateGroup() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getInvolvedUser() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<String> getInvolvedGroups() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getProcessDefinitionKeyLikeIgnoreCase() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getProcessInstanceBusinessKeyLikeIgnoreCase() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getTaskNameLikeIgnoreCase() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getTaskDescriptionLikeIgnoreCase() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getTaskOwnerLikeIgnoreCase() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getTaskAssigneeLikeIgnoreCase() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getLocale() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<HistoricTaskInstanceQueryImpl> getOrQueryObjects() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
