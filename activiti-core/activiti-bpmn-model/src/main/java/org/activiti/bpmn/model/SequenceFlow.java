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

public class SequenceFlow extends FlowElement {

    protected String conditionExpression;

    protected String sourceRef;

    protected String targetRef;

    protected String skipExpression;

    // Actual flow elements that match the source and target ref
    // Set during process definition parsing
    @JsonIgnore
    protected FlowElement sourceFlowElement;

    @JsonIgnore
    protected FlowElement targetFlowElement;

    /**
     * Graphical information: a list of waypoints: x1, y1, x2, y2, x3, y3, ..
     *
     * Added during parsing of a process definition.
     */
    protected List<Integer> waypoints = new ArrayList<Integer>();

    public SequenceFlow() {
    }

    public SequenceFlow(String sourceRef, String targetRef) {
        this.sourceRef = sourceRef;
        this.targetRef = targetRef;
    }

    public String getConditionExpression() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setConditionExpression(String conditionExpression) {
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

    public String getSkipExpression() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setSkipExpression(String skipExpression) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public FlowElement getSourceFlowElement() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setSourceFlowElement(FlowElement sourceFlowElement) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public FlowElement getTargetFlowElement() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setTargetFlowElement(FlowElement targetFlowElement) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<Integer> getWaypoints() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setWaypoints(List<Integer> waypoints) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SequenceFlow clone() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setValues(SequenceFlow otherFlow) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
