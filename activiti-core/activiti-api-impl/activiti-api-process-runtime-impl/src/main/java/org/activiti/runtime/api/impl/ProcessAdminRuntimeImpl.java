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
package org.activiti.runtime.api.impl;

import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;
import org.activiti.api.model.shared.model.VariableInstance;
import org.activiti.api.process.model.ProcessDefinition;
import org.activiti.api.process.model.ProcessInstance;
import org.activiti.api.process.model.builders.ProcessPayloadBuilder;
import org.activiti.api.process.model.payloads.DeleteProcessPayload;
import org.activiti.api.process.model.payloads.GetProcessDefinitionsPayload;
import org.activiti.api.process.model.payloads.GetProcessInstancesPayload;
import org.activiti.api.process.model.payloads.GetVariablesPayload;
import org.activiti.api.process.model.payloads.ReceiveMessagePayload;
import org.activiti.api.process.model.payloads.RemoveProcessVariablesPayload;
import org.activiti.api.process.model.payloads.ResumeProcessPayload;
import org.activiti.api.process.model.payloads.SetProcessVariablesPayload;
import org.activiti.api.process.model.payloads.SignalPayload;
import org.activiti.api.process.model.payloads.StartMessagePayload;
import org.activiti.api.process.model.payloads.StartProcessPayload;
import org.activiti.api.process.model.payloads.SuspendProcessPayload;
import org.activiti.api.process.model.payloads.UpdateProcessPayload;
import org.activiti.api.process.runtime.ProcessAdminRuntime;
import org.activiti.api.runtime.model.impl.ProcessInstanceImpl;
import org.activiti.api.runtime.shared.NotFoundException;
import org.activiti.api.runtime.shared.query.Page;
import org.activiti.api.runtime.shared.query.Pageable;
import org.activiti.engine.ActivitiObjectNotFoundException;
import org.activiti.engine.RepositoryService;
import org.activiti.engine.RuntimeService;
import org.activiti.engine.repository.ProcessDefinitionQuery;
import org.activiti.runtime.api.model.impl.APIProcessDefinitionConverter;
import org.activiti.runtime.api.model.impl.APIProcessInstanceConverter;
import org.activiti.runtime.api.model.impl.APIVariableInstanceConverter;
import org.activiti.runtime.api.query.impl.PageImpl;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.transaction.annotation.Transactional;

@PreAuthorize("hasAnyRole('ACTIVITI_ADMIN','APPLICATION_MANAGER')")
public class ProcessAdminRuntimeImpl implements ProcessAdminRuntime {

    private final RepositoryService repositoryService;

    private final APIProcessDefinitionConverter processDefinitionConverter;

    private final RuntimeService runtimeService;

    private final APIProcessInstanceConverter processInstanceConverter;

    private final APIVariableInstanceConverter variableInstanceConverter;

    private final ApplicationEventPublisher eventPublisher;

    private final ProcessVariablesPayloadValidator processVariablesValidator;

    public ProcessAdminRuntimeImpl(RepositoryService repositoryService, APIProcessDefinitionConverter processDefinitionConverter, RuntimeService runtimeService, APIProcessInstanceConverter processInstanceConverter, APIVariableInstanceConverter variableInstanceConverter, ApplicationEventPublisher eventPublisher, ProcessVariablesPayloadValidator processVariablesValidator) {
        this.repositoryService = repositoryService;
        this.processDefinitionConverter = processDefinitionConverter;
        this.runtimeService = runtimeService;
        this.processInstanceConverter = processInstanceConverter;
        this.variableInstanceConverter = variableInstanceConverter;
        this.eventPublisher = eventPublisher;
        this.processVariablesValidator = processVariablesValidator;
    }

    @Override
    public ProcessDefinition processDefinition(String processDefinitionId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Set<String> latestDeploymentIds() {
        return repositoryService.createDeploymentQuery().latestVersion().list().stream().map(org.activiti.engine.repository.Deployment::getId).collect(Collectors.toSet());
    }

    @Override
    public Page<ProcessDefinition> processDefinitions(Pageable pageable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Page<ProcessDefinition> processDefinitions(Pageable pageable, GetProcessDefinitionsPayload getProcessDefinitionsPayload) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ProcessInstance start(StartProcessPayload startProcessPayload) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Page<ProcessInstance> processInstances(Pageable pageable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ProcessInstance processInstance(String processInstanceId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Page<ProcessInstance> processInstances(Pageable pageable, GetProcessInstancesPayload getProcessInstancesPayload) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ProcessInstance delete(DeleteProcessPayload deleteProcessPayload) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Transactional
    public void signal(SignalPayload signalPayload) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ProcessInstance suspend(SuspendProcessPayload suspendProcessPayload) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ProcessInstance resume(ResumeProcessPayload resumeProcessPayload) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ProcessInstance update(UpdateProcessPayload updateProcessPayload) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setVariables(SetProcessVariablesPayload setProcessVariablesPayload) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<VariableInstance> variables(GetVariablesPayload getVariablesPayload) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void removeVariables(RemoveProcessVariablesPayload removeProcessVariablesPayload) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Transactional
    public void receive(ReceiveMessagePayload messagePayload) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ProcessInstance start(StartMessagePayload messagePayload) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
