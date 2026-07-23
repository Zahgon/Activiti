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

public class RemoveTaskVariablesPayloadBuilder {

    private String taskId;

    private String name;

    private String description;

    private Date dueDate;

    private int priority;

    private String assignee;

    public RemoveTaskVariablesPayloadBuilder withAssignee(String assignee) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public RemoveTaskVariablesPayloadBuilder withTaskId(String taskId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public RemoveTaskVariablesPayloadBuilder withName(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public RemoveTaskVariablesPayloadBuilder withDescription(String description) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public RemoveTaskVariablesPayloadBuilder withDueDate(Date dueDate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public RemoveTaskVariablesPayloadBuilder withPriority(int priority) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public UpdateTaskPayload build() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
