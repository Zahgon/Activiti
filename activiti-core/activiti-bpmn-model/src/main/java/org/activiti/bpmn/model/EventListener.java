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

/**
 * Element for defining an event listener to hook in to the global event-mechanism.
 */
public class EventListener extends BaseElement {

    protected String events;

    protected String implementationType;

    protected String implementation;

    protected String entityType;

    public String getEvents() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setEvents(String events) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getImplementationType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setImplementationType(String implementationType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getImplementation() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setImplementation(String implementation) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setEntityType(String entityType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getEntityType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public EventListener clone() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setValues(EventListener otherListener) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
