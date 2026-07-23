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
package org.activiti.api.runtime.model.impl;

import java.util.Date;
import java.util.Objects;
import org.activiti.api.process.model.ProcessInstance;

public class ProcessInstanceImpl extends ApplicationElementImpl implements ProcessInstance {

    private String id;

    private String name;

    private String processDefinitionId;

    private String processDefinitionKey;

    private String initiator;

    private Date startDate;

    private Date completedDate;

    private String businessKey;

    private ProcessInstanceStatus status;

    private String parentId;

    private Integer processDefinitionVersion;

    private String processDefinitionName;

    private String rootProcessInstanceId;

    public ProcessInstanceImpl() {
    }

    @Override
    public String getId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Date getStartDate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Date getCompletedDate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getInitiator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getBusinessKey() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ProcessInstanceStatus getStatus() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getProcessDefinitionId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getProcessDefinitionKey() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getParentId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Integer getProcessDefinitionVersion() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getProcessDefinitionName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getRootProcessInstanceId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setId(String id) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setName(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setProcessDefinitionId(String processDefinitionId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setProcessDefinitionKey(String processDefinitionKey) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setInitiator(String initiator) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setStartDate(Date startDate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setCompletedDate(Date completedDate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setBusinessKey(String businessKey) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setStatus(ProcessInstanceStatus status) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setParentId(String parentId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setProcessDefinitionVersion(Integer processDefinitionVersion) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setProcessDefinitionName(String processDefinitionName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setRootProcessInstanceId(String rootProcessInstanceId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean equals(Object o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
