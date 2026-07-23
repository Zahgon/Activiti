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
package org.activiti.api.process.model.builders;

import java.util.HashMap;
import java.util.Map;
import org.activiti.api.process.model.ProcessInstance;
import org.activiti.api.process.model.payloads.SetProcessVariablesPayload;

public class SetVariablesPayloadBuilder {

    private String processInstanceId;

    private Map<String, Object> variables = new HashMap<>();

    public SetVariablesPayloadBuilder() {
    }

    public SetVariablesPayloadBuilder(String processInstanceId) {
        this.processInstanceId = processInstanceId;
    }

    public SetVariablesPayloadBuilder(ProcessInstance processInstance) {
        this.processInstanceId = processInstance.getId();
    }

    public SetVariablesPayloadBuilder withProcessInstanceId(String processInstanceId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SetVariablesPayloadBuilder withProcessInstance(ProcessInstance processInstance) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SetVariablesPayloadBuilder withVariables(Map<String, Object> variables) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SetVariablesPayloadBuilder withVariable(String name, Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SetProcessVariablesPayload build() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
