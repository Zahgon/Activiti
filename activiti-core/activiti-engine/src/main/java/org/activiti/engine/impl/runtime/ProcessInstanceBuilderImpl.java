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
package org.activiti.engine.impl.runtime;

import java.util.HashMap;
import java.util.Map;
import org.activiti.engine.impl.RuntimeServiceImpl;
import org.activiti.engine.runtime.ProcessInstance;
import org.activiti.engine.runtime.ProcessInstanceBuilder;

/**
 */
public class ProcessInstanceBuilderImpl implements ProcessInstanceBuilder {

    protected RuntimeServiceImpl runtimeService;

    protected String processDefinitionId;

    protected String processDefinitionKey;

    protected String messageName;

    protected String processInstanceName;

    protected String businessKey;

    protected String tenantId;

    protected Map<String, Object> variables;

    protected Map<String, Object> transientVariables;

    private String linkedProcessInstanceId;

    private String linkedProcessInstanceType;

    public ProcessInstanceBuilderImpl(RuntimeServiceImpl runtimeService) {
        this.runtimeService = runtimeService;
    }

    public ProcessInstanceBuilder processDefinitionId(String processDefinitionId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessInstanceBuilder processDefinitionKey(String processDefinitionKey) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessInstanceBuilder messageName(String messageName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessInstanceBuilder name(String processInstanceName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessInstanceBuilder businessKey(String businessKey) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessInstanceBuilder tenantId(String tenantId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessInstanceBuilder variables(Map<String, Object> variables) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessInstanceBuilder variable(String variableName, Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessInstanceBuilder transientVariables(Map<String, Object> transientVariables) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessInstanceBuilder transientVariable(String variableName, Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ProcessInstanceBuilder linkedProcessInstanceId(String linkedProcessInstanceId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ProcessInstanceBuilder linkedProcessInstanceType(String linkedProcessInstanceType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasProcessDefinitionIdOrKey() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessInstance start() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessInstance create() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getProcessDefinitionId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getProcessDefinitionKey() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getMessageName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getProcessInstanceName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getBusinessKey() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getLinkedProcessInstanceId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getLinkedProcessInstanceType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getTenantId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<String, Object> getVariables() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<String, Object> getTransientVariables() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
