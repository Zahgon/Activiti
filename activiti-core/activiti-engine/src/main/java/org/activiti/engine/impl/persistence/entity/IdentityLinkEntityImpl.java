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

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import org.activiti.engine.ActivitiException;
import org.activiti.engine.impl.context.Context;
import org.activiti.engine.impl.db.BulkDeleteable;

/**
 */
public class IdentityLinkEntityImpl extends AbstractEntityNoRevision implements IdentityLinkEntity, Serializable, BulkDeleteable {

    private static final long serialVersionUID = 1L;

    protected String type;

    protected String userId;

    protected String groupId;

    protected String taskId;

    protected String processInstanceId;

    protected String processDefId;

    protected TaskEntity task;

    protected ExecutionEntity processInstance;

    protected ProcessDefinitionEntity processDef;

    protected byte[] details;

    public IdentityLinkEntityImpl() {
    }

    public Object getPersistentState() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isUser() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isGroup() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setType(String type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getUserId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setUserId(String userId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getGroupId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setGroupId(String groupId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getTaskId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setTaskId(String taskId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getProcessInstanceId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setProcessInstanceId(String processInstanceId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getProcessDefId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setProcessDefId(String processDefId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TaskEntity getTask() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setTask(TaskEntity task) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ExecutionEntity getProcessInstance() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setProcessInstance(ExecutionEntity processInstance) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessDefinitionEntity getProcessDef() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setProcessDef(ProcessDefinitionEntity processDef) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getProcessDefinitionId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setDetails(byte[] details) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public byte[] getDetails() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
