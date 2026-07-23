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
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Set;
import org.activiti.engine.ActivitiException;
import org.activiti.engine.ActivitiIllegalArgumentException;
import org.activiti.engine.DynamicBpmnConstants;
import org.activiti.engine.impl.context.Context;
import org.activiti.engine.impl.interceptor.CommandContext;
import org.activiti.engine.impl.interceptor.CommandExecutor;
import org.activiti.engine.impl.persistence.entity.ExecutionEntity;
import org.activiti.engine.impl.persistence.entity.SuspensionState;
import org.activiti.engine.runtime.ProcessInstance;
import org.activiti.engine.runtime.ProcessInstanceQuery;

/**
 */
public class ProcessInstanceQueryImpl extends AbstractVariableQueryImpl<ProcessInstanceQuery, ProcessInstance> implements ProcessInstanceQuery, Serializable {

    private static final long serialVersionUID = 1L;

    protected String executionId;

    protected String businessKey;

    protected boolean includeChildExecutionsWithBusinessKeyQuery;

    protected String processDefinitionId;

    protected Set<String> processDefinitionIds;

    protected String processDefinitionCategory;

    protected String processDefinitionName;

    protected Integer processDefinitionVersion;

    protected Set<String> processInstanceIds;

    protected String processDefinitionKey;

    protected Set<String> processDefinitionKeys;

    protected String deploymentId;

    protected List<String> deploymentIds;

    protected String superProcessInstanceId;

    protected String subProcessInstanceId;

    protected boolean excludeSubprocesses;

    protected String involvedUser;

    protected SuspensionState suspensionState;

    protected boolean includeProcessVariables;

    protected Integer processInstanceVariablesLimit;

    protected boolean withJobException;

    protected String name;

    protected String nameLike;

    protected String nameLikeIgnoreCase;

    protected String locale;

    protected boolean withLocalizationFallback;

    protected String tenantId;

    protected String tenantIdLike;

    protected boolean withoutTenantId;

    protected List<ProcessInstanceQueryImpl> orQueryObjects = new ArrayList<ProcessInstanceQueryImpl>();

    protected ProcessInstanceQueryImpl currentOrQueryObject = null;

    protected boolean inOrStatement = false;

    protected Date startedBefore;

    protected Date startedAfter;

    protected String startedBy;

    // Unused, see dynamic query
    protected String activityId;

    protected List<EventSubscriptionQueryValue> eventSubscriptions;

    protected boolean onlyChildExecutions;

    protected boolean onlyProcessInstanceExecutions;

    protected boolean onlySubProcessExecutions;

    protected String rootProcessInstanceId;

    protected List<String> involvedGroups;

    public ProcessInstanceQueryImpl() {
    }

    public ProcessInstanceQueryImpl(CommandContext commandContext) {
        super(commandContext);
    }

    public ProcessInstanceQueryImpl(CommandExecutor commandExecutor) {
        super(commandExecutor);
    }

    public ProcessInstanceQueryImpl processInstanceId(String processInstanceId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessInstanceQuery processInstanceIds(Set<String> processInstanceIds) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessInstanceQuery processInstanceBusinessKey(String businessKey) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessInstanceQuery processInstanceBusinessKey(String businessKey, String processDefinitionKey) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessInstanceQuery processInstanceTenantId(String tenantId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessInstanceQuery processInstanceTenantIdLike(String tenantIdLike) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessInstanceQuery processInstanceWithoutTenantId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ProcessInstanceQuery processDefinitionCategory(String processDefinitionCategory) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ProcessInstanceQuery processDefinitionName(String processDefinitionName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ProcessInstanceQuery processDefinitionVersion(Integer processDefinitionVersion) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessInstanceQueryImpl processDefinitionId(String processDefinitionId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ProcessInstanceQuery processDefinitionIds(Set<String> processDefinitionIds) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessInstanceQueryImpl processDefinitionKey(String processDefinitionKey) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ProcessInstanceQuery processDefinitionKeys(Set<String> processDefinitionKeys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessInstanceQueryImpl deploymentId(String deploymentId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessInstanceQueryImpl deploymentIdIn(List<String> deploymentIds) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessInstanceQuery superProcessInstanceId(String superProcessInstanceId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessInstanceQuery subProcessInstanceId(String subProcessInstanceId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessInstanceQuery excludeSubprocesses(boolean excludeSubprocesses) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessInstanceQuery involvedUser(String involvedUser) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessInstanceQuery active() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessInstanceQuery suspended() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessInstanceQuery includeProcessVariables() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessInstanceQuery limitProcessInstanceVariables(Integer processInstanceVariablesLimit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Integer getProcessInstanceVariablesLimit() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessInstanceQuery withJobException() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ProcessInstanceQuery processInstanceName(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ProcessInstanceQuery processInstanceNameLike(String nameLike) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessInstanceQuery processInstanceNameLikeIgnoreCase(String nameLikeIgnoreCase) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessInstanceQuery or() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessInstanceQuery endOr() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ProcessInstanceQuery variableValueEquals(String variableName, Object variableValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ProcessInstanceQuery variableValueNotEquals(String variableName, Object variableValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ProcessInstanceQuery variableValueEquals(Object variableValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ProcessInstanceQuery variableValueEqualsIgnoreCase(String name, String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ProcessInstanceQuery variableValueNotEqualsIgnoreCase(String name, String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ProcessInstanceQuery variableValueGreaterThan(String name, Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ProcessInstanceQuery variableValueGreaterThanOrEqual(String name, Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ProcessInstanceQuery variableValueLessThan(String name, Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ProcessInstanceQuery variableValueLessThanOrEqual(String name, Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ProcessInstanceQuery variableValueLike(String name, String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ProcessInstanceQuery variableValueLikeIgnoreCase(String name, String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessInstanceQuery locale(String locale) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessInstanceQuery withLocalizationFallback() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessInstanceQuery startedBefore(Date beforeTime) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessInstanceQuery startedAfter(Date afterTime) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessInstanceQuery startedBy(String userId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessInstanceQuery orderByProcessInstanceId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessInstanceQuery orderByProcessDefinitionId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessInstanceQuery orderByProcessDefinitionKey() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessInstanceQuery orderByTenantId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getMssqlOrDB2OrderBy() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // results /////////////////////////////////////////////////////////////////
    public long executeCount(CommandContext commandContext) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<ProcessInstance> executeList(CommandContext commandContext, Page page) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected void ensureVariablesInitialized() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void localize(ProcessInstance processInstance) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // getters /////////////////////////////////////////////////////////////////
    public boolean getOnlyProcessInstances() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getProcessInstanceId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getRootProcessInstanceId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Set<String> getProcessInstanceIds() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getBusinessKey() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isIncludeChildExecutionsWithBusinessKeyQuery() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getProcessDefinitionId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Set<String> getProcessDefinitionIds() {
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

    public String getProcessDefinitionKey() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Set<String> getProcessDefinitionKeys() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getActivityId() {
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

    public String getInvolvedUser() {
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

    public void setEventSubscriptions(List<EventSubscriptionQueryValue> eventSubscriptions) {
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

    public String getExecutionId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getDeploymentId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<String> getDeploymentIds() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isIncludeProcessVariables() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean iswithException() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getNameLikeIgnoreCase() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<ProcessInstanceQueryImpl> getOrQueryObjects() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Methods needed for ibatis because of re-use of query-xml for executions. ExecutionQuery contains a parentId property.
     */
    public String getParentId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isOnlyChildExecutions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isOnlyProcessInstanceExecutions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isOnlySubProcessExecutions() {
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

    public ProcessInstanceQuery involvedGroupsIn(List<String> involvedGroups) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
