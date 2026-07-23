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
import java.util.Date;
import org.activiti.engine.impl.context.Context;

/**
 */
public abstract class HistoricScopeInstanceEntityImpl extends AbstractEntityNoRevision implements HistoricScopeInstanceEntity, Serializable {

    private static final long serialVersionUID = 1L;

    protected String processInstanceId;

    protected String processDefinitionId;

    protected Date startTime;

    protected Date endTime;

    protected Long durationInMillis;

    protected String deleteReason;

    public void markEnded(String deleteReason) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // getters and setters ////////////////////////////////////////////////////////
    public String getProcessInstanceId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getProcessDefinitionId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Date getStartTime() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Date getEndTime() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Long getDurationInMillis() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setProcessInstanceId(String processInstanceId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setProcessDefinitionId(String processDefinitionId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setStartTime(Date startTime) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setEndTime(Date endTime) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setDurationInMillis(Long durationInMillis) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getDeleteReason() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setDeleteReason(String deleteReason) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
