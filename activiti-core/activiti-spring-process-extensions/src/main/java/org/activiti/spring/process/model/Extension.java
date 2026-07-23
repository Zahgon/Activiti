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
package org.activiti.spring.process.model;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import org.activiti.spring.process.model.ProcessVariablesMapping.MappingType;

public class Extension {

    private static final ProcessVariablesMapping EMPTY_PROCESS_VARIABLES_MAPPING = new ProcessVariablesMapping();

    private Map<String, VariableDefinition> properties = new HashMap<>();

    private Map<String, ProcessVariablesMapping> mappings = new HashMap<>();

    private Map<String, ProcessConstantsMapping> constants = new HashMap<>();

    private TemplatesDefinition templates = new TemplatesDefinition();

    private Map<String, AssignmentDefinition> assignments = new HashMap<>();

    public Map<String, VariableDefinition> getProperties() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setProperties(Map<String, VariableDefinition> properties) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<String, ProcessVariablesMapping> getMappings() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setMappings(Map<String, ProcessVariablesMapping> mappings) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<String, ProcessConstantsMapping> getConstants() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setConstants(Map<String, ProcessConstantsMapping> constants) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessConstantsMapping getConstantForFlowElement(String flowElementUUID) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessVariablesMapping getMappingForFlowElement(String flowElementUUID) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Optional<TemplateDefinition> findAssigneeTemplateForTask(String taskUUID) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Optional<TemplateDefinition> findCandidateTemplateForTask(String taskUUID) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public VariableDefinition getProperty(String propertyUUID) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public VariableDefinition getPropertyByName(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasMapping(String taskId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean shouldMapAllInputs(String elementId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean shouldMapAllOutputs(String elementId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TemplatesDefinition getTemplates() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setTemplates(TemplatesDefinition templates) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<String, AssignmentDefinition> getAssignments() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setAssignments(Map<String, AssignmentDefinition> assignments) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
