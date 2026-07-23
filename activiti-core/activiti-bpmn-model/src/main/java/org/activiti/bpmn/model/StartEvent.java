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

public class StartEvent extends Event {

    protected String initiator;

    protected String formKey;

    protected boolean isInterrupting;

    protected List<FormProperty> formProperties = new ArrayList<FormProperty>();

    public String getInitiator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setInitiator(String initiator) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getFormKey() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setFormKey(String formKey) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isInterrupting() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setInterrupting(boolean isInterrupting) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<FormProperty> getFormProperties() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setFormProperties(List<FormProperty> formProperties) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public StartEvent clone() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setValues(StartEvent otherEvent) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void accept(ReferenceOverrider referenceOverrider) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
