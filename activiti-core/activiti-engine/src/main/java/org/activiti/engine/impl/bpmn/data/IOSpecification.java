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
package org.activiti.engine.impl.bpmn.data;

import static java.util.Collections.unmodifiableList;
import java.util.ArrayList;
import java.util.List;
import org.activiti.engine.delegate.DelegateExecution;

/**
 * Implementation of the BPMN 2.0 'ioSpecification'
 */
public class IOSpecification {

    protected List<Data> dataInputs;

    protected List<Data> dataOutputs;

    protected List<DataRef> dataInputRefs;

    protected List<DataRef> dataOutputRefs;

    public IOSpecification() {
        this.dataInputs = new ArrayList<Data>();
        this.dataOutputs = new ArrayList<Data>();
        this.dataInputRefs = new ArrayList<DataRef>();
        this.dataOutputRefs = new ArrayList<DataRef>();
    }

    public void initialize(DelegateExecution execution) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<Data> getDataInputs() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<Data> getDataOutputs() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addInput(Data data) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addOutput(Data data) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addInputRef(DataRef dataRef) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addOutputRef(DataRef dataRef) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getFirstDataInputName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getFirstDataOutputName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
