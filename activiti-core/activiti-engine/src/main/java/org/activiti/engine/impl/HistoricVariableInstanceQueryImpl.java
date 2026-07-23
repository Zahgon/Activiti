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

import java.util.List;
import java.util.Set;
import org.activiti.engine.ActivitiIllegalArgumentException;
import org.activiti.engine.history.HistoricVariableInstance;
import org.activiti.engine.history.HistoricVariableInstanceQuery;
import org.activiti.engine.impl.context.Context;
import org.activiti.engine.impl.interceptor.CommandContext;
import org.activiti.engine.impl.interceptor.CommandExecutor;
import org.activiti.engine.impl.persistence.entity.HistoricVariableInstanceEntity;
import org.activiti.engine.impl.variable.CacheableVariable;
import org.activiti.engine.impl.variable.JPAEntityListVariableType;
import org.activiti.engine.impl.variable.JPAEntityVariableType;
import org.activiti.engine.impl.variable.VariableTypes;

/**
 */
public class HistoricVariableInstanceQueryImpl extends AbstractQuery<HistoricVariableInstanceQuery, HistoricVariableInstance> implements HistoricVariableInstanceQuery {

    private static final long serialVersionUID = 1L;

    protected String id;

    protected String taskId;

    protected Set<String> taskIds;

    protected String executionId;

    protected Set<String> executionIds;

    protected String processInstanceId;

    protected String activityInstanceId;

    protected String variableName;

    protected String variableNameLike;

    protected boolean excludeTaskRelated;

    protected boolean excludeVariableInitialization;

    protected QueryVariableValue queryVariableValue;

    public HistoricVariableInstanceQueryImpl() {
    }

    public HistoricVariableInstanceQueryImpl(CommandContext commandContext) {
        super(commandContext);
    }

    public HistoricVariableInstanceQueryImpl(CommandExecutor commandExecutor) {
        super(commandExecutor);
    }

    public HistoricVariableInstanceQuery id(String id) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricVariableInstanceQueryImpl processInstanceId(String processInstanceId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricVariableInstanceQueryImpl executionId(String executionId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricVariableInstanceQueryImpl executionIds(Set<String> executionIds) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricVariableInstanceQuery activityInstanceId(String activityInstanceId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricVariableInstanceQuery taskId(String taskId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricVariableInstanceQueryImpl taskIds(Set<String> taskIds) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public HistoricVariableInstanceQuery excludeTaskVariables() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricVariableInstanceQuery excludeVariableInitialization() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricVariableInstanceQuery variableName(String variableName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricVariableInstanceQuery variableValueEquals(String variableName, Object variableValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricVariableInstanceQuery variableValueNotEquals(String variableName, Object variableValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricVariableInstanceQuery variableValueLike(String variableName, String variableValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricVariableInstanceQuery variableValueLikeIgnoreCase(String variableName, String variableValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricVariableInstanceQuery variableNameLike(String variableNameLike) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void ensureVariablesInitialized() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long executeCount(CommandContext commandContext) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<HistoricVariableInstance> executeList(CommandContext commandContext, Page page) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // order by
    // /////////////////////////////////////////////////////////////////
    public HistoricVariableInstanceQuery orderByProcessInstanceId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricVariableInstanceQuery orderByVariableName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // getters and setters
    // //////////////////////////////////////////////////////
    public String getProcessInstanceId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getTaskId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getActivityInstanceId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean getExcludeTaskRelated() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getVariableName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getVariableNameLike() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public QueryVariableValue getQueryVariableValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
