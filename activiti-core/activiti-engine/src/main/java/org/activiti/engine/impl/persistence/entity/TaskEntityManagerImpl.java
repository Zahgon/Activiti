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
package org.activiti.engine.impl.persistence.entity;

import java.util.List;
import java.util.Map;
import org.activiti.engine.ActivitiException;
import org.activiti.engine.delegate.TaskListener;
import org.activiti.engine.delegate.event.ActivitiEventType;
import org.activiti.engine.delegate.event.impl.ActivitiEventBuilder;
import org.activiti.engine.impl.TaskQueryImpl;
import org.activiti.engine.impl.cfg.ProcessEngineConfigurationImpl;
import org.activiti.engine.impl.history.HistoryLevel;
import org.activiti.engine.impl.persistence.CountingExecutionEntity;
import org.activiti.engine.impl.persistence.entity.data.DataManager;
import org.activiti.engine.impl.persistence.entity.data.TaskDataManager;
import org.activiti.engine.task.IdentityLinkType;
import org.activiti.engine.task.Task;
import org.activiti.engine.task.TaskInfo;
import org.apache.commons.lang3.StringUtils;

/**
 */
public class TaskEntityManagerImpl extends AbstractEntityManager<TaskEntity> implements TaskEntityManager {

    protected TaskDataManager taskDataManager;

    public TaskEntityManagerImpl(ProcessEngineConfigurationImpl processEngineConfiguration, TaskDataManager taskDataManager) {
        super(processEngineConfiguration);
        this.taskDataManager = taskDataManager;
    }

    @Override
    protected DataManager<TaskEntity> getDataManager() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public TaskEntity create() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void insert(TaskEntity taskEntity, boolean fireCreateEvent) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void insert(TaskEntity taskEntity, ExecutionEntity execution) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void changeTaskAssignee(TaskEntity taskEntity, String assignee) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void changeTaskAssigneeNoEvents(TaskEntity taskEntity, String assignee) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void changeTaskAssignee(TaskEntity taskEntity, String assignee, boolean fireEvents) {
        if ((taskEntity.getAssignee() != null && !taskEntity.getAssignee().equals(assignee)) || (taskEntity.getAssignee() == null && assignee != null)) {
            taskEntity.setAssignee(assignee);
            if (fireEvents) {
                fireAssignmentEvents(taskEntity);
            } else {
                recordTaskAssignment(taskEntity);
            }
            if (taskEntity.getId() != null) {
                getHistoryManager().recordTaskAssigneeChange(taskEntity.getId(), taskEntity.getAssignee());
                addAssigneeIdentityLinks(taskEntity);
                update(taskEntity, fireEvents);
            }
        }
    }

    @Override
    public void changeTaskOwner(TaskEntity taskEntity, String owner) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void fireAssignmentEvents(TaskEntity taskEntity) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void recordTaskAssignment(TaskEntity taskEntity) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void addAssigneeIdentityLinks(TaskEntity taskEntity) {
        if (taskEntity.getAssignee() != null && taskEntity.getProcessInstance() != null) {
            getIdentityLinkEntityManager().involveUser(taskEntity.getProcessInstance(), taskEntity.getAssignee(), IdentityLinkType.PARTICIPANT);
        }
    }

    protected void addOwnerIdentityLink(TaskEntity taskEntity, String owner) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void deleteTasksByProcessInstanceId(String processInstanceId, String deleteReason, boolean cascade) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void deleteTask(TaskEntity task, String deleteReason, boolean cascade, boolean cancel) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void delete(TaskEntity entity, boolean fireDeleteEvent) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<TaskEntity> findTasksByExecutionId(String executionId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<TaskEntity> findTasksByProcessInstanceId(String processInstanceId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<Task> findTasksByQueryCriteria(TaskQueryImpl taskQuery) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<Task> findTasksAndVariablesByQueryCriteria(TaskQueryImpl taskQuery) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long findTaskCountByQueryCriteria(TaskQueryImpl taskQuery) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<Task> findTasksByNativeQuery(Map<String, Object> parameterMap, int firstResult, int maxResults) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long findTaskCountByNativeQuery(Map<String, Object> parameterMap) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<Task> findTasksByParentTaskId(String parentTaskId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void deleteTask(String taskId, String deleteReason, boolean cascade, boolean cancel) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void deleteTask(String taskId, String deleteReason, boolean cascade) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void updateTaskTenantIdForDeployment(String deploymentId, String newTenantId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TaskDataManager getTaskDataManager() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setTaskDataManager(TaskDataManager taskDataManager) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
