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

public class CallActivity extends Activity {

    protected String calledElement;

    protected boolean inheritVariables;

    protected List<IOParameter> inParameters = new ArrayList<IOParameter>();

    protected List<IOParameter> outParameters = new ArrayList<IOParameter>();

    protected String businessKey;

    protected boolean inheritBusinessKey;

    public String getCalledElement() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setCalledElement(String calledElement) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isInheritVariables() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setInheritVariables(boolean inheritVariables) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<IOParameter> getInParameters() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setInParameters(List<IOParameter> inParameters) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<IOParameter> getOutParameters() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setOutParameters(List<IOParameter> outParameters) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getBusinessKey() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setBusinessKey(String businessKey) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isInheritBusinessKey() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setInheritBusinessKey(boolean inheritBusinessKey) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CallActivity clone() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setValues(CallActivity otherElement) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
