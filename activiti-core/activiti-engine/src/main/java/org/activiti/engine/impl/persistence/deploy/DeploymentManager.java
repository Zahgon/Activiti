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
package org.activiti.engine.impl.persistence.deploy;

import static org.activiti.engine.impl.cmd.DeploymentSettings.IS_BPMN20_XSD_VALIDATION_ENABLED;
import static org.activiti.engine.impl.cmd.DeploymentSettings.IS_PROCESS_VALIDATION_ENABLED;
import static org.activiti.engine.impl.cmd.DeploymentSettings.RESOURCE_NAMES;
import java.util.List;
import java.util.Map;
import org.activiti.bpmn.model.BpmnModel;
import org.activiti.engine.ActivitiException;
import org.activiti.engine.ActivitiIllegalArgumentException;
import org.activiti.engine.ActivitiObjectNotFoundException;
import org.activiti.engine.delegate.event.ActivitiEventDispatcher;
import org.activiti.engine.delegate.event.ActivitiEventType;
import org.activiti.engine.delegate.event.impl.ActivitiEventBuilder;
import org.activiti.engine.impl.ProcessDefinitionQueryImpl;
import org.activiti.engine.impl.cfg.ProcessEngineConfigurationImpl;
import org.activiti.engine.impl.context.Context;
import org.activiti.engine.impl.interceptor.CommandContext;
import org.activiti.engine.impl.persistence.entity.DeploymentEntity;
import org.activiti.engine.impl.persistence.entity.DeploymentEntityManager;
import org.activiti.engine.impl.persistence.entity.ProcessDefinitionEntity;
import org.activiti.engine.impl.persistence.entity.ProcessDefinitionEntityManager;
import org.activiti.engine.repository.ProcessDefinition;

/**
 */
public class DeploymentManager {

    protected DeploymentCache<ProcessDefinitionCacheEntry> processDefinitionCache;

    protected ProcessDefinitionInfoCache processDefinitionInfoCache;

    // Needs to be object to avoid an import to Drools in this core class
    protected DeploymentCache<Object> knowledgeBaseCache;

    protected List<Deployer> deployers;

    protected ProcessEngineConfigurationImpl processEngineConfiguration;

    protected ProcessDefinitionEntityManager processDefinitionEntityManager;

    protected DeploymentEntityManager deploymentEntityManager;

    public void deploy(DeploymentEntity deployment) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void deploy(DeploymentEntity deployment, Map<String, Object> deploymentSettings) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessDefinition findDeployedProcessDefinitionById(String processDefinitionId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessDefinition findDeployedLatestProcessDefinitionByKey(String processDefinitionKey) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessDefinition findDeployedLatestProcessDefinitionByKeyAndTenantId(String processDefinitionKey, String tenantId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessDefinition findDeployedProcessDefinitionByKeyAndVersionAndTenantId(String processDefinitionKey, Integer processDefinitionVersion, String tenantId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessDefinitionCacheEntry resolveProcessDefinition(ProcessDefinition processDefinition) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected ProcessDefinitionCacheEntry resolveProcessDefinitionInternal(CommandContext commandContext, ProcessDefinition processDefinition, String deploymentId, String processDefinitionId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void removeDeployment(String deploymentId, boolean cascade) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void removeDeploymentInternal(String deploymentId, boolean cascade, DeploymentEntity deployment) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // getters and setters
    // //////////////////////////////////////////////////////
    public List<Deployer> getDeployers() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setDeployers(List<Deployer> deployers) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public DeploymentCache<ProcessDefinitionCacheEntry> getProcessDefinitionCache() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setProcessDefinitionCache(DeploymentCache<ProcessDefinitionCacheEntry> processDefinitionCache) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessDefinitionInfoCache getProcessDefinitionInfoCache() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setProcessDefinitionInfoCache(ProcessDefinitionInfoCache processDefinitionInfoCache) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public DeploymentCache<Object> getKnowledgeBaseCache() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setKnowledgeBaseCache(DeploymentCache<Object> knowledgeBaseCache) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfigurationImpl getProcessEngineConfiguration() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setProcessEngineConfiguration(ProcessEngineConfigurationImpl processEngineConfiguration) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessDefinitionEntityManager getProcessDefinitionEntityManager() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setProcessDefinitionEntityManager(ProcessDefinitionEntityManager processDefinitionEntityManager) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public DeploymentEntityManager getDeploymentEntityManager() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setDeploymentEntityManager(DeploymentEntityManager deploymentEntityManager) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
