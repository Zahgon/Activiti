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

import java.util.Date;

/**
 * An event log entry can only be inserted (and maybe deleted).
 */
public class EventLogEntryEntityImpl extends AbstractEntityNoRevision implements EventLogEntryEntity {

    // cant use id here, it would clash with entity
    protected long logNumber;

    protected String type;

    protected String processDefinitionId;

    protected String processInstanceId;

    protected String executionId;

    protected String taskId;

    protected Date timeStamp;

    protected String userId;

    protected byte[] data;

    protected String lockOwner;

    protected String lockTime;

    protected int isProcessed;

    public EventLogEntryEntityImpl() {
    }

    @Override
    public Object getPersistentState() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getLogNumber() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setLogNumber(long logNumber) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setType(String type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getProcessDefinitionId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setProcessDefinitionId(String processDefinitionId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getProcessInstanceId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setProcessInstanceId(String processInstanceId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getExecutionId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setExecutionId(String executionId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getTaskId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setTaskId(String taskId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Date getTimeStamp() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setTimeStamp(Date timeStamp) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getUserId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setUserId(String userId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public byte[] getData() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setData(byte[] data) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getLockOwner() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setLockOwner(String lockOwner) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getLockTime() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setLockTime(String lockTime) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getProcessed() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setProcessed(int isProcessed) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
