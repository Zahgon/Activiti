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

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

public class TemplatesDefinition {

    private Map<String, TaskTemplateDefinition> tasks = new HashMap<>();

    @JsonProperty("default")
    private TaskTemplateDefinition defaultTemplate;

    public Map<String, TaskTemplateDefinition> getTasks() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setTasks(Map<String, TaskTemplateDefinition> tasks) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TaskTemplateDefinition getDefaultTemplate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setDefaultTemplate(TaskTemplateDefinition defaultTemplate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Optional<TemplateDefinition> findAssigneeTemplateForTask(String taskUUID) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Optional<TemplateDefinition> findCandidateTemplateForTask(String taskUUID) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isEmailNotificationEnabledForTask(String taskUUID) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean equals(Object o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
