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

public abstract class Activity extends FlowNode {

    protected String defaultFlow;

    protected boolean forCompensation;

    protected MultiInstanceLoopCharacteristics loopCharacteristics;

    protected IOSpecification ioSpecification;

    protected List<DataAssociation> dataInputAssociations = new ArrayList<DataAssociation>();

    protected List<DataAssociation> dataOutputAssociations = new ArrayList<DataAssociation>();

    protected List<BoundaryEvent> boundaryEvents = new ArrayList<BoundaryEvent>();

    protected String failedJobRetryTimeCycleValue;

    protected List<MapExceptionEntry> mapExceptions = new ArrayList<MapExceptionEntry>();

    public String getFailedJobRetryTimeCycleValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setFailedJobRetryTimeCycleValue(String failedJobRetryTimeCycleValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isForCompensation() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setForCompensation(boolean forCompensation) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<BoundaryEvent> getBoundaryEvents() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setBoundaryEvents(List<BoundaryEvent> boundaryEvents) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getDefaultFlow() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setDefaultFlow(String defaultFlow) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public MultiInstanceLoopCharacteristics getLoopCharacteristics() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setLoopCharacteristics(MultiInstanceLoopCharacteristics loopCharacteristics) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasMultiInstanceLoopCharacteristics() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public IOSpecification getIoSpecification() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setIoSpecification(IOSpecification ioSpecification) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<DataAssociation> getDataInputAssociations() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setDataInputAssociations(List<DataAssociation> dataInputAssociations) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<DataAssociation> getDataOutputAssociations() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setDataOutputAssociations(List<DataAssociation> dataOutputAssociations) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<MapExceptionEntry> getMapExceptions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setMapExceptions(List<MapExceptionEntry> mapExceptions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setValues(Activity otherActivity) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
