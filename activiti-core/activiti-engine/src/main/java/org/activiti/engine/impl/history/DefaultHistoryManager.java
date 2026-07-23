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
package org.activiti.engine.impl.history;

import java.util.Date;
import java.util.List;
import org.activiti.bpmn.model.FlowElement;
import org.activiti.bpmn.model.FlowNode;
import org.activiti.bpmn.model.SequenceFlow;
import org.activiti.engine.delegate.event.ActivitiEventDispatcher;
import org.activiti.engine.delegate.event.ActivitiEventType;
import org.activiti.engine.delegate.event.impl.ActivitiEventBuilder;
import org.activiti.engine.impl.cfg.IdGenerator;
import org.activiti.engine.impl.cfg.ProcessEngineConfigurationImpl;
import org.activiti.engine.impl.identity.Authentication;
import org.activiti.engine.impl.persistence.AbstractManager;
import org.activiti.engine.impl.persistence.cache.EntityCache;
import org.activiti.engine.impl.persistence.entity.CommentEntity;
import org.activiti.engine.impl.persistence.entity.ExecutionEntity;
import org.activiti.engine.impl.persistence.entity.HistoricActivityInstanceEntity;
import org.activiti.engine.impl.persistence.entity.HistoricDetailVariableInstanceUpdateEntity;
import org.activiti.engine.impl.persistence.entity.HistoricIdentityLinkEntity;
import org.activiti.engine.impl.persistence.entity.HistoricProcessInstanceEntity;
import org.activiti.engine.impl.persistence.entity.HistoricTaskInstanceEntity;
import org.activiti.engine.impl.persistence.entity.HistoricVariableInstanceEntity;
import org.activiti.engine.impl.persistence.entity.IdentityLinkEntity;
import org.activiti.engine.impl.persistence.entity.TaskEntity;
import org.activiti.engine.impl.persistence.entity.VariableInstanceEntity;
import org.activiti.engine.task.Event;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Manager class that centralises recording of all history-related operations that are originated from inside the engine.
 */
public class DefaultHistoryManager extends AbstractManager implements HistoryManager {

    private static Logger log = LoggerFactory.getLogger(DefaultHistoryManager.class.getName());

    private HistoryLevel historyLevel;

    public DefaultHistoryManager(ProcessEngineConfigurationImpl processEngineConfiguration, HistoryLevel historyLevel) {
        super(processEngineConfiguration);
        this.historyLevel = historyLevel;
    }

    /*
     * (non-Javadoc)
     *
     * @see org.activiti.engine.impl.history.HistoryManagerInterface# isHistoryLevelAtLeast(org.activiti.engine.impl.history.HistoryLevel)
     */
    @Override
    public boolean isHistoryLevelAtLeast(HistoryLevel level) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /*
     * (non-Javadoc)
     *
     * @see org.activiti.engine.impl.history.HistoryManagerInterface#isHistoryEnabled ()
     */
    @Override
    public boolean isHistoryEnabled() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // Process related history
    /*
     * (non-Javadoc)
     *
     * @see org.activiti.engine.impl.history.HistoryManagerInterface# recordProcessInstanceEnd(java.lang.String, java.lang.String, java.lang.String)
     */
    @Override
    public void recordProcessInstanceEnd(String processInstanceId, String deleteReason, String activityId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void recordProcessInstanceNameChange(String processInstanceId, String newName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /*
     * (non-Javadoc)
     *
     * @see org.activiti.engine.impl.history.HistoryManagerInterface# recordProcessInstanceStart (org.activiti.engine.impl.persistence.entity.ExecutionEntity)
     */
    @Override
    public void recordProcessInstanceStart(ExecutionEntity processInstance, FlowElement startElement) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /*
     * (non-Javadoc)
     *
     * @see org.activiti.engine.impl.history.HistoryManagerInterface# recordSubProcessInstanceStart (org.activiti.engine.impl.persistence.entity.ExecutionEntity,
     * org.activiti.engine.impl.persistence.entity.ExecutionEntity)
     */
    @Override
    public void recordSubProcessInstanceStart(ExecutionEntity parentExecution, ExecutionEntity subProcessInstance, FlowElement initialElement) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // Activity related history
    /*
     * (non-Javadoc)
     *
     * @see org.activiti.engine.impl.history.HistoryManagerInterface#recordActivityStart (org.activiti.engine.impl.persistence.entity.ExecutionEntity)
     */
    @Override
    public void recordActivityStart(ExecutionEntity executionEntity) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /*
     * (non-Javadoc)
     *
     * @see org.activiti.engine.impl.history.HistoryManagerInterface#recordActivityEnd (org.activiti.engine.impl.persistence.entity.ExecutionEntity)
     */
    @Override
    public void recordActivityEnd(ExecutionEntity executionEntity, String deleteReason) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public HistoricActivityInstanceEntity findActivityInstance(ExecutionEntity execution, boolean createOnNotFound, boolean endTimeMustBeNull) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricActivityInstanceEntity findActivityInstance(ExecutionEntity execution, String activityId, boolean createOnNotFound, boolean endTimeMustBeNull) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected HistoricActivityInstanceEntity getHistoricActivityInstanceFromCache(String executionId, String activityId, boolean endTimeMustBeNull) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected HistoricActivityInstanceEntity createHistoricActivityInstanceEntity(ExecutionEntity execution) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /*
     * (non-Javadoc)
     *
     * @see org.activiti.engine.impl.history.HistoryManagerInterface# recordProcessDefinitionChange(java.lang.String, java.lang.String)
     */
    @Override
    public void recordProcessDefinitionChange(String processInstanceId, String processDefinitionId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // Task related history
    /*
     * (non-Javadoc)
     *
     * @see org.activiti.engine.impl.history.HistoryManagerInterface#recordTaskCreated (org.activiti.engine.impl.persistence.entity.TaskEntity,
     * org.activiti.engine.impl.persistence.entity.ExecutionEntity)
     */
    @Override
    public void recordTaskCreated(TaskEntity task, ExecutionEntity execution) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /*
     * (non-Javadoc)
     *
     * @see org.activiti.engine.impl.history.HistoryManagerInterface#recordTaskAssignment (org.activiti.engine.impl.persistence.entity.TaskEntity)
     */
    @Override
    public void recordTaskAssignment(TaskEntity task) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /*
     * (non-Javadoc)
     *
     * @see org.activiti.engine.impl.history.HistoryManagerInterface#recordTaskClaim (org.activiti.engine.impl.persistence.entity.TaskEntity)
     */
    @Override
    public void recordTaskClaim(TaskEntity task) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /*
     * (non-Javadoc)
     *
     * @see org.activiti.engine.impl.history.HistoryManagerInterface#recordTaskId (org.activiti.engine.impl.persistence.entity.TaskEntity)
     */
    @Override
    public void recordTaskId(TaskEntity task) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /*
     * (non-Javadoc)
     *
     * @see org.activiti.engine.impl.history.HistoryManagerInterface#recordTaskEnd (java.lang.String, java.lang.String)
     */
    @Override
    public void recordTaskEnd(String taskId, String deleteReason) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /*
     * (non-Javadoc)
     *
     * @see org.activiti.engine.impl.history.HistoryManagerInterface# recordTaskAssigneeChange(java.lang.String, java.lang.String)
     */
    @Override
    public void recordTaskAssigneeChange(String taskId, String assignee) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /*
     * (non-Javadoc)
     *
     * @see org.activiti.engine.impl.history.HistoryManagerInterface# recordTaskOwnerChange(java.lang.String, java.lang.String)
     */
    @Override
    public void recordTaskOwnerChange(String taskId, String owner) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /*
     * (non-Javadoc)
     *
     * @see org.activiti.engine.impl.history.HistoryManagerInterface#recordTaskNameChange (java.lang.String, java.lang.String)
     */
    @Override
    public void recordTaskNameChange(String taskId, String taskName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /*
     * (non-Javadoc)
     *
     * @see org.activiti.engine.impl.history.HistoryManagerInterface# recordTaskDescriptionChange(java.lang.String, java.lang.String)
     */
    @Override
    public void recordTaskDescriptionChange(String taskId, String description) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /*
     * (non-Javadoc)
     *
     * @see org.activiti.engine.impl.history.HistoryManagerInterface# recordTaskDueDateChange(java.lang.String, java.util.Date)
     */
    @Override
    public void recordTaskDueDateChange(String taskId, Date dueDate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /*
     * (non-Javadoc)
     *
     * @see org.activiti.engine.impl.history.HistoryManagerInterface# recordTaskPriorityChange(java.lang.String, int)
     */
    @Override
    public void recordTaskPriorityChange(String taskId, int priority) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /*
     * (non-Javadoc)
     *
     * @see org.activiti.engine.impl.history.HistoryManagerInterface# recordTaskCategoryChange(java.lang.String, java.lang.String)
     */
    @Override
    public void recordTaskCategoryChange(String taskId, String category) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void recordTaskFormKeyChange(String taskId, String formKey) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /*
     * (non-Javadoc)
     *
     * @see org.activiti.engine.impl.history.HistoryManagerInterface# recordTaskParentTaskIdChange(java.lang.String, java.lang.String)
     */
    @Override
    public void recordTaskParentTaskIdChange(String taskId, String parentTaskId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /*
     * (non-Javadoc)
     *
     * @see org.activiti.engine.impl.history.HistoryManagerInterface# recordTaskExecutionIdChange(java.lang.String, java.lang.String)
     */
    @Override
    public void recordTaskExecutionIdChange(String taskId, String executionId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /*
     * (non-Javadoc)
     *
     * @see org.activiti.engine.impl.history.HistoryManagerInterface# recordTaskDefinitionKeyChange (org.activiti.engine.impl.persistence.entity.TaskEntity, java.lang.String)
     */
    @Override
    public void recordTaskDefinitionKeyChange(String taskId, String taskDefinitionKey) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /* (non-Javadoc)
     * @see org.activiti.engine.impl.history.HistoryManagerInterface#recordTaskProcessDefinitionChange(java.lang.String, java.lang.String)
     */
    @Override
    public void recordTaskProcessDefinitionChange(String taskId, String processDefinitionId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // Variables related history
    /*
     * (non-Javadoc)
     *
     * @see org.activiti.engine.impl.history.HistoryManagerInterface#recordVariableCreate (org.activiti.engine.impl.persistence.entity.VariableInstanceEntity)
     */
    @Override
    public void recordVariableCreate(VariableInstanceEntity variable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /*
     * (non-Javadoc)
     *
     * @see org.activiti.engine.impl.history.HistoryManagerInterface# recordHistoricDetailVariableCreate (org.activiti.engine.impl.persistence.entity.VariableInstanceEntity,
     * org.activiti.engine.impl.persistence.entity.ExecutionEntity, boolean)
     */
    @Override
    public void recordHistoricDetailVariableCreate(VariableInstanceEntity variable, ExecutionEntity sourceActivityExecution, boolean useActivityId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /*
     * (non-Javadoc)
     *
     * @see org.activiti.engine.impl.history.HistoryManagerInterface#recordVariableUpdate (org.activiti.engine.impl.persistence.entity.VariableInstanceEntity)
     */
    @Override
    public void recordVariableUpdate(VariableInstanceEntity variable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // Comment related history
    /*
     * (non-Javadoc)
     *
     * @see org.activiti.engine.impl.history.HistoryManagerInterface# createIdentityLinkComment(java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean)
     */
    @Override
    public void createIdentityLinkComment(String taskId, String userId, String groupId, String type, boolean create) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void createUserIdentityLinkComment(String taskId, String userId, String type, boolean create) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void createGroupIdentityLinkComment(String taskId, String groupId, String type, boolean create) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void createUserIdentityLinkComment(String taskId, String userId, String type, boolean create, boolean forceNullUserId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /*
     * (non-Javadoc)
     *
     * @see org.activiti.engine.impl.history.HistoryManagerInterface# createIdentityLinkComment(java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, boolean)
     */
    @Override
    public void createIdentityLinkComment(String taskId, String userId, String groupId, String type, boolean create, boolean forceNullUserId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void createProcessInstanceIdentityLinkComment(String processInstanceId, String userId, String groupId, String type, boolean create) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void createProcessInstanceIdentityLinkComment(String processInstanceId, String userId, String groupId, String type, boolean create, boolean forceNullUserId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /*
     * (non-Javadoc)
     *
     * @see org.activiti.engine.impl.history.HistoryManagerInterface# createAttachmentComment(java.lang.String, java.lang.String, java.lang.String, boolean)
     */
    @Override
    public void createAttachmentComment(String taskId, String processInstanceId, String attachmentName, boolean create) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // Identity link related history
    /*
     * (non-Javadoc)
     *
     * @see org.activiti.engine.impl.history.HistoryManagerInterface# recordIdentityLinkCreated (org.activiti.engine.impl.persistence.entity.IdentityLinkEntity)
     */
    @Override
    public void recordIdentityLinkCreated(IdentityLinkEntity identityLink) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /*
     * (non-Javadoc)
     *
     * @see org.activiti.engine.impl.history.HistoryManagerInterface# deleteHistoricIdentityLink(java.lang.String)
     */
    @Override
    public void deleteHistoricIdentityLink(String id) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /*
     * (non-Javadoc)
     *
     * @see org.activiti.engine.impl.history.HistoryManagerInterface# updateProcessBusinessKeyInHistory (org.activiti.engine.impl.persistence.entity.ExecutionEntity)
     */
    @Override
    public void updateProcessBusinessKeyInHistory(ExecutionEntity processInstance) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void recordVariableRemoved(VariableInstanceEntity variable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected String parseActivityType(FlowElement element) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected EntityCache getEntityCache() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoryLevel getHistoryLevel() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setHistoryLevel(HistoryLevel historyLevel) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
