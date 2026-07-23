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
package org.activiti.engine.impl.repository;

import java.io.IOException;
import java.io.InputStream;
import java.io.Serializable;
import java.io.UnsupportedEncodingException;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import org.activiti.bpmn.converter.BpmnXMLConverter;
import org.activiti.bpmn.model.BpmnModel;
import org.activiti.core.common.project.model.ProjectManifest;
import org.activiti.engine.ActivitiException;
import org.activiti.engine.ActivitiIllegalArgumentException;
import org.activiti.engine.impl.RepositoryServiceImpl;
import org.activiti.engine.impl.context.Context;
import org.activiti.engine.impl.persistence.entity.DeploymentEntity;
import org.activiti.engine.impl.persistence.entity.ResourceEntity;
import org.activiti.engine.impl.persistence.entity.ResourceEntityManager;
import org.activiti.engine.impl.util.IoUtil;
import org.activiti.engine.impl.util.ReflectUtil;
import org.activiti.engine.repository.Deployment;
import org.activiti.engine.repository.DeploymentBuilder;
import org.springframework.core.io.Resource;

/**
 */
public class DeploymentBuilderImpl implements DeploymentBuilder, Serializable {

    private static final long serialVersionUID = 1L;

    protected static final String DEFAULT_ENCODING = "UTF-8";

    protected transient RepositoryServiceImpl repositoryService;

    protected transient ResourceEntityManager resourceEntityManager;

    protected DeploymentEntity deployment;

    protected boolean isBpmn20XsdValidationEnabled = true;

    protected boolean isProcessValidationEnabled = true;

    protected boolean isDuplicateFilterEnabled;

    protected Date processDefinitionsActivationDate;

    protected Map<String, Object> deploymentProperties = new HashMap<>();

    private ProjectManifest projectManifest;

    private Integer enforcedAppVersion;

    public DeploymentBuilderImpl(RepositoryServiceImpl repositoryService) {
        this(repositoryService, Context.getProcessEngineConfiguration().getDeploymentEntityManager().create(), Context.getProcessEngineConfiguration().getResourceEntityManager());
    }

    public DeploymentBuilderImpl(RepositoryServiceImpl repositoryService, DeploymentEntity deployment, ResourceEntityManager resourceEntityManager) {
        this.repositoryService = repositoryService;
        this.deployment = deployment;
        this.resourceEntityManager = resourceEntityManager;
    }

    public DeploymentBuilder addInputStream(String resourceName, InputStream inputStream) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public DeploymentBuilder setProjectManifest(ProjectManifest projectManifest) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProjectManifest getProjectManifest() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasProjectManifestSet() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public DeploymentBuilder setEnforcedAppVersion(Integer enforcedAppVersion) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Integer getEnforcedAppVersion() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasEnforcedAppVersion() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DeploymentBuilder addInputStream(String resourceName, Resource resource) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public DeploymentBuilder addClasspathResource(String resource) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public DeploymentBuilder addString(String resourceName, String text) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public DeploymentBuilder addBytes(String resourceName, byte[] bytes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public DeploymentBuilder addZipInputStream(ZipInputStream zipInputStream) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public DeploymentBuilder addBpmnModel(String resourceName, BpmnModel bpmnModel) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public DeploymentBuilder name(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public DeploymentBuilder category(String category) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public DeploymentBuilder key(String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public DeploymentBuilder disableBpmnValidation() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public DeploymentBuilder disableSchemaValidation() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public DeploymentBuilder tenantId(String tenantId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public DeploymentBuilder enableDuplicateFiltering() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public DeploymentBuilder activateProcessDefinitionsOn(Date date) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DeploymentBuilder deploymentProperty(String propertyKey, Object propertyValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Deployment deploy() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // getters and setters
    // //////////////////////////////////////////////////////
    public DeploymentEntity getDeployment() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isProcessValidationEnabled() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isBpmn20XsdValidationEnabled() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isDuplicateFilterEnabled() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Date getProcessDefinitionsActivationDate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<String, Object> getDeploymentProperties() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
