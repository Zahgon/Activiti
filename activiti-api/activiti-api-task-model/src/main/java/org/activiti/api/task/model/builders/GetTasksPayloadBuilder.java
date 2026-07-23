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
import java.util.List;
import org.activiti.api.task.model.payloads.GetTasksPayload;

public class GetTasksPayloadBuilder {

    private String assignee;

    private List<String> groups;

    private String processInstanceId;

    private String parentTaskId;

    public GetTasksPayloadBuilder withAssignee(String assignee) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public GetTasksPayloadBuilder withGroups(List<String> groups) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public GetTasksPayloadBuilder withProcessInstanceId(String processInstanceId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public GetTasksPayloadBuilder withParentTaskId(String parentTaskId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public GetTasksPayloadBuilder withGroup(String group) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public GetTasksPayload build() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
