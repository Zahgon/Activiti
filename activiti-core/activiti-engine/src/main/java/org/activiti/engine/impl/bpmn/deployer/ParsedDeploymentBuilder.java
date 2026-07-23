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

import static org.activiti.engine.impl.cmd.DeploymentSettings.RESOURCE_NAMES;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import org.activiti.engine.ActivitiException;
import org.activiti.engine.impl.bpmn.parser.BpmnParse;
import org.activiti.engine.impl.bpmn.parser.BpmnParser;
import org.activiti.engine.impl.cmd.DeploymentSettings;
import org.activiti.engine.impl.persistence.entity.DeploymentEntity;
import org.activiti.engine.impl.persistence.entity.ProcessDefinitionEntity;
import org.activiti.engine.impl.persistence.entity.ResourceEntity;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ParsedDeploymentBuilder {

    private static final Logger log = LoggerFactory.getLogger(ParsedDeploymentBuilder.class);

    protected DeploymentEntity deployment;

    protected BpmnParser bpmnParser;

    protected Map<String, Object> deploymentSettings;

    public ParsedDeploymentBuilder(DeploymentEntity deployment, BpmnParser bpmnParser, Map<String, Object> deploymentSettings) {
        this.deployment = deployment;
        this.bpmnParser = bpmnParser;
        this.deploymentSettings = deploymentSettings;
    }

    public ParsedDeployment build() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private boolean mayBeContainsProcessDefinitionResourceName(String resourceName) {
        return (!deploymentSettings.containsKey(RESOURCE_NAMES) || Optional.of(deploymentSettings.get(RESOURCE_NAMES)).filter(List.class::isInstance).map(List.class::cast).filter(it -> it.contains(resourceName)).isPresent());
    }

    protected BpmnParse createBpmnParseFromResource(ResourceEntity resource) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected boolean isBpmnResource(String resourceName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
