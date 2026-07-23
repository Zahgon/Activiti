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

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;
import org.activiti.api.model.shared.model.VariableInstance;
import org.activiti.api.process.model.Deployment;
import org.activiti.api.process.model.ProcessDefinition;
import org.activiti.api.process.model.ProcessDefinitionMeta;
import org.activiti.api.process.model.ProcessInstance;
import org.activiti.api.process.model.ProcessInstanceMeta;
import org.activiti.api.process.model.builders.ProcessPayloadBuilder;
import org.activiti.api.process.model.payloads.CreateProcessInstancePayload;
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
import org.activiti.api.process.runtime.ProcessRuntime;
import org.activiti.api.process.runtime.conf.ProcessRuntimeConfiguration;
import org.activiti.api.runtime.model.impl.ProcessDefinitionMetaImpl;
import org.activiti.api.runtime.model.impl.ProcessInstanceImpl;
import org.activiti.api.runtime.model.impl.ProcessInstanceMetaImpl;
import org.activiti.api.runtime.shared.NotFoundException;
import org.activiti.api.runtime.shared.UnprocessableEntityException;
import org.activiti.api.runtime.shared.query.Page;
import org.activiti.api.runtime.shared.query.Pageable;
import org.activiti.api.runtime.shared.security.SecurityManager;
import org.activiti.core.common.spring.security.policies.ActivitiForbiddenException;
import org.activiti.core.common.spring.security.policies.ProcessSecurityPoliciesManager;
import org.activiti.core.common.spring.security.policies.SecurityPolicyAccess;
import org.activiti.engine.ActivitiObjectNotFoundException;
import org.activiti.engine.RepositoryService;
import org.activiti.engine.RuntimeService;
import org.activiti.engine.TaskService;
import org.activiti.engine.repository.ProcessDefinitionQuery;
import org.activiti.engine.runtime.ProcessInstanceBuilder;
import org.activiti.engine.task.TaskQuery;
import org.activiti.runtime.api.model.impl.APIDeploymentConverter;
import org.activiti.runtime.api.model.impl.APIProcessDefinitionConverter;
import org.activiti.runtime.api.model.impl.APIProcessInstanceConverter;
import org.activiti.runtime.api.model.impl.APIVariableInstanceConverter;
import org.activiti.runtime.api.query.impl.PageImpl;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.transaction.annotation.Transactional;

@PreAuthorize("hasRole('ACTIVITI_USER')")
public class ProcessRuntimeImpl implements ProcessRuntime {

    private static final String EVERYONE_GROUP = "*";

    private static final String NO_USER_STARTABLE_PROCESSES = "noUserStartableProcesses";

    private final RepositoryService repositoryService;

    private final APIProcessDefinitionConverter processDefinitionConverter;

    private final RuntimeService runtimeService;

    private final TaskService taskService;

    private final APIProcessInstanceConverter processInstanceConverter;

    private final APIVariableInstanceConverter variableInstanceConverter;

    private final APIDeploymentConverter deploymentConverter;

    private final ProcessRuntimeConfiguration configuration;

    private final ProcessSecurityPoliciesManager securityPoliciesManager;

    private final ApplicationEventPublisher eventPublisher;

    private final ProcessVariablesPayloadValidator processVariablesValidator;

    private final SecurityManager securityManager;

    public ProcessRuntimeImpl(RepositoryService repositoryService, APIProcessDefinitionConverter processDefinitionConverter, RuntimeService runtimeService, TaskService taskService, ProcessSecurityPoliciesManager securityPoliciesManager, APIProcessInstanceConverter processInstanceConverter, APIVariableInstanceConverter variableInstanceConverter, APIDeploymentConverter deploymentConverter, ProcessRuntimeConfiguration configuration, ApplicationEventPublisher eventPublisher, ProcessVariablesPayloadValidator processVariablesValidator, SecurityManager securityManager) {
        this.repositoryService = repositoryService;
        this.processDefinitionConverter = processDefinitionConverter;
        this.runtimeService = runtimeService;
        this.taskService = taskService;
        this.securityPoliciesManager = securityPoliciesManager;
        this.processInstanceConverter = processInstanceConverter;
        this.variableInstanceConverter = variableInstanceConverter;
        this.deploymentConverter = deploymentConverter;
        this.configuration = configuration;
        this.eventPublisher = eventPublisher;
        this.processVariablesValidator = processVariablesValidator;
        this.securityManager = securityManager;
    }

    @Override
    public ProcessDefinition processDefinition(String processDefinitionId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private ProcessDefinitionQuery createProcessDefinitionQueryWithAccessCheck() {
        return repositoryService.createProcessDefinitionQuery().startableByUser(securityManager.getAuthenticatedUserId()).startableByGroups(getCurrentUserGroupsIncludingEveryOneGroup());
    }

    private ProcessDefinitionQuery createProcessDefinitionQueryIncludingNoUserStartableProcesses() {
        return repositoryService.createProcessDefinitionQuery();
    }

    private Optional<org.activiti.engine.repository.ProcessDefinition> findLatestProcessDefinition(ProcessDefinitionQuery processDefinitionQuery) {
        return processDefinitionQuery.latestVersion().deploymentIds(latestDeploymentIds()).orderByProcessDefinitionAppVersion().desc().list().stream().findFirst();
    }

    private Set<String> latestDeploymentIds() {
        return repositoryService.createDeploymentQuery().latestVersion().list().stream().map(org.activiti.engine.repository.Deployment::getId).collect(Collectors.toSet());
    }

    private void checkProcessDefinitionBelongsToLatestDeployment(org.activiti.engine.repository.ProcessDefinition processDefinition) {
        Integer appVersion = processDefinition.getAppVersion();
        if (appVersion != null && !selectLatestDeployment().getVersion().equals(appVersion)) {
            throw new UnprocessableEntityException("Process definition with the given id:'" + processDefinition.getId() + "' belongs to a different application version.");
        }
    }

    @Override
    public Page<ProcessDefinition> processDefinitions(Pageable pageable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Page<ProcessDefinition> processDefinitions(Pageable pageable, List<String> include) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Page<ProcessDefinition> processDefinitions(Pageable pageable, GetProcessDefinitionsPayload getProcessDefinitionsPayload) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Page<ProcessDefinition> processDefinitions(Pageable pageable, GetProcessDefinitionsPayload getProcessDefinitionsPayload, List<String> include) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ProcessInstance processInstance(String processInstanceId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Page<ProcessInstance> processInstances(Pageable pageable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Page<ProcessInstance> processInstances(Pageable pageable, GetProcessInstancesPayload getProcessInstancesPayload) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ProcessRuntimeConfiguration configuration() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ProcessInstance start(StartProcessPayload startProcessPayload) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ProcessInstance startCreatedProcess(String processInstanceId, StartProcessPayload startProcessPayload) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ProcessInstance create(CreateProcessInstancePayload createProcessInstancePayload) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private ProcessInstanceBuilder createProcessInstanceBuilder(StartProcessPayload startProcessPayload) {
        ProcessDefinition processDefinition = getProcessDefinitionAndCheckUserHasRights(startProcessPayload.getProcessDefinitionId(), startProcessPayload.getProcessDefinitionKey());
        processVariablesValidator.checkStartProcessPayloadVariables(startProcessPayload, processDefinition.getId());
        return runtimeService.createProcessInstanceBuilder().processDefinitionId(processDefinition.getId()).processDefinitionKey(processDefinition.getKey()).businessKey(startProcessPayload.getBusinessKey()).variables(startProcessPayload.getVariables()).linkedProcessInstanceId(startProcessPayload.getLinkedProcessInstanceId()).linkedProcessInstanceType(startProcessPayload.getLinkedProcessInstanceType()).name(startProcessPayload.getName());
    }

    private ProcessInstanceBuilder createProcessInstanceBuilder(CreateProcessInstancePayload createProcessPayload) {
        ProcessDefinition processDefinition = getProcessDefinitionAndCheckUserHasRights(createProcessPayload.getProcessDefinitionId(), createProcessPayload.getProcessDefinitionKey());
        return runtimeService.createProcessInstanceBuilder().processDefinitionId(processDefinition.getId()).processDefinitionKey(processDefinition.getKey()).businessKey(createProcessPayload.getBusinessKey()).name(createProcessPayload.getName());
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
    public ProcessInstance delete(DeleteProcessPayload deleteProcessPayload) {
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
    public void setVariables(SetProcessVariablesPayload setProcessVariablesPayload) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Transactional
    public void signal(SignalPayload signalPayload) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ProcessDefinitionMeta processDefinitionMeta(String processDefinitionKey) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ProcessInstanceMeta processInstanceMeta(String processInstanceId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ProcessInstance update(UpdateProcessPayload updateProcessPayload) {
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

    private void checkUserCanWritePermissionOnProcessDefinition(String processDefinitionKey) {
        if (!securityPoliciesManager.canWrite(processDefinitionKey)) {
            throw new ActivitiForbiddenException("Operation not permitted for " + processDefinitionKey + " due security policy violation");
        }
    }

    private void checkUserCanWritePermissionOnProcessInstance(org.activiti.engine.runtime.ProcessInstance processInstance) {
        if (!canWriteProcessInstance(processInstance)) {
            throw new ActivitiForbiddenException("Operation not permitted for on process instance " + processInstance.getProcessInstanceId() + " due security policy violation");
        }
    }

    protected ProcessDefinition getProcessDefinitionAndCheckUserHasRights(String processDefinitionId, String processDefinitionKey) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Deployment selectLatestDeployment() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public org.activiti.engine.runtime.ProcessInstance internalProcessInstance(String processInstanceId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private boolean canReadProcessInstance(org.activiti.engine.runtime.ProcessInstance processInstance) {
        return (securityPoliciesManager.canRead(processInstance.getProcessDefinitionKey()) && (securityManager.getAuthenticatedUserId().equals(processInstance.getStartUserId()) || isATaskAssigneeOrACandidate(processInstance.getProcessInstanceId())));
    }

    private boolean canWriteProcessInstance(org.activiti.engine.runtime.ProcessInstance processInstance) {
        return (securityPoliciesManager.canWrite(processInstance.getProcessDefinitionKey()) && securityManager.getAuthenticatedUserId().equals(processInstance.getStartUserId()));
    }

    private boolean isATaskAssigneeOrACandidate(String processInstanceId) {
        String authenticatedUserId = securityManager.getAuthenticatedUserId();
        TaskQuery taskQuery = taskService.createTaskQuery().processInstanceId(processInstanceId);
        taskQuery.or().taskCandidateOrAssigned(securityManager.getAuthenticatedUserId(), securityManager.getAuthenticatedUserGroups()).taskOwner(authenticatedUserId).endOr();
        return taskQuery.count() > 0;
    }

    private List<String> getCurrentUserGroupsIncludingEveryOneGroup() {
        List<String> groups = new ArrayList<>(securityManager.getAuthenticatedUserGroups());
        groups.add(EVERYONE_GROUP);
        return groups;
    }
}
