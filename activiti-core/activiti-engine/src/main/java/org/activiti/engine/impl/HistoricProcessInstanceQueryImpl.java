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
import org.activiti.engine.ActivitiException;
import org.activiti.engine.ActivitiIllegalArgumentException;
import org.activiti.engine.DynamicBpmnConstants;
import org.activiti.engine.history.HistoricProcessInstance;
import org.activiti.engine.history.HistoricProcessInstanceQuery;
import org.activiti.engine.impl.context.Context;
import org.activiti.engine.impl.interceptor.CommandContext;
import org.activiti.engine.impl.interceptor.CommandExecutor;
import org.activiti.engine.impl.persistence.entity.HistoricProcessInstanceEntity;
import org.activiti.engine.repository.ProcessDefinition;

/**
 */
public class HistoricProcessInstanceQueryImpl extends AbstractVariableQueryImpl<HistoricProcessInstanceQuery, HistoricProcessInstance> implements HistoricProcessInstanceQuery {

    private static final long serialVersionUID = 1L;

    protected String processInstanceId;

    protected String processDefinitionId;

    protected String businessKey;

    protected String deploymentId;

    protected List<String> deploymentIds;

    protected boolean finished;

    protected boolean unfinished;

    protected boolean deleted;

    protected boolean notDeleted;

    protected String startedBy;

    protected String superProcessInstanceId;

    protected boolean excludeSubprocesses;

    protected List<String> processDefinitionKeyIn;

    protected List<String> processKeyNotIn;

    protected Date startedBefore;

    protected Date startedAfter;

    protected Date finishedBefore;

    protected Date finishedAfter;

    protected String processDefinitionKey;

    protected String processDefinitionCategory;

    protected String processDefinitionName;

    protected Integer processDefinitionVersion;

    protected Set<String> processInstanceIds;

    protected String involvedUser;

    protected boolean includeProcessVariables;

    protected Integer processInstanceVariablesLimit;

    protected boolean withJobException;

    protected String tenantId;

    protected String tenantIdLike;

    protected boolean withoutTenantId;

    protected String name;

    protected String nameLike;

    protected String nameLikeIgnoreCase;

    protected String locale;

    protected boolean withLocalizationFallback;

    protected List<HistoricProcessInstanceQueryImpl> orQueryObjects = new ArrayList<HistoricProcessInstanceQueryImpl>();

    protected HistoricProcessInstanceQueryImpl currentOrQueryObject = null;

    protected boolean inOrStatement = false;

    protected List<String> involvedGroups;

    public HistoricProcessInstanceQueryImpl() {
    }

    public HistoricProcessInstanceQueryImpl(CommandContext commandContext) {
        super(commandContext);
    }

    public HistoricProcessInstanceQueryImpl(CommandExecutor commandExecutor) {
        super(commandExecutor);
    }

    public HistoricProcessInstanceQueryImpl processInstanceId(String processInstanceId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricProcessInstanceQuery processInstanceIds(Set<String> processInstanceIds) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricProcessInstanceQueryImpl processDefinitionId(String processDefinitionId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricProcessInstanceQuery processDefinitionKey(String processDefinitionKey) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public HistoricProcessInstanceQuery processDefinitionKeyIn(List<String> processDefinitionKeys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricProcessInstanceQuery processDefinitionCategory(String processDefinitionCategory) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricProcessInstanceQuery processDefinitionName(String processDefinitionName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricProcessInstanceQuery processDefinitionVersion(Integer processDefinitionVersion) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricProcessInstanceQuery processInstanceBusinessKey(String businessKey) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricProcessInstanceQuery deploymentId(String deploymentId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricProcessInstanceQuery deploymentIdIn(List<String> deploymentIds) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricProcessInstanceQuery finished() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricProcessInstanceQuery unfinished() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricProcessInstanceQuery deleted() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricProcessInstanceQuery notDeleted() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricProcessInstanceQuery startedBy(String startedBy) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricProcessInstanceQuery processDefinitionKeyNotIn(List<String> processDefinitionKeys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricProcessInstanceQuery startedAfter(Date startedAfter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricProcessInstanceQuery startedBefore(Date startedBefore) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricProcessInstanceQuery finishedAfter(Date finishedAfter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricProcessInstanceQuery finishedBefore(Date finishedBefore) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricProcessInstanceQuery superProcessInstanceId(String superProcessInstanceId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricProcessInstanceQuery excludeSubprocesses(boolean excludeSubprocesses) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public HistoricProcessInstanceQuery involvedUser(String involvedUser) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricProcessInstanceQuery includeProcessVariables() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricProcessInstanceQuery limitProcessInstanceVariables(Integer processInstanceVariablesLimit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Integer getProcessInstanceVariablesLimit() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricProcessInstanceQuery withJobException() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricProcessInstanceQuery processInstanceTenantId(String tenantId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricProcessInstanceQuery processInstanceTenantIdLike(String tenantIdLike) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricProcessInstanceQuery processInstanceWithoutTenantId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public HistoricProcessInstanceQuery processInstanceName(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public HistoricProcessInstanceQuery processInstanceNameLike(String nameLike) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public HistoricProcessInstanceQuery processInstanceNameLikeIgnoreCase(String nameLikeIgnoreCase) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public HistoricProcessInstanceQuery variableValueEquals(String variableName, Object variableValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public HistoricProcessInstanceQuery variableValueNotEquals(String variableName, Object variableValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public HistoricProcessInstanceQuery variableValueEquals(Object variableValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public HistoricProcessInstanceQuery variableValueEqualsIgnoreCase(String name, String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public HistoricProcessInstanceQuery variableValueNotEqualsIgnoreCase(String name, String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public HistoricProcessInstanceQuery variableValueGreaterThan(String name, Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public HistoricProcessInstanceQuery variableValueGreaterThanOrEqual(String name, Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public HistoricProcessInstanceQuery variableValueLessThan(String name, Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public HistoricProcessInstanceQuery variableValueLessThanOrEqual(String name, Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public HistoricProcessInstanceQuery variableValueLike(String name, String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricProcessInstanceQuery locale(String locale) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricProcessInstanceQuery withLocalizationFallback() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public HistoricProcessInstanceQuery variableValueLikeIgnoreCase(String name, String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricProcessInstanceQuery or() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricProcessInstanceQuery endOr() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricProcessInstanceQuery orderByProcessInstanceBusinessKey() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricProcessInstanceQuery orderByProcessInstanceDuration() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricProcessInstanceQuery orderByProcessInstanceStartTime() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricProcessInstanceQuery orderByProcessInstanceEndTime() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricProcessInstanceQuery orderByProcessDefinitionId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricProcessInstanceQuery orderByProcessInstanceId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricProcessInstanceQuery orderByTenantId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getMssqlOrDB2OrderBy() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long executeCount(CommandContext commandContext) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<HistoricProcessInstance> executeList(CommandContext commandContext, Page page) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void localize(HistoricProcessInstance processInstance, CommandContext commandContext) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected void ensureVariablesInitialized() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected void checkQueryOk() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getBusinessKey() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isOpen() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getProcessDefinitionId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getProcessDefinitionKey() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<String> getProcessDefinitionKeyIn() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getProcessDefinitionIdLike() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getProcessDefinitionName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getProcessDefinitionCategory() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Integer getProcessDefinitionVersion() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getProcessInstanceId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Set<String> getProcessInstanceIds() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getStartedBy() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getSuperProcessInstanceId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isExcludeSubprocesses() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<String> getProcessKeyNotIn() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Date getStartedAfter() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Date getStartedBefore() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Date getFinishedAfter() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Date getFinishedBefore() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getInvolvedUser() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getNameLike() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static long getSerialversionuid() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getDeploymentId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<String> getDeploymentIds() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isFinished() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isUnfinished() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isDeleted() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isNotDeleted() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isIncludeProcessVariables() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isWithException() {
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

    public String getNameLikeIgnoreCase() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<HistoricProcessInstanceQueryImpl> getOrQueryObjects() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<String> getInvolvedGroups() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricProcessInstanceQuery involvedGroupsIn(List<String> involvedGroups) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
