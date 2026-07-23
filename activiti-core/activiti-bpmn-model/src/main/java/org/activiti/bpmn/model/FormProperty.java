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

public class FormProperty extends BaseElement {

    protected String name;

    protected String expression;

    protected String variable;

    protected String type;

    protected String defaultExpression;

    protected String datePattern;

    protected boolean readable = true;

    protected boolean writeable = true;

    protected boolean required;

    protected List<FormValue> formValues = new ArrayList<FormValue>();

    public String getName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setName(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getExpression() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setExpression(String expression) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getVariable() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setVariable(String variable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getDefaultExpression() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setDefaultExpression(String defaultExpression) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setType(String type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getDatePattern() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setDatePattern(String datePattern) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isReadable() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setReadable(boolean readable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isWriteable() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setWriteable(boolean writeable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isRequired() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setRequired(boolean required) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<FormValue> getFormValues() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setFormValues(List<FormValue> formValues) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public FormProperty clone() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setValues(FormProperty otherProperty) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
