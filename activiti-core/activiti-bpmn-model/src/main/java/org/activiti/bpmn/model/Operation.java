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

public class Operation extends BaseElement {

    protected String name;

    protected String implementationRef;

    protected String inMessageRef;

    protected String outMessageRef;

    protected List<String> errorMessageRef = new ArrayList<String>();

    public String getName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setName(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getImplementationRef() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setImplementationRef(String implementationRef) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getInMessageRef() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setInMessageRef(String inMessageRef) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getOutMessageRef() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setOutMessageRef(String outMessageRef) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<String> getErrorMessageRef() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setErrorMessageRef(List<String> errorMessageRef) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Operation clone() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setValues(Operation otherElement) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
