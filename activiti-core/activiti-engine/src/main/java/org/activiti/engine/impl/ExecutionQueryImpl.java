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
import java.util.Set;
import org.activiti.engine.ActivitiIllegalArgumentException;
import org.activiti.engine.DynamicBpmnConstants;
import org.activiti.engine.impl.context.Context;
import org.activiti.engine.impl.interceptor.CommandContext;
import org.activiti.engine.impl.interceptor.CommandExecutor;
import org.activiti.engine.impl.persistence.entity.ExecutionEntity;
import org.activiti.engine.impl.persistence.entity.SuspensionState;
import org.activiti.engine.repository.ProcessDefinition;
import org.activiti.engine.runtime.Execution;
import org.activiti.engine.runtime.ExecutionQuery;

/**
 */
public class ExecutionQueryImpl extends AbstractVariableQueryImpl<ExecutionQuery, Execution> implements ExecutionQuery {

    private static final long serialVersionUID = 1L;

    protected String processDefinitionId;

    protected String processDefinitionKey;

    protected String processDefinitionCategory;

    protected String processDefinitionName;

    protected Integer processDefinitionVersion;

    protected String activityId;

    protected String executionId;

    protected String parentId;

    protected boolean onlyChildExecutions;

    protected boolean onlySubProcessExecutions;

    protected boolean onlyProcessInstanceExecutions;

    protected String processInstanceId;

    protected String rootProcessInstanceId;

    protected List<EventSubscriptionQueryValue> eventSubscriptions;

    protected String tenantId;

    protected String tenantIdLike;

    protected boolean withoutTenantId;

    protected String locale;

    protected boolean withLocalizationFallback;

    protected Date startedBefore;

    protected Date startedAfter;

    protected String startedBy;

    // Not used by end-users, but needed for dynamic ibatis query
    protected String superProcessInstanceId;

    protected String subProcessInstanceId;

    protected boolean excludeSubprocesses;

    protected SuspensionState suspensionState;

    protected String businessKey;

    protected boolean includeChildExecutionsWithBusinessKeyQuery;

    protected boolean isActive;

    protected String involvedUser;

    protected Set<String> processDefinitionKeys;

    protected Set<String> processDefinitionIds;

    protected List<String> involvedGroups;

    // Not exposed in API, but here for the ProcessInstanceQuery support, since
    // the name lives on the
    // Execution entity/table
    protected String name;

    protected String nameLike;

    protected String nameLikeIgnoreCase;

    protected String deploymentId;

    protected List<String> deploymentIds;

    protected List<ExecutionQueryImpl> orQueryObjects = new ArrayList<ExecutionQueryImpl>();

    public ExecutionQueryImpl() {
    }

    public ExecutionQueryImpl(CommandContext commandContext) {
        super(commandContext);
    }

    public ExecutionQueryImpl(CommandExecutor commandExecutor) {
        super(commandExecutor);
    }

    public boolean isProcessInstancesOnly() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ExecutionQueryImpl processDefinitionId(String processDefinitionId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ExecutionQueryImpl processDefinitionKey(String processDefinitionKey) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ExecutionQuery processDefinitionCategory(String processDefinitionCategory) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ExecutionQuery processDefinitionName(String processDefinitionName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ExecutionQuery processDefinitionVersion(Integer processDefinitionVersion) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ExecutionQueryImpl processInstanceId(String processInstanceId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ExecutionQueryImpl rootProcessInstanceId(String rootProcessInstanceId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ExecutionQuery processInstanceBusinessKey(String businessKey) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ExecutionQuery processInstanceBusinessKey(String processInstanceBusinessKey, boolean includeChildExecutions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ExecutionQuery processDefinitionKeys(Set<String> processDefinitionKeys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ExecutionQueryImpl executionId(String executionId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ExecutionQueryImpl activityId(String activityId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ExecutionQueryImpl parentId(String parentId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ExecutionQuery onlyChildExecutions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ExecutionQuery onlySubProcessExecutions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ExecutionQuery onlyProcessInstanceExecutions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ExecutionQueryImpl executionTenantId(String tenantId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ExecutionQueryImpl executionTenantIdLike(String tenantIdLike) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ExecutionQueryImpl executionWithoutTenantId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ExecutionQuery signalEventSubscription(String signalName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ExecutionQuery signalEventSubscriptionName(String signalName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ExecutionQuery messageEventSubscriptionName(String messageName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ExecutionQuery eventSubscription(String eventType, String eventName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ExecutionQuery processVariableValueEquals(String variableName, Object variableValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ExecutionQuery processVariableValueEquals(Object variableValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ExecutionQuery processVariableValueNotEquals(String variableName, Object variableValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ExecutionQuery processVariableValueEqualsIgnoreCase(String name, String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ExecutionQuery processVariableValueNotEqualsIgnoreCase(String name, String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ExecutionQuery processVariableValueLike(String name, String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ExecutionQuery processVariableValueLikeIgnoreCase(String name, String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ExecutionQuery locale(String locale) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ExecutionQuery withLocalizationFallback() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ExecutionQuery startedBefore(Date beforeTime) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ExecutionQuery startedAfter(Date afterTime) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ExecutionQuery startedBy(String userId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // ordering ////////////////////////////////////////////////////
    public ExecutionQueryImpl orderByProcessInstanceId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ExecutionQueryImpl orderByProcessDefinitionId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ExecutionQueryImpl orderByProcessDefinitionKey() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ExecutionQueryImpl orderByTenantId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // results ////////////////////////////////////////////////////
    public long executeCount(CommandContext commandContext) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings({ "unchecked" })
    public List<Execution> executeList(CommandContext commandContext, Page page) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void localize(Execution execution, String activityId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // getters ////////////////////////////////////////////////////
    public boolean getOnlyProcessInstances() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getProcessDefinitionKey() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getProcessDefinitionId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getProcessDefinitionCategory() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getProcessDefinitionName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Integer getProcessDefinitionVersion() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getActivityId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getProcessInstanceId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getRootProcessInstanceId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getProcessInstanceIds() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getBusinessKey() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getExecutionId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getSuperProcessInstanceId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getSubProcessInstanceId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isExcludeSubprocesses() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SuspensionState getSuspensionState() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setSuspensionState(SuspensionState suspensionState) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<EventSubscriptionQueryValue> getEventSubscriptions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isIncludeChildExecutionsWithBusinessKeyQuery() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setEventSubscriptions(List<EventSubscriptionQueryValue> eventSubscriptions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isActive() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getInvolvedUser() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setInvolvedUser(String involvedUser) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Set<String> getProcessDefinitionIds() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Set<String> getProcessDefinitionKeys() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getParentId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isOnlyChildExecutions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isOnlySubProcessExecutions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isOnlyProcessInstanceExecutions() {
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

    public String getName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getNameLike() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setName(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setNameLike(String nameLike) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getNameLikeIgnoreCase() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setNameLikeIgnoreCase(String nameLikeIgnoreCase) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Date getStartedBefore() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setStartedBefore(Date startedBefore) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Date getStartedAfter() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setStartedAfter(Date startedAfter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getStartedBy() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setStartedBy(String startedBy) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<String> getInvolvedGroups() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setInvolvedGroups(List<String> involvedGroups) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
