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

public class ServiceTask extends TaskWithFieldExtensions {

    public static final String DMN_TASK = "dmn";

    public static final String MAIL_TASK = "mail";

    protected String implementation;

    protected String implementationType;

    protected String resultVariableName;

    protected String type;

    protected String operationRef;

    protected String extensionId;

    protected List<CustomProperty> customProperties = new ArrayList<CustomProperty>();

    protected String skipExpression;

    public String getImplementation() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setImplementation(String implementation) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getImplementationType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setImplementationType(String implementationType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getResultVariableName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setResultVariableName(String resultVariableName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setType(String type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<CustomProperty> getCustomProperties() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setCustomProperties(List<CustomProperty> customProperties) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getOperationRef() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setOperationRef(String operationRef) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getExtensionId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setExtensionId(String extensionId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isExtended() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getSkipExpression() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setSkipExpression(String skipExpression) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasBoundaryErrorEvents() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ServiceTask clone() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setValues(ServiceTask otherElement) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
