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
package org.activiti.api.process.model.payloads;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;
import org.activiti.api.model.shared.Payload;

public class GetProcessInstancesPayload implements Payload {

    private String id;

    private Set<String> processDefinitionKeys = new HashSet<>();

    private String businessKey;

    private boolean suspendedOnly;

    private boolean activeOnly;

    private String parentProcessInstanceId;

    public GetProcessInstancesPayload() {
        this.id = UUID.randomUUID().toString();
    }

    @Override
    public String getId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getBusinessKey() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setBusinessKey(String businessKey) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Set<String> getProcessDefinitionKeys() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setProcessDefinitionKeys(Set<String> processDefinitionKeys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isSuspendedOnly() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setSuspendedOnly(boolean suspendedOnly) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isActiveOnly() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setActiveOnly(boolean activeOnly) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getParentProcessInstanceId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setParentProcessInstanceId(String parentProcessInstanceId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
