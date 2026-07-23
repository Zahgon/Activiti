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
import org.activiti.engine.ActivitiIllegalArgumentException;
import org.activiti.engine.history.HistoricActivityInstance;
import org.activiti.engine.history.HistoricActivityInstanceQuery;
import org.activiti.engine.impl.interceptor.CommandContext;
import org.activiti.engine.impl.interceptor.CommandExecutor;

/**
 */
public class HistoricActivityInstanceQueryImpl extends AbstractQuery<HistoricActivityInstanceQuery, HistoricActivityInstance> implements HistoricActivityInstanceQuery {

    private static final long serialVersionUID = 1L;

    protected String activityInstanceId;

    protected String processInstanceId;

    protected String executionId;

    protected String processDefinitionId;

    protected String activityId;

    protected String activityName;

    protected String activityType;

    protected String assignee;

    protected String tenantId;

    protected String tenantIdLike;

    protected boolean withoutTenantId;

    protected boolean finished;

    protected boolean unfinished;

    protected String deleteReason;

    protected String deleteReasonLike;

    public HistoricActivityInstanceQueryImpl() {
    }

    public HistoricActivityInstanceQueryImpl(CommandContext commandContext) {
        super(commandContext);
    }

    public HistoricActivityInstanceQueryImpl(CommandExecutor commandExecutor) {
        super(commandExecutor);
    }

    @Override
    public long executeCount(CommandContext commandContext) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<HistoricActivityInstance> executeList(CommandContext commandContext, Page page) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricActivityInstanceQueryImpl processInstanceId(String processInstanceId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricActivityInstanceQueryImpl executionId(String executionId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricActivityInstanceQueryImpl processDefinitionId(String processDefinitionId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricActivityInstanceQueryImpl activityId(String activityId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricActivityInstanceQueryImpl activityName(String activityName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricActivityInstanceQueryImpl activityType(String activityType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricActivityInstanceQueryImpl taskAssignee(String assignee) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricActivityInstanceQueryImpl finished() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricActivityInstanceQueryImpl unfinished() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricActivityInstanceQuery deleteReason(String deleteReason) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricActivityInstanceQuery deleteReasonLike(String deleteReasonLike) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricActivityInstanceQueryImpl activityTenantId(String tenantId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getTenantId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricActivityInstanceQueryImpl activityTenantIdLike(String tenantIdLike) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getTenantIdLike() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricActivityInstanceQueryImpl activityWithoutTenantId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isWithoutTenantId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // ordering
    // /////////////////////////////////////////////////////////////////
    public HistoricActivityInstanceQueryImpl orderByHistoricActivityInstanceDuration() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricActivityInstanceQueryImpl orderByHistoricActivityInstanceEndTime() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricActivityInstanceQueryImpl orderByExecutionId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricActivityInstanceQueryImpl orderByHistoricActivityInstanceId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricActivityInstanceQueryImpl orderByProcessDefinitionId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricActivityInstanceQueryImpl orderByProcessInstanceId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricActivityInstanceQueryImpl orderByHistoricActivityInstanceStartTime() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricActivityInstanceQuery orderByActivityId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricActivityInstanceQueryImpl orderByActivityName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricActivityInstanceQueryImpl orderByActivityType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricActivityInstanceQueryImpl orderByTenantId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricActivityInstanceQueryImpl activityInstanceId(String activityInstanceId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // getters and setters
    // //////////////////////////////////////////////////////
    public String getProcessInstanceId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getExecutionId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getProcessDefinitionId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getActivityId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getActivityName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getActivityType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getAssignee() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isFinished() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isUnfinished() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getActivityInstanceId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getDeleteReason() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getDeleteReasonLike() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
