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
package org.activiti.bpmn;

import static java.util.Arrays.asList;
import com.mxgraph.layout.hierarchical.mxHierarchicalLayout;
import com.mxgraph.model.mxCell;
import com.mxgraph.model.mxGeometry;
import com.mxgraph.util.mxConstants;
import com.mxgraph.util.mxPoint;
import com.mxgraph.view.mxCellState;
import com.mxgraph.view.mxEdgeStyle;
import com.mxgraph.view.mxGraph;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import javax.swing.SwingConstants;
import org.activiti.bpmn.model.Artifact;
import org.activiti.bpmn.model.Association;
import org.activiti.bpmn.model.BaseElement;
import org.activiti.bpmn.model.BoundaryEvent;
import org.activiti.bpmn.model.BpmnModel;
import org.activiti.bpmn.model.CallActivity;
import org.activiti.bpmn.model.DataObject;
import org.activiti.bpmn.model.Event;
import org.activiti.bpmn.model.FlowElement;
import org.activiti.bpmn.model.FlowElementsContainer;
import org.activiti.bpmn.model.Gateway;
import org.activiti.bpmn.model.GraphicInfo;
import org.activiti.bpmn.model.Process;
import org.activiti.bpmn.model.SequenceFlow;
import org.activiti.bpmn.model.SubProcess;
import org.activiti.bpmn.model.Task;
import org.activiti.bpmn.model.TextAnnotation;

/**
 * Auto layouts a {@link BpmnModel}.
 */
public class BpmnAutoLayout {

    private static final String STYLE_EVENT = "styleEvent";

    private static final String STYLE_GATEWAY = "styleGateway";

    private static final String STYLE_SEQUENCEFLOW = "styleSequenceFlow";

    private static final String STYLE_BOUNDARY_SEQUENCEFLOW = "styleBoundarySequenceFlow";

    protected BpmnModel bpmnModel;

    protected int eventSize = 30;

    protected int gatewaySize = 40;

    protected int taskWidth = 100;

    protected int taskHeight = 60;

    protected int subProcessMargin = 20;

    protected mxGraph graph;

    protected Object cellParent;

    protected Map<String, Association> associations;

    protected Map<String, TextAnnotation> textAnnotations;

    protected Map<String, SequenceFlow> sequenceFlows;

    protected List<BoundaryEvent> boundaryEvents;

    protected Map<String, FlowElement> handledFlowElements;

    protected Map<String, Artifact> handledArtifacts;

    protected Map<String, Object> generatedVertices;

    protected Map<String, Object> generatedSequenceFlowEdges;

    protected Map<String, Object> generatedAssociationEdges;

    public BpmnAutoLayout(BpmnModel bpmnModel) {
        this.bpmnModel = bpmnModel;
    }

    public void execute() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void layout(FlowElementsContainer flowElementsContainer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void handleTextAnnotation(TextAnnotation artifact) {
        ensureArtifactIdSet(artifact);
        textAnnotations.put(artifact.getId(), artifact);
    }

    // BPMN element handling
    protected void ensureSequenceFlowIdSet(SequenceFlow sequenceFlow) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void ensureArtifactIdSet(Artifact artifact) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void handleAssociation(Association association) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void handleSequenceFlow(SequenceFlow sequenceFlow) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void handleEvent(FlowElement flowElement) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void handleActivity(FlowElement flowElement) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void handleSubProcess(FlowElement flowElement) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void handleBoundaryEvents() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void handleSequenceFlow() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void handleAssociations() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // Graph cell creation
    protected void createEventVertex(FlowElement flowElement) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void createGatewayVertex(FlowElement flowElement) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // Diagram interchange generation
    protected void generateDiagramInterchangeElements() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void generateActivityDiagramInterchangeElements() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void generateSequenceFlowDiagramInterchangeElements() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void generateAssociationDiagramInterchangeElements() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected double euclidianDistance(mxPoint point1, mxPoint point2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // JGraphX sometime generates points that visually are not really necessary.
    // This method will remove any such points.
    protected List<mxPoint> optimizeEdgePoints(List<mxPoint> unoptimizedPointsList) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected GraphicInfo createDiagramInterchangeInformation(FlowElement flowElement, int x, int y, int width, int height) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void createDiagramInterchangeInformation(BaseElement element, List<mxPoint> waypoints) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void translateNestedSubprocesses(Process process) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void translateNestedSubprocessElements(SubProcess subProcess) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // Getters and Setters
    public mxGraph getGraph() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setGraph(mxGraph graph) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getEventSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setEventSize(int eventSize) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getGatewaySize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setGatewaySize(int gatewaySize) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getTaskWidth() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setTaskWidth(int taskWidth) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getTaskHeight() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setTaskHeight(int taskHeight) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getSubProcessMargin() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setSubProcessMargin(int subProcessMargin) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // Due to a bug (see
    // http://forum.jgraph.com/questions/5952/mxhierarchicallayout-not-correct-when-using-child-vertex)
    // We must extend the default hierarchical layout to tweak it a bit (see url
    // link) otherwise the layouting crashes.
    //
    // Verify again with a later release if fixed (ie the mxHierarchicalLayout
    // can be used directly)
    static class CustomLayout extends mxHierarchicalLayout {

        public CustomLayout(mxGraph graph, int orientation) {
            super(graph, orientation);
            this.traverseAncestors = false;
        }
    }
}
