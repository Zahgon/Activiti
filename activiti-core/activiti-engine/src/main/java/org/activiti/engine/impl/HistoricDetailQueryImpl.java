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
import org.activiti.engine.history.HistoricDetail;
import org.activiti.engine.history.HistoricDetailQuery;
import org.activiti.engine.impl.interceptor.CommandContext;
import org.activiti.engine.impl.interceptor.CommandExecutor;
import org.activiti.engine.impl.persistence.entity.HistoricDetailVariableInstanceUpdateEntity;
import org.activiti.engine.impl.variable.HistoricJPAEntityListVariableType;
import org.activiti.engine.impl.variable.HistoricJPAEntityVariableType;
import org.activiti.engine.impl.variable.JPAEntityListVariableType;
import org.activiti.engine.impl.variable.JPAEntityVariableType;

/**
 */
public class HistoricDetailQueryImpl extends AbstractQuery<HistoricDetailQuery, HistoricDetail> implements HistoricDetailQuery {

    private static final long serialVersionUID = 1L;

    protected String id;

    protected String taskId;

    protected String processInstanceId;

    protected String executionId;

    protected String activityId;

    protected String activityInstanceId;

    protected String type;

    protected boolean excludeTaskRelated;

    public HistoricDetailQueryImpl() {
    }

    public HistoricDetailQueryImpl(CommandContext commandContext) {
        super(commandContext);
    }

    public HistoricDetailQueryImpl(CommandExecutor commandExecutor) {
        super(commandExecutor);
    }

    public HistoricDetailQueryImpl id(String id) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricDetailQueryImpl processInstanceId(String processInstanceId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricDetailQueryImpl executionId(String executionId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricDetailQueryImpl activityId(String activityId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricDetailQueryImpl activityInstanceId(String activityInstanceId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricDetailQueryImpl taskId(String taskId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricDetailQueryImpl formProperties() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricDetailQueryImpl variableUpdates() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricDetailQueryImpl excludeTaskDetails() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long executeCount(CommandContext commandContext) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<HistoricDetail> executeList(CommandContext commandContext, Page page) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // order by
    // /////////////////////////////////////////////////////////////////
    public HistoricDetailQueryImpl orderByProcessInstanceId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricDetailQueryImpl orderByTime() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricDetailQueryImpl orderByVariableName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricDetailQueryImpl orderByFormPropertyId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricDetailQueryImpl orderByVariableRevision() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricDetailQueryImpl orderByVariableType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // getters and setters
    // //////////////////////////////////////////////////////
    public String getId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getProcessInstanceId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getTaskId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getActivityId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean getExcludeTaskRelated() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getExecutionId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getActivityInstanceId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
