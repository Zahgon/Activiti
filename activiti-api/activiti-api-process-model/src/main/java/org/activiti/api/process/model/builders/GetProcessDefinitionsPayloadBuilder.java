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

import java.util.HashSet;
import java.util.Set;
import org.activiti.api.process.model.payloads.GetProcessDefinitionsPayload;

public class GetProcessDefinitionsPayloadBuilder {

    private Set<String> processDefinitionIds;

    private Set<String> processDefinitionKeys = new HashSet<>();

    private boolean latestVersionOnly;

    public GetProcessDefinitionsPayloadBuilder withProcessDefinitionKeys(Set<String> processDefinitionKeys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public GetProcessDefinitionsPayloadBuilder withProcessDefinitionIds(Set<String> processDefinitionIds) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public GetProcessDefinitionsPayloadBuilder withProcessDefinitionId(String processDefinitionId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public GetProcessDefinitionsPayloadBuilder withProcessDefinitionKey(String processDefinitionKey) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public GetProcessDefinitionsPayloadBuilder withLatestVersionOnly(boolean latestVersionOnly) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public GetProcessDefinitionsPayload build() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
