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

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public abstract class Event extends FlowNode {

    protected List<EventDefinition> eventDefinitions = new ArrayList<>();

    public List<EventDefinition> getEventDefinitions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setEventDefinitions(List<EventDefinition> eventDefinitions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addEventDefinition(EventDefinition eventDefinition) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setValues(Event otherEvent) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isLinkEvent() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Optional<ErrorEventDefinition> getErrorEventDefinition() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
