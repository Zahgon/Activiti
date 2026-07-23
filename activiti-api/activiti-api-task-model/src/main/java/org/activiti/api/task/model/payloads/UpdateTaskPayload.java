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
package org.activiti.api.task.model.payloads;

import java.util.Date;
import java.util.UUID;
import org.activiti.api.model.shared.Payload;

public class UpdateTaskPayload implements Payload {

    private String id;

    private String taskId;

    private String name;

    private String description;

    private Date dueDate;

    private Integer priority;

    private String assignee;

    private String parentTaskId;

    private String formKey;

    public UpdateTaskPayload() {
        this.id = UUID.randomUUID().toString();
    }

    public UpdateTaskPayload(String taskId, String name, String description, Date dueDate, Integer priority, String assignee, String parentTaskId, String formKey) {
        this();
        this.taskId = taskId;
        this.name = name;
        this.description = description;
        this.dueDate = dueDate;
        this.priority = priority;
        this.assignee = assignee;
        this.parentTaskId = parentTaskId;
        this.formKey = formKey;
    }

    @Override
    public String getId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getTaskId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setTaskId(String taskId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setName(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getDescription() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setDescription(String description) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Date getDueDate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setDueDate(Date dueDate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Integer getPriority() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setPriority(Integer priority) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getAssignee() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setAssignee(String assignee) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getParentTaskId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setParentTaskId(String parentTaskId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getFormKey() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setFormKey(String formKey) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
