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

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import org.activiti.api.task.model.payloads.CreateTaskPayload;

public class CreateTaskPayloadBuilder {

    private String name;

    private String description;

    private Date dueDate;

    private int priority;

    private String assignee;

    private List<String> candidateGroups = new ArrayList<>();

    private List<String> candidateUsers = new ArrayList<>();

    private String parentTaskId;

    private String formKey;

    public CreateTaskPayloadBuilder withName(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CreateTaskPayloadBuilder withDescription(String description) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CreateTaskPayloadBuilder withDueDate(Date dueDate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CreateTaskPayloadBuilder withPriority(int priority) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CreateTaskPayloadBuilder withAssignee(String assignee) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CreateTaskPayloadBuilder withParentTaskId(String parentTaskId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CreateTaskPayloadBuilder withFormKey(String formKey) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CreateTaskPayloadBuilder withCandidateGroups(List<String> candidateGroups) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CreateTaskPayloadBuilder withCandidateGroup(String candidateGroups) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CreateTaskPayloadBuilder withCandidateUsers(List<String> candidateUsers) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CreateTaskPayloadBuilder withCandidateUsers(String candidateUsers) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CreateTaskPayload build() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
