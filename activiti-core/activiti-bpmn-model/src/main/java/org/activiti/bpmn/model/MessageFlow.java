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

public class MessageFlow extends BaseElement {

    protected String name;

    protected String sourceRef;

    protected String targetRef;

    protected String messageRef;

    public MessageFlow() {
    }

    public MessageFlow(String sourceRef, String targetRef) {
        this.sourceRef = sourceRef;
        this.targetRef = targetRef;
    }

    public String getName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setName(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getSourceRef() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setSourceRef(String sourceRef) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getTargetRef() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setTargetRef(String targetRef) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getMessageRef() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setMessageRef(String messageRef) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public MessageFlow clone() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setValues(MessageFlow otherFlow) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
