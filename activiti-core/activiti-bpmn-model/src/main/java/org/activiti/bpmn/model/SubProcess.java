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
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.apache.commons.lang3.StringUtils;

public class SubProcess extends Activity implements FlowElementsContainer {

    protected Map<String, FlowElement> flowElementMap = new LinkedHashMap<String, FlowElement>();

    protected List<FlowElement> flowElementList = new ArrayList<FlowElement>();

    protected List<Artifact> artifactList = new ArrayList<Artifact>();

    protected List<ValuedDataObject> dataObjects = new ArrayList<ValuedDataObject>();

    public FlowElement getFlowElement(String id) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Collection<FlowElement> getFlowElements() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addFlowElement(FlowElement element) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addFlowElementToMap(FlowElement element) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void removeFlowElement(String elementId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void removeFlowElementFromMap(String elementId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<String, FlowElement> getFlowElementMap() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setFlowElementMap(Map<String, FlowElement> flowElementMap) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean containsFlowElementId(String id) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Artifact getArtifact(String id) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Collection<Artifact> getArtifacts() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addArtifact(Artifact artifact) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void removeArtifact(String artifactId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SubProcess clone() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setValues(SubProcess otherElement) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<ValuedDataObject> getDataObjects() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setDataObjects(List<ValuedDataObject> dataObjects) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void accept(ReferenceOverrider referenceOverrider) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
