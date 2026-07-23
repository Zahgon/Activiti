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

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import org.activiti.engine.delegate.event.ActivitiEventType;
import org.activiti.engine.delegate.event.impl.ActivitiEventBuilder;
import org.activiti.engine.impl.cfg.ProcessEngineConfigurationImpl;
import org.activiti.engine.impl.persistence.CountingExecutionEntity;
import org.activiti.engine.impl.persistence.entity.data.DataManager;
import org.activiti.engine.impl.persistence.entity.data.IdentityLinkDataManager;
import org.activiti.engine.task.IdentityLinkType;

/**
 */
public class IdentityLinkEntityManagerImpl extends AbstractEntityManager<IdentityLinkEntity> implements IdentityLinkEntityManager {

    protected IdentityLinkDataManager identityLinkDataManager;

    public IdentityLinkEntityManagerImpl(ProcessEngineConfigurationImpl processEngineConfiguration, IdentityLinkDataManager identityLinkDataManager) {
        super(processEngineConfiguration);
        this.identityLinkDataManager = identityLinkDataManager;
    }

    @Override
    protected DataManager<IdentityLinkEntity> getDataManager() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void insert(IdentityLinkEntity entity, boolean fireCreateEvent) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void deleteIdentityLink(IdentityLinkEntity identityLink, boolean cascadeHistory) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<IdentityLinkEntity> findIdentityLinksByTaskId(String taskId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<IdentityLinkEntity> findIdentityLinksByProcessInstanceId(String processInstanceId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<IdentityLinkEntity> findIdentityLinksByProcessDefinitionId(String processDefinitionId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<IdentityLinkEntity> findIdentityLinkByTaskUserGroupAndType(String taskId, String userId, String groupId, String type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<IdentityLinkEntity> findIdentityLinkByProcessInstanceUserGroupAndType(String processInstanceId, String userId, String groupId, String type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<IdentityLinkEntity> findIdentityLinkByProcessDefinitionUserAndGroup(String processDefinitionId, String userId, String groupId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public IdentityLinkEntity addIdentityLink(ExecutionEntity executionEntity, String userId, String groupId, String type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public IdentityLinkEntity addIdentityLink(ExecutionEntity executionEntity, String userId, String groupId, String type, byte[] details) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public IdentityLinkEntity addIdentityLink(TaskEntity taskEntity, String userId, String groupId, String type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public IdentityLinkEntity addIdentityLink(TaskEntity taskEntity, String userId, String groupId, String type, byte[] details) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public IdentityLinkEntity addIdentityLink(ProcessDefinitionEntity processDefinitionEntity, String userId, String groupId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public IdentityLinkEntity involveUser(ExecutionEntity executionEntity, String userId, String type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void addCandidateUser(TaskEntity taskEntity, String userId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void addCandidateUsers(TaskEntity taskEntity, Collection<String> candidateUsers) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void addCandidateGroup(TaskEntity taskEntity, String groupId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void addCandidateGroups(TaskEntity taskEntity, Collection<String> candidateGroups) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void addGroupIdentityLink(TaskEntity taskEntity, String groupId, String identityLinkType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void addUserIdentityLink(TaskEntity taskEntity, String userId, String identityLinkType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void addUserIdentityLink(TaskEntity taskEntity, String userId, String identityLinkType, byte[] details) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void deleteIdentityLink(ExecutionEntity executionEntity, String userId, String groupId, String type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void deleteIdentityLink(TaskEntity taskEntity, String userId, String groupId, String type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void deleteIdentityLink(ProcessDefinitionEntity processDefinitionEntity, String userId, String groupId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void deleteIdentityLinksByTaskId(String taskId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void deleteIdentityLinksByProcDef(String processDefId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public IdentityLinkDataManager getIdentityLinkDataManager() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setIdentityLinkDataManager(IdentityLinkDataManager identityLinkDataManager) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
