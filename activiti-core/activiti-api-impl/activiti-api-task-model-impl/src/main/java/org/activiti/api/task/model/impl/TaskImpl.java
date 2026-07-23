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
package org.activiti.api.task.model.impl;

import java.util.Date;
import java.util.List;
import java.util.Objects;
import org.activiti.api.runtime.model.impl.ApplicationElementImpl;
import org.activiti.api.task.model.Task;

public class TaskImpl extends ApplicationElementImpl implements Task {

    private String id;

    private String name;

    private Task.TaskStatus status;

    private String owner;

    private String assignee;

    private String description;

    private Date createdDate;

    private Date claimedDate;

    private Date dueDate;

    private int priority;

    private String processDefinitionId;

    private String processInstanceId;

    private String taskProcessRootProcessInstanceId;

    private String parentTaskId;

    private String formKey;

    private Date completedDate;

    private Long duration;

    private Integer processDefinitionVersion;

    private String businessKey;

    private String taskDefinitionKey;

    private List<String> candidateUsers;

    private List<String> candidateGroups;

    private String completedBy;

    public TaskImpl() {
    }

    public TaskImpl(String id, String name, Task.TaskStatus status) {
        this.id = id;
        this.name = name;
        this.status = status;
    }

    public void setId(String id) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getOwner() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setOwner(String owner) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getAssignee() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setAssignee(String assignee) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<String> getCandidateUsers() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setCandidateUsers(List<String> candidateUsers) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<String> getCandidateGroups() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setCandidateGroups(List<String> candidateGroups) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setName(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getDescription() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setDescription(String description) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Date getCreatedDate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setCreatedDate(Date createdDate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Date getClaimedDate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setClaimedDate(Date claimedDate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Date getDueDate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setDueDate(Date dueDate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getPriority() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setPriority(int priority) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getProcessDefinitionId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setProcessDefinitionId(String processDefinitionId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getProcessInstanceId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setProcessInstanceId(String processInstanceId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getTaskProcessRootProcessInstanceId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setTaskProcessRootProcessInstanceId(String taskProcessRootProcessInstanceId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public TaskStatus getStatus() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getParentTaskId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setParentTaskId(String parentTaskId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setStatus(TaskStatus status) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getFormKey() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setFormKey(String formKey) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Date getCompletedDate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setCompletedDate(Date completedDate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Long getDuration() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setDuration(Long duration) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Integer getProcessDefinitionVersion() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setProcessDefinitionVersion(Integer processDefinitionVersion) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getBusinessKey() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isStandalone() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setBusinessKey(String businessKey) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getTaskDefinitionKey() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setTaskDefinitionKey(String taskDefinitionKey) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getCompletedBy() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setCompletedBy(String completedBy) {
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
