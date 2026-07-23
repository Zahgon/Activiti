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
package org.activiti.engine.impl.persistence.entity.integration;

import java.util.Date;
import java.util.HashMap;
import org.activiti.engine.impl.persistence.entity.AbstractEntity;

public class IntegrationContextEntityImpl extends AbstractEntity implements IntegrationContextEntity {

    private String executionId;

    private Date createdDate;

    private String processInstanceId;

    private String processDefinitionId;

    private String flowNodeId;

    @Override
    public String getExecutionId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setExecutionId(String executionId) {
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

    @Override
    public String getFlowNodeId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setFlowNodeId(String flowNodeId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Date getCreatedDate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setCreatedDate(Date createdDate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Object getPersistentState() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
