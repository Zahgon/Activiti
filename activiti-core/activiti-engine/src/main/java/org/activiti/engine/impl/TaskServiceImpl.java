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
package org.activiti.engine.impl;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.activiti.engine.ActivitiIllegalArgumentException;
import org.activiti.engine.TaskService;
import org.activiti.engine.impl.cfg.ProcessEngineConfigurationImpl;
import org.activiti.engine.impl.cmd.AddCommentCmd;
import org.activiti.engine.impl.cmd.AddIdentityLinkCmd;
import org.activiti.engine.impl.cmd.ClaimTaskCmd;
import org.activiti.engine.impl.cmd.CompleteTaskCmd;
import org.activiti.engine.impl.cmd.CreateAttachmentCmd;
import org.activiti.engine.impl.cmd.DelegateTaskCmd;
import org.activiti.engine.impl.cmd.DeleteAttachmentCmd;
import org.activiti.engine.impl.cmd.DeleteCommentCmd;
import org.activiti.engine.impl.cmd.DeleteIdentityLinkCmd;
import org.activiti.engine.impl.cmd.DeleteTaskCmd;
import org.activiti.engine.impl.cmd.GetAttachmentCmd;
import org.activiti.engine.impl.cmd.GetAttachmentContentCmd;
import org.activiti.engine.impl.cmd.GetCommentCmd;
import org.activiti.engine.impl.cmd.GetIdentityLinksForTaskCmd;
import org.activiti.engine.impl.cmd.GetProcessInstanceAttachmentsCmd;
import org.activiti.engine.impl.cmd.GetProcessInstanceCommentsCmd;
import org.activiti.engine.impl.cmd.GetSubTasksCmd;
import org.activiti.engine.impl.cmd.GetTaskAttachmentsCmd;
import org.activiti.engine.impl.cmd.GetTaskCommentsByTypeCmd;
import org.activiti.engine.impl.cmd.GetTaskCommentsCmd;
import org.activiti.engine.impl.cmd.GetTaskDataObjectCmd;
import org.activiti.engine.impl.cmd.GetTaskDataObjectsCmd;
import org.activiti.engine.impl.cmd.GetTaskEventCmd;
import org.activiti.engine.impl.cmd.GetTaskEventsCmd;
import org.activiti.engine.impl.cmd.GetTaskVariableCmd;
import org.activiti.engine.impl.cmd.GetTaskVariableInstanceCmd;
import org.activiti.engine.impl.cmd.GetTaskVariableInstancesCmd;
import org.activiti.engine.impl.cmd.GetTaskVariablesCmd;
import org.activiti.engine.impl.cmd.GetTasksLocalVariablesCmd;
import org.activiti.engine.impl.cmd.GetTypeCommentsCmd;
import org.activiti.engine.impl.cmd.HasTaskVariableCmd;
import org.activiti.engine.impl.cmd.NewTaskCmd;
import org.activiti.engine.impl.cmd.RemoveTaskVariablesCmd;
import org.activiti.engine.impl.cmd.ResolveTaskCmd;
import org.activiti.engine.impl.cmd.SaveAttachmentCmd;
import org.activiti.engine.impl.cmd.SaveTaskCmd;
import org.activiti.engine.impl.cmd.SetTaskDueDateCmd;
import org.activiti.engine.impl.cmd.SetTaskPriorityCmd;
import org.activiti.engine.impl.cmd.SetTaskVariablesCmd;
import org.activiti.engine.impl.persistence.entity.VariableInstance;
import org.activiti.engine.runtime.DataObject;
import org.activiti.engine.task.Attachment;
import org.activiti.engine.task.Comment;
import org.activiti.engine.task.Event;
import org.activiti.engine.task.IdentityLink;
import org.activiti.engine.task.IdentityLinkType;
import org.activiti.engine.task.NativeTaskQuery;
import org.activiti.engine.task.Task;
import org.activiti.engine.task.TaskQuery;

/**
 */
public class TaskServiceImpl extends ServiceImpl implements TaskService {

    public TaskServiceImpl(ProcessEngineConfigurationImpl processEngineConfiguration) {
        super(processEngineConfiguration);
    }

    public Task newTask() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Task newTask(String taskId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Task saveTask(Task task) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void deleteTask(String taskId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void deleteTasks(Collection<String> taskIds) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void deleteTask(String taskId, boolean cascade) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void deleteTasks(Collection<String> taskIds, boolean cascade) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void deleteTask(String taskId, String deleteReason) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void deleteTask(String taskId, String deleteReason, boolean cancel) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void deleteTasks(Collection<String> taskIds, String deleteReason) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void deleteTasks(Collection<String> taskIds, String deleteReason, boolean cancel) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setAssignee(String taskId, String userId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setOwner(String taskId, String userId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addCandidateUser(String taskId, String userId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addCandidateGroup(String taskId, String groupId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addUserIdentityLink(String taskId, String userId, String identityLinkType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addUserIdentityLink(String taskId, String userId, String identityLinkType, byte[] details) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addGroupIdentityLink(String taskId, String groupId, String identityLinkType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void deleteCandidateGroup(String taskId, String groupId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void deleteCandidateUser(String taskId, String userId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void deleteGroupIdentityLink(String taskId, String groupId, String identityLinkType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void deleteUserIdentityLink(String taskId, String userId, String identityLinkType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<IdentityLink> getIdentityLinksForTask(String taskId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void claim(String taskId, String userId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void unclaim(String taskId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void complete(String taskId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void complete(String taskId, Map<String, Object> variables) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void complete(String taskId, Map<String, Object> variables, Map<String, Object> transientVariables) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void complete(String taskId, Map<String, Object> variables, boolean localScope) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void delegateTask(String taskId, String userId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void resolveTask(String taskId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void resolveTask(String taskId, Map<String, Object> variables) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void resolveTask(String taskId, Map<String, Object> variables, Map<String, Object> transientVariables) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setPriority(String taskId, int priority) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setDueDate(String taskId, Date dueDate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TaskQuery createTaskQuery() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public NativeTaskQuery createNativeTaskQuery() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<String, Object> getVariables(String taskId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<String, Object> getVariablesLocal(String taskId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<String, Object> getVariables(String taskId, Collection<String> variableNames) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<String, Object> getVariablesLocal(String taskId, Collection<String> variableNames) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Object getVariable(String taskId, String variableName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <T> T getVariable(String taskId, String variableName, Class<T> variableClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasVariable(String taskId, String variableName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Object getVariableLocal(String taskId, String variableName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <T> T getVariableLocal(String taskId, String variableName, Class<T> variableClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<VariableInstance> getVariableInstancesLocalByTaskIds(Set<String> taskIds) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasVariableLocal(String taskId, String variableName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setVariable(String taskId, String variableName, Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setVariableLocal(String taskId, String variableName, Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setVariables(String taskId, Map<String, ? extends Object> variables) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setVariablesLocal(String taskId, Map<String, ? extends Object> variables) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void removeVariable(String taskId, String variableName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void removeVariableLocal(String taskId, String variableName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void removeVariables(String taskId, Collection<String> variableNames) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void removeVariablesLocal(String taskId, Collection<String> variableNames) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Comment addComment(String taskId, String processInstance, String message) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Comment addComment(String taskId, String processInstance, String type, String message) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Comment getComment(String commentId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Event getEvent(String eventId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<Comment> getTaskComments(String taskId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<Comment> getTaskComments(String taskId, String type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<Comment> getCommentsByType(String type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<Event> getTaskEvents(String taskId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<Comment> getProcessInstanceComments(String processInstanceId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<Comment> getProcessInstanceComments(String processInstanceId, String type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Attachment createAttachment(String attachmentType, String taskId, String processInstanceId, String attachmentName, String attachmentDescription, InputStream content) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Attachment createAttachment(String attachmentType, String taskId, String processInstanceId, String attachmentName, String attachmentDescription, String url) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public InputStream getAttachmentContent(String attachmentId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void deleteAttachment(String attachmentId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void deleteComments(String taskId, String processInstanceId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void deleteComment(String commentId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Attachment getAttachment(String attachmentId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public List<Attachment> getTaskAttachments(String taskId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public List<Attachment> getProcessInstanceAttachments(String processInstanceId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void saveAttachment(Attachment attachment) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<Task> getSubTasks(String parentTaskId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public VariableInstance getVariableInstance(String taskId, String variableName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public VariableInstance getVariableInstanceLocal(String taskId, String variableName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Map<String, VariableInstance> getVariableInstances(String taskId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Map<String, VariableInstance> getVariableInstances(String taskId, Collection<String> variableNames) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Map<String, VariableInstance> getVariableInstancesLocal(String taskId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Map<String, VariableInstance> getVariableInstancesLocal(String taskId, Collection<String> variableNames) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Map<String, DataObject> getDataObjects(String taskId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Map<String, DataObject> getDataObjects(String taskId, String locale, boolean withLocalizationFallback) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Map<String, DataObject> getDataObjects(String taskId, Collection<String> dataObjectNames) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Map<String, DataObject> getDataObjects(String taskId, Collection<String> dataObjectNames, String locale, boolean withLocalizationFallback) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DataObject getDataObject(String taskId, String dataObject) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DataObject getDataObject(String taskId, String dataObjectName, String locale, boolean withLocalizationFallback) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
