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
package org.activiti.api.process.model.payloads;

import java.util.Date;
import java.util.UUID;
import org.activiti.api.model.shared.Payload;

public class TimerPayload implements Payload {

    private String id;

    private Date dueDate;

    private Date endDate;

    private int retries;

    private int maxIterations;

    private String repeat;

    private String exceptionMessage;

    public TimerPayload() {
        this.id = UUID.randomUUID().toString();
    }

    @Override
    public String getId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Date getDuedate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setDuedate(Date dueDate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Date getEndDate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setEndDate(Date endDate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getRetries() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setRetries(int retries) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getMaxIterations() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setMaxIterations(int maxIterations) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getRepeat() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setRepeat(String repeat) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getExceptionMessage() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setExceptionMessage(String exceptionMessage) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean equals(Object obj) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
