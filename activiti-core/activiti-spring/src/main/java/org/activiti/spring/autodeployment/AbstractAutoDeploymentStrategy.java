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
package org.activiti.spring.autodeployment;

import java.io.IOException;
import java.util.List;
import org.activiti.bpmn.converter.BpmnXMLConverter;
import org.activiti.bpmn.model.BpmnModel;
import org.activiti.core.common.spring.project.ApplicationUpgradeContextService;
import org.activiti.engine.RepositoryService;
import org.activiti.engine.impl.util.io.InputStreamSource;
import org.activiti.engine.repository.DeploymentBuilder;
import org.activiti.validation.ValidationError;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.core.io.ContextResource;
import org.springframework.core.io.Resource;

/**
 * Abstract base class for implementations of {@link AutoDeploymentStrategy}.
 */
public abstract class AbstractAutoDeploymentStrategy implements AutoDeploymentStrategy {

    protected static final Logger LOGGER = LoggerFactory.getLogger(AbstractAutoDeploymentStrategy.class);

    private ApplicationUpgradeContextService applicationUpgradeContextService;

    public AbstractAutoDeploymentStrategy(ApplicationUpgradeContextService applicationUpgradeContextService) {
        this.applicationUpgradeContextService = applicationUpgradeContextService;
    }

    /**
     * Gets the deployment mode this strategy handles.
     *
     * @return the name of the deployment mode
     */
    protected abstract String getDeploymentMode();

    @Override
    public boolean handlesMode(final String mode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected String determineResourceName(final Resource resource) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected boolean validateModel(Resource resource, final RepositoryService repositoryService) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private boolean isProcessDefinitionResource(String resource) {
        return resource.endsWith(".bpmn20.xml") || resource.endsWith(".bpmn");
    }

    protected DeploymentBuilder loadApplicationUpgradeContext(DeploymentBuilder deploymentBuilder) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void loadProjectManifest(DeploymentBuilder deploymentBuilder) {
        if (applicationUpgradeContextService.hasProjectManifest()) {
            try {
                deploymentBuilder.setProjectManifest(applicationUpgradeContextService.loadProjectManifest());
            } catch (IOException e) {
                LOGGER.warn("Manifest of application not found. Project release version will not be set for deployment.");
            }
        }
    }

    private void loadEnforcedAppVersion(DeploymentBuilder deploymentBuilder) {
        if (applicationUpgradeContextService.hasEnforcedAppVersion()) {
            deploymentBuilder.setEnforcedAppVersion(applicationUpgradeContextService.getEnforcedAppVersion());
            LOGGER.warn("Enforced application version set to " + applicationUpgradeContextService.getEnforcedAppVersion().toString());
        } else {
            LOGGER.warn("Enforced application version not set.");
        }
    }
}
