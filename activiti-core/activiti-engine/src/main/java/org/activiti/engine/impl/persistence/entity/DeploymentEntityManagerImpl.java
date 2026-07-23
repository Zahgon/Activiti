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

import java.util.List;
import java.util.Map;
import org.activiti.bpmn.model.*;
import org.activiti.engine.ProcessEngineConfiguration;
import org.activiti.engine.delegate.event.ActivitiEventType;
import org.activiti.engine.delegate.event.impl.ActivitiEventBuilder;
import org.activiti.engine.impl.DeploymentQueryImpl;
import org.activiti.engine.impl.ModelQueryImpl;
import org.activiti.engine.impl.Page;
import org.activiti.engine.impl.ProcessDefinitionQueryImpl;
import org.activiti.engine.impl.cfg.ProcessEngineConfigurationImpl;
import org.activiti.engine.impl.jobexecutor.TimerEventHandler;
import org.activiti.engine.impl.jobexecutor.TimerStartEventJobHandler;
import org.activiti.engine.impl.jobexecutor.TimerSuspendProcessDefinitionHandler;
import org.activiti.engine.impl.persistence.entity.data.DataManager;
import org.activiti.engine.impl.persistence.entity.data.DeploymentDataManager;
import org.activiti.engine.impl.util.CollectionUtil;
import org.activiti.engine.impl.util.ProcessDefinitionUtil;
import org.activiti.engine.impl.util.TimerUtil;
import org.activiti.engine.repository.Deployment;
import org.activiti.engine.repository.Model;
import org.activiti.engine.repository.ProcessDefinition;

/**
 */
public class DeploymentEntityManagerImpl extends AbstractEntityManager<DeploymentEntity> implements DeploymentEntityManager {

    protected DeploymentDataManager deploymentDataManager;

    public DeploymentEntityManagerImpl(ProcessEngineConfigurationImpl processEngineConfiguration, DeploymentDataManager deploymentDataManager) {
        super(processEngineConfiguration);
        this.deploymentDataManager = deploymentDataManager;
    }

    public DeploymentDataManager getDeploymentDataManager() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setDeploymentDataManager(DeploymentDataManager deploymentDataManager) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected DataManager<DeploymentEntity> getDataManager() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void insert(DeploymentEntity deployment) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void deleteDeployment(String deploymentId, boolean cascade) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void updateRelatedModels(String deploymentId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void deleteProcessDefinitionIdentityLinks(String processDefinitionId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void deleteEventSubscriptions(String processDefinitionId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void deleteProcessDefinitionInfo(String processDefinitionId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void deleteProcessDefinitionForDeployment(String deploymentId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void deleteProcessInstancesForProcessDefinitions(List<ProcessDefinition> processDefinitions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void removeRelatedJobs(ProcessDefinition processDefinition) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void removeTimerSuspendProcesDefJobs(ProcessDefinition processDefinition) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void removeTimerStartJobs(String processDefinitionId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void restorePreviousStartEventsIfNeeded(ProcessDefinition processDefinition) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void restoreTimerStartEvent(ProcessDefinition previousProcessDefinition, StartEvent startEvent, EventDefinition eventDefinition) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void restoreSignalStartEvent(ProcessDefinition previousProcessDefinition, BpmnModel bpmnModel, StartEvent startEvent, EventDefinition eventDefinition) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void restoreMessageStartEvent(ProcessDefinition previousProcessDefinition, BpmnModel bpmnModel, StartEvent startEvent, EventDefinition eventDefinition) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected ProcessDefinitionEntity findLatestProcessDefinition(ProcessDefinition processDefinition) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected ProcessDefinition findNewLatestProcessDefinitionAfterRemovalOf(ProcessDefinition processDefinitionToBeRemoved) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DeploymentEntity findLatestDeploymentByName(String deploymentName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DeploymentEntity findDeploymentByVersion(Integer version) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long findDeploymentCountByQueryCriteria(DeploymentQueryImpl deploymentQuery) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<Deployment> findDeploymentsByQueryCriteria(DeploymentQueryImpl deploymentQuery, Page page) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<String> getDeploymentResourceNames(String deploymentId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<Deployment> findDeploymentsByNativeQuery(Map<String, Object> parameterMap, int firstResult, int maxResults) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long findDeploymentCountByNativeQuery(Map<String, Object> parameterMap) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
