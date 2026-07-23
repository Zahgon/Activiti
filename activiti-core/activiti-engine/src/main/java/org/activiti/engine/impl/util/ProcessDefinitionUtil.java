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
package org.activiti.engine.impl.util;

import org.activiti.bpmn.model.BpmnModel;
import org.activiti.bpmn.model.Process;
import org.activiti.engine.ActivitiException;
import org.activiti.engine.impl.ProcessDefinitionHelper;
import org.activiti.engine.impl.cfg.ProcessEngineConfigurationImpl;
import org.activiti.engine.impl.context.Context;
import org.activiti.engine.impl.persistence.deploy.DeploymentManager;
import org.activiti.engine.impl.persistence.deploy.ProcessDefinitionCacheEntry;
import org.activiti.engine.impl.persistence.entity.ProcessDefinitionEntity;
import org.activiti.engine.impl.persistence.entity.ProcessDefinitionEntityManager;
import org.activiti.engine.repository.ProcessDefinition;

/**
 * A utility class that hides the complexity of {@link ProcessDefinitionEntity} and {@link Process} lookup. Use this class rather than accessing the process definition cache or
 * {@link DeploymentManager} directly.
 */
public class ProcessDefinitionUtil {

    public static ProcessDefinition getProcessDefinition(String processDefinitionId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ProcessDefinition getProcessDefinition(String processDefinitionId, boolean checkCacheOnly) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ProcessDefinitionHelper getProcessDefinitionHelper() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Process getProcess(String processDefinitionId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static BpmnModel getBpmnModel(String processDefinitionId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static BpmnModel getBpmnModelFromCache(String processDefinitionId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isProcessDefinitionSuspended(String processDefinitionId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ProcessDefinitionEntity getProcessDefinitionFromDatabase(String processDefinitionId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
