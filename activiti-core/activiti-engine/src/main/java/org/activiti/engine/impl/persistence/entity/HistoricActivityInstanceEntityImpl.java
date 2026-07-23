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
import java.util.HashMap;
import java.util.Map;
import org.activiti.engine.ProcessEngineConfiguration;

/**
 */
public class HistoricActivityInstanceEntityImpl extends HistoricScopeInstanceEntityImpl implements HistoricActivityInstanceEntity {

    private static final long serialVersionUID = 1L;

    protected String activityId;

    protected String activityName;

    protected String activityType;

    protected String executionId;

    protected String assignee;

    protected String taskId;

    protected String calledProcessInstanceId;

    protected String tenantId = ProcessEngineConfiguration.NO_TENANT_ID;

    public HistoricActivityInstanceEntityImpl() {
    }

    public Object getPersistentState() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // getters and setters //////////////////////////////////////////////////////
    public String getActivityId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setActivityId(String activityId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getActivityName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setActivityName(String activityName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getActivityType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setActivityType(String activityType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getExecutionId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setExecutionId(String executionId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getAssignee() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setAssignee(String assignee) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getTaskId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setTaskId(String taskId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getCalledProcessInstanceId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setCalledProcessInstanceId(String calledProcessInstanceId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getTenantId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setTenantId(String tenantId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Date getTime() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // common methods //////////////////////////////////////////////////////////
    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
