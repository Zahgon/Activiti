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

public class DataAssociation extends BaseElement {

    protected String sourceRef;

    protected String targetRef;

    protected String transformation;

    protected List<Assignment> assignments = new ArrayList<Assignment>();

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

    public String getTransformation() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setTransformation(String transformation) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<Assignment> getAssignments() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setAssignments(List<Assignment> assignments) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public DataAssociation clone() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setValues(DataAssociation otherAssociation) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
