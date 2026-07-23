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

public class IOSpecification extends BaseElement {

    protected List<DataSpec> dataInputs = new ArrayList<DataSpec>();

    protected List<DataSpec> dataOutputs = new ArrayList<DataSpec>();

    protected List<String> dataInputRefs = new ArrayList<String>();

    protected List<String> dataOutputRefs = new ArrayList<String>();

    public List<DataSpec> getDataInputs() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setDataInputs(List<DataSpec> dataInputs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<DataSpec> getDataOutputs() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setDataOutputs(List<DataSpec> dataOutputs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<String> getDataInputRefs() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setDataInputRefs(List<String> dataInputRefs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<String> getDataOutputRefs() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setDataOutputRefs(List<String> dataOutputRefs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public IOSpecification clone() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setValues(IOSpecification otherSpec) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
