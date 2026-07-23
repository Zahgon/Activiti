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

public class Process extends BaseElement implements FlowElementsContainer, HasExecutionListeners, AcceptUpdates {

    protected String name;

    protected boolean executable = true;

    protected String documentation;

    protected IOSpecification ioSpecification;

    protected List<ActivitiListener> executionListeners = new ArrayList<ActivitiListener>();

    protected List<Lane> lanes = new ArrayList<Lane>();

    protected List<FlowElement> flowElementList = new ArrayList<FlowElement>();

    protected List<ValuedDataObject> dataObjects = new ArrayList<ValuedDataObject>();

    protected List<Artifact> artifactList = new ArrayList<Artifact>();

    protected List<String> candidateStarterUsers = new ArrayList<String>();

    protected List<String> candidateStarterGroups = new ArrayList<String>();

    protected List<EventListener> eventListeners = new ArrayList<EventListener>();

    protected Map<String, FlowElement> flowElementMap = new LinkedHashMap<String, FlowElement>();

    protected boolean candidateStarterUsersDefined;

    protected boolean candidateStarterGroupsDefined;

    // Added during process definition parsing
    protected FlowElement initialFlowElement;

    public Process() {
    }

    public String getDocumentation() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setDocumentation(String documentation) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setName(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isExecutable() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setExecutable(boolean executable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public IOSpecification getIoSpecification() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setIoSpecification(IOSpecification ioSpecification) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<ActivitiListener> getExecutionListeners() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setExecutionListeners(List<ActivitiListener> executionListeners) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<Lane> getLanes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setLanes(List<Lane> lanes) {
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

    public FlowElement getFlowElement(String flowElementId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public FlowElement getFlowElement(String flowElementId, boolean searchRecurive) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<Association> findAssociationsWithSourceRefRecursive(String sourceRef) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected List<Association> findAssociationsWithSourceRefRecursive(FlowElementsContainer flowElementsContainer, String sourceRef) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<Association> findAssociationsWithTargetRefRecursive(String targetRef) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected List<Association> findAssociationsWithTargetRefRecursive(FlowElementsContainer flowElementsContainer, String targetRef) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public FlowElementsContainer getFlowElementsContainer(String flowElementId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected FlowElementsContainer getFlowElementsContainer(FlowElementsContainer flowElementsContainer, String flowElementId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected FlowElement findFlowElementInList(String flowElementId) {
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

    public List<String> getCandidateStarterUsers() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setCandidateStarterUsers(List<String> candidateStarterUsers) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<String> getCandidateStarterGroups() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setCandidateStarterGroups(List<String> candidateStarterGroups) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isCandidateStarterUsersDefined() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setCandidateStarterUsersDefined(boolean candidateStarterUsersDefined) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isCandidateStarterGroupsDefined() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setCandidateStarterGroupsDefined(boolean candidateStarterGroupsDefined) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<EventListener> getEventListeners() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setEventListeners(List<EventListener> eventListeners) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public <FlowElementType extends FlowElement> List<FlowElementType> findFlowElementsOfType(Class<FlowElementType> type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public <FlowElementType extends FlowElement> List<FlowElementType> findFlowElementsOfType(Class<FlowElementType> type, boolean goIntoSubprocesses) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public <FlowElementType extends FlowElement> List<FlowElementType> findFlowElementsInSubProcessOfType(SubProcess subProcess, Class<FlowElementType> type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public <FlowElementType extends FlowElement> List<FlowElementType> findFlowElementsInSubProcessOfType(SubProcess subProcess, Class<FlowElementType> type, boolean goIntoSubprocesses) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public FlowElementsContainer findParent(FlowElement childElement) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public FlowElementsContainer findParent(FlowElement childElement, FlowElementsContainer flowElementsContainer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Process clone() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setValues(Process otherElement) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<ValuedDataObject> getDataObjects() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setDataObjects(List<ValuedDataObject> dataObjects) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public FlowElement getInitialFlowElement() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setInitialFlowElement(FlowElement initialFlowElement) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void accept(ReferenceOverrider referenceOverrider) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
