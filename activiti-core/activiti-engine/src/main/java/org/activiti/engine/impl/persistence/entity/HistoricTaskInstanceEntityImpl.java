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

import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.activiti.engine.ProcessEngineConfiguration;
import org.activiti.engine.impl.context.Context;
import org.activiti.engine.impl.db.BulkDeleteable;

/**
 */
public class HistoricTaskInstanceEntityImpl extends HistoricScopeInstanceEntityImpl implements HistoricTaskInstanceEntity, BulkDeleteable {

    private static final long serialVersionUID = 1L;

    protected String executionId;

    protected String name;

    protected String localizedName;

    protected String parentTaskId;

    protected String description;

    protected String localizedDescription;

    protected String owner;

    protected String assignee;

    protected String taskDefinitionKey;

    protected String formKey;

    protected int priority;

    protected Date dueDate;

    protected Date claimTime;

    protected String category;

    protected String tenantId = ProcessEngineConfiguration.NO_TENANT_ID;

    protected List<HistoricVariableInstanceEntity> queryVariables;

    protected String businessKey;

    protected String taskProcessRootProcessInstanceId;

    public HistoricTaskInstanceEntityImpl() {
    }

    public HistoricTaskInstanceEntityImpl(TaskEntity task, ExecutionEntity execution) {
        this.id = task.getId();
        if (execution != null) {
            this.processDefinitionId = execution.getProcessDefinitionId();
            this.processInstanceId = execution.getProcessInstanceId();
            this.executionId = execution.getId();
        }
        this.name = task.getName();
        this.parentTaskId = task.getParentTaskId();
        this.description = task.getDescription();
        this.owner = task.getOwner();
        this.assignee = task.getAssignee();
        this.startTime = Context.getProcessEngineConfiguration().getClock().getCurrentTime();
        this.taskDefinitionKey = task.getTaskDefinitionKey();
        this.businessKey = task.getBusinessKey();
        this.setPriority(task.getPriority());
        this.setDueDate(task.getDueDate());
        this.setCategory(task.getCategory());
        // Inherit tenant id (if applicable)
        if (task.getTenantId() != null) {
            tenantId = task.getTenantId();
        }
    }

    // persistence //////////////////////////////////////////////////////////////
    public Object getPersistentState() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // getters and setters ////////////////////////////////////////////////////////
    public String getExecutionId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setExecutionId(String executionId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setName(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setLocalizedName(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getDescription() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setDescription(String description) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setLocalizedDescription(String description) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getAssignee() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getTaskProcessRootProcessInstanceId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setAssignee(String assignee) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getTaskDefinitionKey() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setTaskDefinitionKey(String taskDefinitionKey) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Date getCreateTime() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getFormKey() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setFormKey(String formKey) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getPriority() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setPriority(int priority) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Date getDueDate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setDueDate(Date dueDate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getCategory() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setCategory(String category) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getOwner() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setOwner(String owner) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getParentTaskId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setParentTaskId(String parentTaskId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Date getClaimTime() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setClaimTime(Date claimTime) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getTenantId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setTenantId(String tenantId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Date getTime() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getBusinessKey() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setBusinessKey(String businessKey) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Long getWorkTimeInMillis() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<String, Object> getTaskLocalVariables() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<String, Object> getProcessVariables() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<HistoricVariableInstanceEntity> getQueryVariables() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setQueryVariables(List<HistoricVariableInstanceEntity> queryVariables) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
