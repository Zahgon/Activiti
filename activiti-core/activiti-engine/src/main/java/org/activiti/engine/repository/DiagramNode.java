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
package org.activiti.engine.repository;

/**
 * Stores position and dimensions of a diagram node.
 */
public class DiagramNode extends DiagramElement {

    private static final long serialVersionUID = 1L;

    private Double x;

    private Double y;

    private Double width;

    private Double height;

    public DiagramNode() {
        super();
    }

    public DiagramNode(String id) {
        super(id);
    }

    public DiagramNode(String id, Double x, Double y, Double width, Double height) {
        super(id);
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
    }

    public Double getX() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setX(Double x) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Double getY() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setY(Double y) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Double getWidth() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setWidth(Double width) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Double getHeight() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setHeight(Double height) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isNode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isEdge() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
