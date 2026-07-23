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
import org.activiti.api.process.model.payloads.StartProcessPayload;

public class StartProcessPayloadBuilder {

    private String processDefinitionId;

    private String processDefinitionKey;

    private String name;

    private String businessKey;

    private Map<String, Object> variables = new HashMap<>();

    private String linkedProcessInstanceId;

    private String linkedProcessInstanceType;

    public StartProcessPayloadBuilder withVariables(Map<String, Object> variables) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public StartProcessPayloadBuilder withVariable(String name, Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public StartProcessPayloadBuilder withBusinessKey(String businessKey) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public StartProcessPayloadBuilder withProcessDefinitionId(String processDefinitionId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public StartProcessPayloadBuilder withName(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public StartProcessPayloadBuilder withProcessDefinitionKey(String processDefinitionKey) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public StartProcessPayloadBuilder withLinkedProcessInstanceId(String linkedProcessInstanceId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public StartProcessPayloadBuilder withLinkedProcessInstanceType(String linkedProcessInstanceType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public StartProcessPayload build() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
