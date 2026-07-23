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
import java.util.ArrayList;
import java.util.List;

public abstract class FlowElement extends BaseElement implements HasExecutionListeners, AcceptUpdates {

    protected String name;

    protected String documentation;

    protected List<ActivitiListener> executionListeners = new ArrayList<ActivitiListener>();

    protected FlowElementsContainer parentContainer;

    public String getName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setName(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getDocumentation() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setDocumentation(String documentation) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<ActivitiListener> getExecutionListeners() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setExecutionListeners(List<ActivitiListener> executionListeners) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @JsonIgnore
    public FlowElementsContainer getParentContainer() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @JsonIgnore
    public SubProcess getSubProcess() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setParentContainer(FlowElementsContainer parentContainer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public abstract FlowElement clone();

    public void setValues(FlowElement otherElement) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
