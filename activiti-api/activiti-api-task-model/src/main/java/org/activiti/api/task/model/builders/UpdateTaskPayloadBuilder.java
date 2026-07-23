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
package org.activiti.api.task.model.builders;

import java.util.Date;
import org.activiti.api.task.model.payloads.UpdateTaskPayload;

public class UpdateTaskPayloadBuilder {

    private String taskId;

    private String name;

    private String description;

    private Date dueDate;

    private Integer priority;

    private String assignee;

    private String parentTaskId;

    private String formKey;

    public UpdateTaskPayloadBuilder withAssignee(String assignee) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public UpdateTaskPayloadBuilder withTaskId(String taskId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public UpdateTaskPayloadBuilder withName(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public UpdateTaskPayloadBuilder withDescription(String description) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public UpdateTaskPayloadBuilder withDueDate(Date dueDate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public UpdateTaskPayloadBuilder withPriority(Integer priority) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public UpdateTaskPayloadBuilder parentTaskId(String parentTaskId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public UpdateTaskPayloadBuilder withFormKey(String formKey) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public UpdateTaskPayload build() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
