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
package org.activiti.engine.impl.bpmn.deployer;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.activiti.bpmn.constants.BpmnXMLConstants;
import org.activiti.bpmn.model.BpmnModel;
import org.activiti.bpmn.model.ExtensionElement;
import org.activiti.bpmn.model.FlowElement;
import org.activiti.bpmn.model.Process;
import org.activiti.bpmn.model.SubProcess;
import org.activiti.bpmn.model.UserTask;
import org.activiti.bpmn.model.ValuedDataObject;
import org.activiti.engine.DynamicBpmnConstants;
import org.activiti.engine.DynamicBpmnService;
import org.activiti.engine.delegate.event.ActivitiEventType;
import org.activiti.engine.delegate.event.impl.ActivitiEventBuilder;
import org.activiti.engine.impl.cfg.IdGenerator;
import org.activiti.engine.impl.context.Context;
import org.activiti.engine.impl.interceptor.CommandContext;
import org.activiti.engine.impl.persistence.deploy.Deployer;
import org.activiti.engine.impl.persistence.entity.DeploymentEntity;
import org.activiti.engine.impl.persistence.entity.ProcessDefinitionEntity;
import org.activiti.engine.impl.persistence.entity.ProcessDefinitionEntityManager;
import org.activiti.engine.impl.persistence.entity.ResourceEntity;
import org.activiti.engine.repository.ProcessDefinition;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class BpmnDeployer implements Deployer {

    private static final Logger log = LoggerFactory.getLogger(BpmnDeployer.class);

    protected IdGenerator idGenerator;

    protected ParsedDeploymentBuilderFactory parsedDeploymentBuilderFactory;

    protected BpmnDeploymentHelper bpmnDeploymentHelper;

    protected CachingAndArtifactsManager cachingAndArtifactsManager;

    private boolean disableExistingStartEventSubscriptions;

    @Override
    public void deploy(DeploymentEntity deployment, Map<String, Object> deploymentSettings) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    //
    //  /**
    //   * Creates new diagrams for process definitions if the deployment is new, the process definition in
    //   * question supports it, and the engine is configured to make new diagrams.
    //   *
    //   * When this method creates a new diagram, it also persists it via the ResourceEntityManager
    //   * and adds it to the resources of the deployment.
    //   */
    //  protected void createAndPersistNewDiagramsIfNeeded(ParsedDeployment parsedDeployment) {
    //
    //    final ProcessEngineConfigurationImpl processEngineConfiguration = Context.getProcessEngineConfiguration();
    //    final DeploymentEntity deploymentEntity = parsedDeployment.getDeployment();
    //
    //    final ResourceEntityManager resourceEntityManager = processEngineConfiguration.getResourceEntityManager();
    //
    //    for (ProcessDefinitionEntity processDefinition : parsedDeployment.getAllProcessDefinitions()) {
    //      if (processDefinitionDiagramHelper.shouldCreateDiagram(processDefinition, deploymentEntity)) {
    //        ResourceEntity resource = processDefinitionDiagramHelper.createDiagramForProcessDefinition(
    //            processDefinition, parsedDeployment.getBpmnParseForProcessDefinition(processDefinition));
    //        if (resource != null) {
    //          resourceEntityManager.insert(resource, false);
    //          deploymentEntity.addResource(resource);  // now we'll find it if we look for the diagram name later.
    //        }
    //      }
    //    }
    //  }
    protected void setProcessDefinitionDiagramNames(ParsedDeployment parsedDeployment) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected Map<ProcessDefinitionEntity, ProcessDefinitionEntity> getPreviousVersionsOfProcessDefinitions(ParsedDeployment parsedDeployment) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void setProcessDefinitionVersionsAndIds(ParsedDeployment parsedDeployment, Map<ProcessDefinitionEntity, ProcessDefinitionEntity> mapNewToOldProcessDefinitions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void persistProcessDefinitionsAndAuthorizations(ParsedDeployment parsedDeployment) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void updateTimersAndEvents(ParsedDeployment parsedDeployment, Map<ProcessDefinitionEntity, ProcessDefinitionEntity> mapNewToOldProcessDefinitions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void dispatchProcessDefinitionEntityInitializedEvent(ParsedDeployment parsedDeployment) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected String getIdForNewProcessDefinition(ProcessDefinitionEntity processDefinition) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void makeProcessDefinitionsConsistentWithPersistedVersions(ParsedDeployment parsedDeployment) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void createLocalizationValues(ProcessDefinition processDefinition, Process process) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected boolean localizeFlowElements(Collection<FlowElement> flowElements, ObjectNode infoNode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected boolean isEqualToCurrentLocalizationValue(String language, String id, String propertyName, String propertyValue, ObjectNode infoNode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void setProcessDefinitionAppVersion(ParsedDeployment parsedDeployment) {
        if (parsedDeployment.getDeployment().getProjectReleaseVersion() != null) {
            Integer version = parsedDeployment.getDeployment().getVersion();
            for (ProcessDefinitionEntity processDefinition : parsedDeployment.getAllProcessDefinitions()) {
                processDefinition.setAppVersion(version);
            }
        }
    }

    protected boolean localizeDataObjectElements(List<ValuedDataObject> dataObjects, ObjectNode infoNode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public IdGenerator getIdGenerator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setIdGenerator(IdGenerator idGenerator) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ParsedDeploymentBuilderFactory getExParsedDeploymentBuilderFactory() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setParsedDeploymentBuilderFactory(ParsedDeploymentBuilderFactory parsedDeploymentBuilderFactory) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public BpmnDeploymentHelper getBpmnDeploymentHelper() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setBpmnDeploymentHelper(BpmnDeploymentHelper bpmnDeploymentHelper) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CachingAndArtifactsManager getCachingAndArtifcatsManager() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setCachingAndArtifactsManager(CachingAndArtifactsManager manager) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setDisableExistingStartEventSubscriptions(boolean disableExistingStartEventSubscriptions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean shouldDisableExistingStartEventSubscriptions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
