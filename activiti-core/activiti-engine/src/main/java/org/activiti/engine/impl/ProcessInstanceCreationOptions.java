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

import org.activiti.engine.repository.ProcessDefinition;
import java.util.Map;

public class ProcessInstanceCreationOptions {

    private final ProcessDefinition processDefinition;

    private final String businessKey;

    private final String processInstanceName;

    private final Map<String, Object> variables;

    private final Map<String, Object> transientVariables;

    private final String linkedProcessInstanceId;

    private final String linkedProcessInstanceType;

    private ProcessInstanceCreationOptions(Builder builder) {
        this.processDefinition = builder.processDefinition;
        this.businessKey = builder.businessKey;
        this.processInstanceName = builder.processInstanceName;
        this.variables = builder.variables;
        this.transientVariables = builder.transientVariables;
        this.linkedProcessInstanceId = builder.linkedProcessInstanceId;
        this.linkedProcessInstanceType = builder.linkedProcessInstanceType;
    }

    public static Builder builder(ProcessDefinition processDefinition) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static class Builder {

        private final ProcessDefinition processDefinition;

        private String businessKey;

        private String processInstanceName;

        private Map<String, Object> variables;

        private Map<String, Object> transientVariables;

        private String linkedProcessInstanceId;

        private String linkedProcessInstanceType;

        private Builder(ProcessDefinition processDefinition) {
            this.processDefinition = processDefinition;
        }

        public Builder businessKey(String businessKey) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder processInstanceName(String processInstanceName) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder variables(Map<String, Object> variables) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder transientVariables(Map<String, Object> transientVariables) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder linkedProcessInstanceId(String linkedProcessInstanceId) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder linkedProcessInstanceType(String linkedProcessInstanceType) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public ProcessInstanceCreationOptions build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public ProcessDefinition getProcessDefinition() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getBusinessKey() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getProcessInstanceName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<String, Object> getVariables() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<String, Object> getTransientVariables() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getLinkedProcessInstanceId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getLinkedProcessInstanceType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
