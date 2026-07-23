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
package org.activiti.api.runtime.model.impl;

import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import com.fasterxml.jackson.annotation.JsonProperty;
import org.activiti.api.process.model.IntegrationContext;

public class IntegrationContextImpl implements IntegrationContext {

    private String id;

    private ProcessVariablesMap<String, Object> inBoundVariables = new ProcessVariablesMap<>();

    private ProcessVariablesMap<String, Object> outBoundVariables = new ProcessVariablesMap<>();

    private String processInstanceId;

    private String parentProcessInstanceId;

    private String rootProcessInstanceId;

    private String processDefinitionId;

    private String executionId;

    private String processDefinitionKey;

    private Integer processDefinitionVersion;

    private String businessKey;

    private String clientId;

    private String clientName;

    private String clientType;

    private String appVersion;

    private String connectorType;

    private Boolean ephemeralVariables;

    public IntegrationContextImpl() {
        this.id = UUID.randomUUID().toString();
    }

    public IntegrationContextImpl(IntegrationContext other) {
        this.id = other.getId();
        this.inBoundVariables.putAll(other.getInBoundVariables());
        this.outBoundVariables.putAll(other.getOutBoundVariables());
        this.processInstanceId = other.getProcessInstanceId();
        this.parentProcessInstanceId = other.getParentProcessInstanceId();
        this.rootProcessInstanceId = other.getRootProcessInstanceId();
        this.processDefinitionId = other.getProcessDefinitionId();
        this.executionId = other.getExecutionId();
        this.processDefinitionKey = other.getProcessDefinitionKey();
        this.processDefinitionVersion = other.getProcessDefinitionVersion();
        this.businessKey = other.getBusinessKey();
        this.clientId = other.getClientId();
        this.clientName = other.getClientName();
        this.clientType = other.getClientType();
        this.appVersion = other.getAppVersion();
        this.connectorType = other.getConnectorType();
        this.ephemeralVariables = other.hasEphemeralVariables();
    }

    @Override
    public String getId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setId(String id) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getRootProcessInstanceId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setRootProcessInstanceId(String rootProcessInstanceId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getProcessInstanceId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setProcessInstanceId(String processInstanceId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getProcessDefinitionId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setProcessDefinitionId(String processDefinitionId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getClientId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setClientId(String clientId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getConnectorType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setConnectorType(String connectorType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Map<String, Object> getInBoundVariables() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addInBoundVariables(Map<String, Object> inboundVariables) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addInBoundVariable(String name, Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Map<String, Object> getOutBoundVariables() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void addOutBoundVariable(String name, Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void addOutBoundVariables(Map<String, Object> variables) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getProcessDefinitionKey() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setProcessDefinitionKey(String processDefinitionKey) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Integer getProcessDefinitionVersion() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setProcessDefinitionVersion(Integer processDefinitionVersion) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getClientName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setClientName(String clientName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getClientType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setClientType(String clientType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getBusinessKey() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setBusinessKey(String businessKey) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getParentProcessInstanceId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setParentProcessInstanceId(String parentProcessInstanceId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getAppVersion() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setAppVersion(String appVersion) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getExecutionId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setExecutionId(String executionId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setEphemeralVariables(Boolean ephemeralVariables) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean equals(Object obj) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private String printKeys(Set<String> keys) {
        return Stream.ofNullable(keys).map(String::valueOf).collect(Collectors.joining(", "));
    }

    @SuppressWarnings("unchecked")
    @Override
    public <T> T getInBoundVariable(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    @Override
    public <T> T getInBoundVariable(String name, Class<T> type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    @Override
    public <T> T getOutBoundVariable(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    @Override
    public <T> T getOutBoundVariable(String name, Class<T> type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @JsonProperty("ephemeralVariables")
    public boolean hasEphemeralVariables() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void clearOutBoundVariables() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void clearInBoundVariables() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
