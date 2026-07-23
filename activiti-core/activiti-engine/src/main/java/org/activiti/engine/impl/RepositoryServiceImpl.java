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

import java.io.InputStream;
import java.util.Date;
import java.util.List;
import org.activiti.bpmn.model.BpmnModel;
import org.activiti.engine.RepositoryService;
import org.activiti.engine.impl.cmd.ActivateProcessDefinitionCmd;
import org.activiti.engine.impl.cmd.AddEditorSourceExtraForModelCmd;
import org.activiti.engine.impl.cmd.AddEditorSourceForModelCmd;
import org.activiti.engine.impl.cmd.AddIdentityLinkForProcessDefinitionCmd;
import org.activiti.engine.impl.cmd.ChangeDeploymentTenantIdCmd;
import org.activiti.engine.impl.cmd.CreateModelCmd;
import org.activiti.engine.impl.cmd.DeleteDeploymentCmd;
import org.activiti.engine.impl.cmd.DeleteIdentityLinkForProcessDefinitionCmd;
import org.activiti.engine.impl.cmd.DeleteModelCmd;
import org.activiti.engine.impl.cmd.DeployCmd;
import org.activiti.engine.impl.cmd.GetBpmnModelCmd;
import org.activiti.engine.impl.cmd.GetDeploymentProcessDefinitionCmd;
import org.activiti.engine.impl.cmd.GetDeploymentProcessModelCmd;
import org.activiti.engine.impl.cmd.GetDeploymentResourceCmd;
import org.activiti.engine.impl.cmd.GetDeploymentResourceNamesCmd;
import org.activiti.engine.impl.cmd.GetIdentityLinksForProcessDefinitionCmd;
import org.activiti.engine.impl.cmd.GetModelCmd;
import org.activiti.engine.impl.cmd.GetModelEditorSourceCmd;
import org.activiti.engine.impl.cmd.GetModelEditorSourceExtraCmd;
import org.activiti.engine.impl.cmd.IsProcessDefinitionSuspendedCmd;
import org.activiti.engine.impl.cmd.SaveModelCmd;
import org.activiti.engine.impl.cmd.SetDeploymentCategoryCmd;
import org.activiti.engine.impl.cmd.SetDeploymentKeyCmd;
import org.activiti.engine.impl.cmd.SetProcessDefinitionCategoryCmd;
import org.activiti.engine.impl.cmd.SuspendProcessDefinitionCmd;
import org.activiti.engine.impl.cmd.ValidateBpmnModelCmd;
import org.activiti.engine.impl.interceptor.Command;
import org.activiti.engine.impl.interceptor.CommandContext;
import org.activiti.engine.impl.persistence.entity.ModelEntity;
import org.activiti.engine.impl.repository.DeploymentBuilderImpl;
import org.activiti.engine.repository.Deployment;
import org.activiti.engine.repository.DeploymentBuilder;
import org.activiti.engine.repository.DeploymentQuery;
import org.activiti.engine.repository.Model;
import org.activiti.engine.repository.ModelQuery;
import org.activiti.engine.repository.NativeDeploymentQuery;
import org.activiti.engine.repository.NativeModelQuery;
import org.activiti.engine.repository.NativeProcessDefinitionQuery;
import org.activiti.engine.repository.ProcessDefinition;
import org.activiti.engine.repository.ProcessDefinitionQuery;
import org.activiti.engine.task.IdentityLink;
import org.activiti.validation.ValidationError;

/**
 */
public class RepositoryServiceImpl extends ServiceImpl implements RepositoryService {

    public DeploymentBuilder createDeployment() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Deployment deploy(DeploymentBuilderImpl deploymentBuilder) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void deleteDeployment(String deploymentId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void deleteDeploymentCascade(String deploymentId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void deleteDeployment(String deploymentId, boolean cascade) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setDeploymentCategory(String deploymentId, String category) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setDeploymentKey(String deploymentId, String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessDefinitionQuery createProcessDefinitionQuery() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NativeProcessDefinitionQuery createNativeProcessDefinitionQuery() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public List<String> getDeploymentResourceNames(String deploymentId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public InputStream getResourceAsStream(String deploymentId, String resourceName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void changeDeploymentTenantId(String deploymentId, String newTenantId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public DeploymentQuery createDeploymentQuery() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NativeDeploymentQuery createNativeDeploymentQuery() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessDefinition getProcessDefinition(String processDefinitionId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public BpmnModel getBpmnModel(String processDefinitionId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessDefinition getDeployedProcessDefinition(String processDefinitionId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isProcessDefinitionSuspended(String processDefinitionId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void suspendProcessDefinitionById(String processDefinitionId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void suspendProcessDefinitionById(String processDefinitionId, boolean suspendProcessInstances, Date suspensionDate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void suspendProcessDefinitionByKey(String processDefinitionKey) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void suspendProcessDefinitionByKey(String processDefinitionKey, boolean suspendProcessInstances, Date suspensionDate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void suspendProcessDefinitionByKey(String processDefinitionKey, String tenantId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void suspendProcessDefinitionByKey(String processDefinitionKey, boolean suspendProcessInstances, Date suspensionDate, String tenantId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void activateProcessDefinitionById(String processDefinitionId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void activateProcessDefinitionById(String processDefinitionId, boolean activateProcessInstances, Date activationDate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void activateProcessDefinitionByKey(String processDefinitionKey) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void activateProcessDefinitionByKey(String processDefinitionKey, boolean activateProcessInstances, Date activationDate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void activateProcessDefinitionByKey(String processDefinitionKey, String tenantId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void activateProcessDefinitionByKey(String processDefinitionKey, boolean activateProcessInstances, Date activationDate, String tenantId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setProcessDefinitionCategory(String processDefinitionId, String category) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public InputStream getProcessModel(String processDefinitionId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Model newModel() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void saveModel(Model model) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void deleteModel(String modelId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addModelEditorSource(String modelId, byte[] bytes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addModelEditorSourceExtra(String modelId, byte[] bytes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ModelQuery createModelQuery() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NativeModelQuery createNativeModelQuery() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Model getModel(String modelId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public byte[] getModelEditorSource(String modelId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public byte[] getModelEditorSourceExtra(String modelId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addCandidateStarterUser(String processDefinitionId, String userId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addCandidateStarterGroup(String processDefinitionId, String groupId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void deleteCandidateStarterGroup(String processDefinitionId, String groupId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void deleteCandidateStarterUser(String processDefinitionId, String userId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<IdentityLink> getIdentityLinksForProcessDefinition(String processDefinitionId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<ValidationError> validateProcess(BpmnModel bpmnModel) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
