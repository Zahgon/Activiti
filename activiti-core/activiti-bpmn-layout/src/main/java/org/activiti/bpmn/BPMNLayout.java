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

import com.mxgraph.layout.mxGraphLayout;
import com.mxgraph.model.mxCell;
import com.mxgraph.model.mxGeometry;
import com.mxgraph.model.mxIGraphModel;
import com.mxgraph.util.mxRectangle;
import com.mxgraph.view.mxGraph;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * BPMNLayout
 */
public class BPMNLayout extends mxGraphLayout {

    // NEW
    protected BpmnAutoLayout bpmnAutoLayout;

    public void setBpmnAutoLayout(BpmnAutoLayout bpmnAutoLayout) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // NEW
    /**
     * Specifies the orientation of the layout. Default is true.
     */
    protected boolean horizontal;

    /**
     * Specifies if edge directions should be inverted. Default is false.
     */
    protected boolean invert;

    /**
     * If the parent should be resized to match the width/height of the tree. Default is true.
     */
    protected boolean resizeParent = true;

    /**
     * Specifies if the tree should be moved to the top, left corner if it is inside a top-level layer. Default is true.
     */
    protected boolean moveTree = true;

    /**
     * Specifies if all edge points of traversed edges should be removed. Default is true.
     */
    protected boolean resetEdges = true;

    /**
     * Holds the levelDistance. Default is 40.
     */
    protected int levelDistance = 40;

    /**
     * Holds the nodeDistance. Default is 20.
     */
    protected int nodeDistance = 20;

    /**
     * @param graph
     */
    public BPMNLayout(mxGraph graph) {
        this(graph, true);
    }

    /**
     * @param graph
     * @param horizontal
     */
    public BPMNLayout(mxGraph graph, boolean horizontal) {
        this(graph, horizontal, false);
    }

    /**
     * @param graph
     * @param horizontal
     * @param invert
     */
    public BPMNLayout(mxGraph graph, boolean horizontal, boolean invert) {
        super(graph);
        setUseBoundingBox(false);
        this.horizontal = horizontal;
        this.invert = invert;
    }

    public mxGraph getGraph() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isVertexIgnored(Object vertex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isHorizontal() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setHorizontal(boolean horizontal) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isInvert() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setInvert(boolean invert) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isResizeParent() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setResizeParent(boolean resizeParent) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isMoveTree() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setMoveTree(boolean moveTree) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isResetEdges() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setResetEdges(boolean resetEdges) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getLevelDistance() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setLevelDistance(int levelDistance) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getNodeDistance() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setNodeDistance(int nodeDistance) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void execute(Object parent) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected boolean isBoundaryEvent(Object obj) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void moveNode(TreeNode node, double dx, double dy) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected TreeNode dfs(Object cell, Object parent, Set<Object> visited) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void layout(TreeNode node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected mxRectangle horizontalLayout(TreeNode node, double x0, double y0, mxRectangle bounds) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected mxRectangle verticalLayout(TreeNode node, Object parent, double x0, double y0, mxRectangle bounds) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void attachParent(TreeNode node, double height) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void layoutLeaf(TreeNode node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected double join(TreeNode node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected double merge(Polygon p1, Polygon p2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected double offset(double p1, double p2, double a1, double a2, double b1, double b2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected Polyline bridge(Polyline line1, double x1, double y1, Polyline line2, double x2, double y2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected TreeNode createNode(Object cell) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected mxRectangle apply(TreeNode node, mxRectangle bounds) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected Polyline createLine(double dx, double dy, Polyline next) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     */
    protected static class TreeNode {

        /**
         */
        protected Object cell;

        /**
         */
        protected double x, y, width, height, offsetX, offsetY;

        /**
         */
        // parent, sibling
        protected TreeNode child, next;

        /**
         */
        protected Polygon contour = new Polygon();

        /**
         */
        public TreeNode(Object cell) {
            this.cell = cell;
        }
    }

    /**
     */
    protected static class Polygon {

        /**
         */
        protected Polyline lowerHead, lowerTail, upperHead, upperTail;
    }

    /**
     */
    protected static class Polyline {

        /**
         */
        protected double dx, dy;

        /**
         */
        protected Polyline next;

        /**
         */
        protected Polyline(double dx, double dy, Polyline next) {
            this.dx = dx;
            this.dy = dy;
            this.next = next;
        }
    }
}
