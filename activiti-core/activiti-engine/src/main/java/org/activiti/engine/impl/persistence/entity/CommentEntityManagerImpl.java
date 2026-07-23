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
import org.activiti.engine.ActivitiException;
import org.activiti.engine.api.internal.Internal;
import org.activiti.engine.delegate.event.ActivitiEventType;
import org.activiti.engine.delegate.event.impl.ActivitiEventBuilder;
import org.activiti.engine.impl.cfg.ProcessEngineConfigurationImpl;
import org.activiti.engine.impl.persistence.entity.data.CommentDataManager;
import org.activiti.engine.impl.persistence.entity.data.DataManager;
import org.activiti.engine.task.Comment;
import org.activiti.engine.task.Event;

/**
 */
@Internal
@Deprecated
public class CommentEntityManagerImpl extends AbstractEntityManager<CommentEntity> implements CommentEntityManager {

    protected CommentDataManager commentDataManager;

    public CommentEntityManagerImpl(ProcessEngineConfigurationImpl processEngineConfiguration, CommentDataManager commentDataManager) {
        super(processEngineConfiguration);
        this.commentDataManager = commentDataManager;
    }

    @Override
    protected DataManager<CommentEntity> getDataManager() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void insert(CommentEntity commentEntity) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<Comment> findCommentsByTaskId(String taskId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<Comment> findCommentsByTaskIdAndType(String taskId, String type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<Comment> findCommentsByType(String type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<Event> findEventsByTaskId(String taskId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<Event> findEventsByProcessInstanceId(String processInstanceId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void deleteCommentsByTaskId(String taskId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void deleteCommentsByProcessInstanceId(String processInstanceId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<Comment> findCommentsByProcessInstanceId(String processInstanceId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<Comment> findCommentsByProcessInstanceId(String processInstanceId, String type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Comment findComment(String commentId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Event findEvent(String commentId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void delete(CommentEntity commentEntity) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void checkHistoryEnabled() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CommentDataManager getCommentDataManager() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setCommentDataManager(CommentDataManager commentDataManager) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
