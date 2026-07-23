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

import java.util.UUID;
import org.activiti.api.model.shared.Payload;

public class DeleteTaskPayload implements Payload {

    private String id;

    private String taskId;

    private String reason;

    public DeleteTaskPayload() {
        this.id = UUID.randomUUID().toString();
    }

    public DeleteTaskPayload(String taskId, String reason) {
        this();
        this.taskId = taskId;
        this.reason = reason;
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

    public String getReason() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasReason() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setReason(String reason) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
