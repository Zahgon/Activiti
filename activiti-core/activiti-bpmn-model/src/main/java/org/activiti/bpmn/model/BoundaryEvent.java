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
package org.activiti.bpmn.model;

import com.fasterxml.jackson.annotation.JsonIgnore;

public class BoundaryEvent extends Event {

    @JsonIgnore
    protected Activity attachedToRef;

    protected String attachedToRefId;

    protected boolean cancelActivity = true;

    public Activity getAttachedToRef() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setAttachedToRef(Activity attachedToRef) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getAttachedToRefId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setAttachedToRefId(String attachedToRefId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isCancelActivity() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setCancelActivity(boolean cancelActivity) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasErrorEventDefinition() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public BoundaryEvent clone() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setValues(BoundaryEvent otherEvent) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
