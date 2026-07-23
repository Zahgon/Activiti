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
import org.apache.commons.collections4.CollectionUtils;

public abstract class FlowNode extends FlowElement {

    protected boolean asynchronous;

    protected boolean notExclusive;

    protected List<SequenceFlow> incomingFlows = new ArrayList<SequenceFlow>();

    protected List<SequenceFlow> outgoingFlows = new ArrayList<SequenceFlow>();

    @JsonIgnore
    protected Object behavior;

    public FlowNode() {
    }

    public boolean isAsynchronous() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setAsynchronous(boolean asynchronous) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isExclusive() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setExclusive(boolean exclusive) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isNotExclusive() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setNotExclusive(boolean notExclusive) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Object getBehavior() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setBehavior(Object behavior) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<SequenceFlow> getIncomingFlows() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setIncomingFlows(List<SequenceFlow> incomingFlows) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<SequenceFlow> getOutgoingFlows() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setOutgoingFlows(List<SequenceFlow> outgoingFlows) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setValues(FlowNode otherNode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasIncomingFlows() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasOutgoingFlows() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isLinkCatchEvent() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isLinkThrowEvent() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isInitialFlowNode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
