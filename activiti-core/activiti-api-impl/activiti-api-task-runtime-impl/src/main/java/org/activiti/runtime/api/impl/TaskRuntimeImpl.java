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
import java.util.Objects;
import org.activiti.api.model.shared.model.VariableInstance;
import org.activiti.api.runtime.shared.NotFoundException;
import org.activiti.api.runtime.shared.query.Page;
import org.activiti.api.runtime.shared.query.Pageable;
import org.activiti.api.runtime.shared.security.SecurityManager;
import org.activiti.api.task.model.Task;
import org.activiti.api.task.model.builders.TaskPayloadBuilder;
import org.activiti.api.task.model.impl.TaskImpl;
import org.activiti.api.task.model.payloads.AssignTaskPayload;
import org.activiti.api.task.model.payloads.CandidateGroupsPayload;
import org.activiti.api.task.model.payloads.CandidateUsersPayload;
import org.activiti.api.task.model.payloads.ClaimTaskPayload;
import org.activiti.api.task.model.payloads.CompleteTaskPayload;
import org.activiti.api.task.model.payloads.CreateTaskPayload;
import org.activiti.api.task.model.payloads.CreateTaskVariablePayload;
import org.activiti.api.task.model.payloads.DeleteTaskPayload;
import org.activiti.api.task.model.payloads.GetTaskVariablesPayload;
import org.activiti.api.task.model.payloads.GetTasksPayload;
import org.activiti.api.task.model.payloads.ReleaseTaskPayload;
import org.activiti.api.task.model.payloads.SaveTaskPayload;
import org.activiti.api.task.model.payloads.UpdateTaskPayload;
import org.activiti.api.task.model.payloads.UpdateTaskVariablePayload;
import org.activiti.api.task.runtime.TaskRuntime;
import org.activiti.api.task.runtime.conf.TaskRuntimeConfiguration;
import org.activiti.engine.TaskService;
import org.activiti.engine.task.IdentityLink;
import org.activiti.engine.task.IdentityLinkType;
import org.activiti.engine.task.TaskQuery;
import org.activiti.runtime.api.model.impl.APITaskConverter;
import org.activiti.runtime.api.model.impl.APIVariableInstanceConverter;
import org.activiti.runtime.api.query.impl.PageImpl;
import org.springframework.security.access.prepost.PreAuthorize;

@PreAuthorize("hasRole('ACTIVITI_USER')")
public class TaskRuntimeImpl implements TaskRuntime {

    private final TaskService taskService;

    private final APITaskConverter taskConverter;

    private final APIVariableInstanceConverter variableInstanceConverter;

    private final TaskRuntimeConfiguration configuration;

    private final SecurityManager securityManager;

    private final TaskRuntimeHelper taskRuntimeHelper;

    public TaskRuntimeImpl(TaskService taskService, SecurityManager securityManager, APITaskConverter taskConverter, APIVariableInstanceConverter variableInstanceConverter, TaskRuntimeConfiguration configuration, TaskRuntimeHelper taskRuntimeHelper) {
        this.taskService = taskService;
        this.securityManager = securityManager;
        this.taskConverter = taskConverter;
        this.variableInstanceConverter = variableInstanceConverter;
        this.configuration = configuration;
        this.taskRuntimeHelper = taskRuntimeHelper;
    }

    @Override
    public TaskRuntimeConfiguration configuration() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Task task(String taskId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Task reassignedTask(String taskId) {
        return taskConverter.fromWithCandidates(taskRuntimeHelper.getInternalTask(taskId));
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
    public Task update(UpdateTaskPayload updateTaskPayload) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Task delete(DeleteTaskPayload deleteTaskPayload) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Task create(CreateTaskPayload createTaskPayload) {
        throw new UnsupportedOperationException("STUB: not implemented");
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
    public void save(SaveTaskPayload saveTaskPayload) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Task assign(AssignTaskPayload assignTaskPayload) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private List<IdentityLink> getIdentityLinks(String taskId) {
        String authenticatedUserId = securityManager.getAuthenticatedUserId();
        if (authenticatedUserId != null && !authenticatedUserId.isEmpty()) {
            List<String> userRoles = securityManager.getAuthenticatedUserRoles();
            List<String> userGroups = securityManager.getAuthenticatedUserGroups();
            org.activiti.engine.task.Task internalTask = taskService.createTaskQuery().taskCandidateOrAssigned(authenticatedUserId, userGroups).taskId(taskId).singleResult();
            if (internalTask == null) {
                throw new NotFoundException("Unable to find task for the given id: " + taskId + " for user: " + authenticatedUserId + " (with groups: " + userGroups + " & with roles: " + userRoles + ")");
            }
            return taskService.getIdentityLinksForTask(taskId);
        }
        throw new IllegalStateException("There is no authenticated user, we need a user authenticated to find tasks");
    }

    private void assertAssigneeIsACandidateUser(String taskId, String assignee) {
        List<String> userCandidates = userCandidates(taskId);
        if (!userCandidates.contains(assignee)) {
            throw new IllegalStateException("You cannot assign a task to " + assignee + " due it is not a candidate for it");
        }
    }

    private void reassignTask(String taskId, String assignee) {
        releaseTask(taskId);
        taskService.claim(taskId, assignee);
    }

    private void releaseTask(String taskId) {
        assertCanReleaseTask(taskId);
        taskService.unclaim(taskId);
    }

    private void assertCanReleaseTask(String taskId) {
        Task task = task(taskId);
        if (task.getAssignee() == null || task.getAssignee().isEmpty()) {
            throw new IllegalStateException("You cannot release a task that is not claimed");
        }
        String authenticatedUserId = securityManager.getAuthenticatedUserId();
        if (!task.getAssignee().equals(authenticatedUserId)) {
            throw new IllegalStateException("You cannot release a task where you are not the assignee");
        }
    }
}
