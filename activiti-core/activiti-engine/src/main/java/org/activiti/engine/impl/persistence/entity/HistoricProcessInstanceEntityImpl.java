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

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.activiti.engine.ProcessEngineConfiguration;
import org.activiti.engine.impl.context.Context;
import org.activiti.engine.impl.db.BulkDeleteable;

/**
 */
public class HistoricProcessInstanceEntityImpl extends HistoricScopeInstanceEntityImpl implements HistoricProcessInstanceEntity, BulkDeleteable {

    private static final long serialVersionUID = 1L;

    protected String endActivityId;

    protected String businessKey;

    protected String startUserId;

    protected String startActivityId;

    protected String superProcessInstanceId;

    protected String tenantId = ProcessEngineConfiguration.NO_TENANT_ID;

    protected String name;

    protected String localizedName;

    protected String description;

    protected String localizedDescription;

    protected String processDefinitionKey;

    protected String processDefinitionName;

    protected Integer processDefinitionVersion;

    protected String deploymentId;

    protected List<HistoricVariableInstanceEntity> queryVariables;

    public HistoricProcessInstanceEntityImpl() {
    }

    public HistoricProcessInstanceEntityImpl(ExecutionEntity processInstance) {
        id = processInstance.getId();
        processInstanceId = processInstance.getId();
        name = processInstance.getName();
        businessKey = processInstance.getBusinessKey();
        processDefinitionId = processInstance.getProcessDefinitionId();
        processDefinitionKey = processInstance.getProcessDefinitionKey();
        processDefinitionName = processInstance.getProcessDefinitionName();
        processDefinitionVersion = processInstance.getProcessDefinitionVersion();
        deploymentId = processInstance.getDeploymentId();
        startTime = processInstance.getStartTime();
        startUserId = processInstance.getStartUserId();
        startActivityId = processInstance.getActivityId();
        superProcessInstanceId = processInstance.getSuperExecution() != null ? processInstance.getSuperExecution().getProcessInstanceId() : null;
        // Inherit tenant id (if applicable)
        if (processInstance.getTenantId() != null) {
            tenantId = processInstance.getTenantId();
        }
    }

    public Object getPersistentState() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // getters and setters ////////////////////////////////////////////////////////
    public String getEndActivityId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setEndActivityId(String endActivityId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getBusinessKey() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setBusinessKey(String businessKey) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getStartUserId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setStartUserId(String startUserId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getStartActivityId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setStartActivityId(String startUserId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getSuperProcessInstanceId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setSuperProcessInstanceId(String superProcessInstanceId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getTenantId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setTenantId(String tenantId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setName(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getLocalizedName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setLocalizedName(String localizedName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getDescription() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setDescription(String description) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getLocalizedDescription() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setLocalizedDescription(String localizedDescription) {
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

    public Map<String, Object> getProcessVariables() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<HistoricVariableInstanceEntity> getQueryVariables() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setQueryVariables(List<HistoricVariableInstanceEntity> queryVariables) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // common methods //////////////////////////////////////////////////////////
    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
