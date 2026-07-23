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
import java.util.stream.Collectors;
import org.activiti.api.model.shared.model.VariableInstance;
import org.activiti.api.runtime.shared.NotFoundException;
import org.activiti.api.runtime.shared.query.Page;
import org.activiti.api.runtime.shared.query.Pageable;
import org.activiti.api.runtime.shared.security.SecurityManager;
import org.activiti.api.task.model.Task;
import org.activiti.api.task.model.builders.TaskPayloadBuilder;
import org.activiti.api.task.model.impl.TaskImpl;
import org.activiti.api.task.model.payloads.AssignTaskPayload;
import org.activiti.api.task.model.payloads.AssignTasksPayload;
import org.activiti.api.task.model.payloads.CandidateGroupsPayload;
import org.activiti.api.task.model.payloads.CandidateUsersPayload;
import org.activiti.api.task.model.payloads.ClaimTaskPayload;
import org.activiti.api.task.model.payloads.CompleteTaskPayload;
import org.activiti.api.task.model.payloads.CreateTaskVariablePayload;
import org.activiti.api.task.model.payloads.DeleteTaskPayload;
import org.activiti.api.task.model.payloads.GetTaskVariablesPayload;
import org.activiti.api.task.model.payloads.GetTasksPayload;
import org.activiti.api.task.model.payloads.ReleaseTaskPayload;
import org.activiti.api.task.model.payloads.UpdateTaskPayload;
import org.activiti.api.task.model.payloads.UpdateTaskVariablePayload;
import org.activiti.api.task.runtime.TaskAdminRuntime;
import org.activiti.engine.TaskService;
import org.activiti.engine.task.IdentityLink;
import org.activiti.engine.task.IdentityLinkType;
import org.activiti.engine.task.TaskQuery;
import org.activiti.runtime.api.model.impl.APITaskConverter;
import org.activiti.runtime.api.model.impl.APIVariableInstanceConverter;
import org.activiti.runtime.api.query.impl.PageImpl;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.transaction.annotation.Transactional;

@PreAuthorize("hasAnyRole('ACTIVITI_ADMIN','APPLICATION_MANAGER')")
public class TaskAdminRuntimeImpl implements TaskAdminRuntime {

    private final TaskService taskService;

    private final APITaskConverter taskConverter;

    private final APIVariableInstanceConverter variableInstanceConverter;

    private final TaskRuntimeHelper taskRuntimeHelper;

    private final SecurityManager securityManager;

    public TaskAdminRuntimeImpl(TaskService taskService, APITaskConverter taskConverter, APIVariableInstanceConverter variableInstanceConverter, TaskRuntimeHelper taskRuntimeHelper, SecurityManager securityManager) {
        this.taskService = taskService;
        this.taskConverter = taskConverter;
        this.variableInstanceConverter = variableInstanceConverter;
        this.taskRuntimeHelper = taskRuntimeHelper;
        this.securityManager = securityManager;
    }

    @Override
    public Task task(String taskId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Page<Task> tasks(Pageable pageable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Page<Task> tasks(Pageable pageable, GetTasksPayload getTasksPayload) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Task lastCreatedTaskByProcessInstanceIdAndTaskDefinitionKey(String processInstanceId, String taskDefinitionKey) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Task update(UpdateTaskPayload updateTaskPayload) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Task delete(DeleteTaskPayload deleteTaskPayload) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<VariableInstance> variables(GetTaskVariablesPayload getTaskVariablesPayload) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void createVariable(CreateTaskVariablePayload createTaskVariablePayload) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void updateVariable(UpdateTaskVariablePayload updateTaskVariablePayload) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Task complete(CompleteTaskPayload completeTaskPayload) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Task claim(ClaimTaskPayload claimTaskPayload) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Task release(ReleaseTaskPayload releaseTaskPayload) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Task assign(AssignTaskPayload assignTaskPayload) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Transactional
    @Override
    public Page<Task> assignMultiple(AssignTasksPayload assignTasksPayload) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Task assign(String taskId, String assignee) {
        taskService.setAssignee(taskId, assignee);
        return task(taskId);
    }

    @Override
    public void addCandidateUsers(CandidateUsersPayload candidateUsersPayload) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void deleteCandidateUsers(CandidateUsersPayload candidateUsersPayload) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void addCandidateGroups(CandidateGroupsPayload candidateGroupsPayload) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void deleteCandidateGroups(CandidateGroupsPayload candidateGroupsPayload) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<String> userCandidates(String taskId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<String> groupCandidates(String taskId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private List<IdentityLink> getIdentityLinks(String taskId) {
        return taskService.getIdentityLinksForTask(taskId);
    }
}
