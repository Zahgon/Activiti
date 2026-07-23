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

import com.fasterxml.jackson.annotation.JsonIgnore;
import java.util.ArrayList;
import java.util.List;

public class ActivitiListener extends BaseElement {

    protected String event;

    protected String implementationType;

    protected String implementation;

    protected List<FieldExtension> fieldExtensions = new ArrayList<FieldExtension>();

    protected String onTransaction;

    protected String customPropertiesResolverImplementationType;

    protected String customPropertiesResolverImplementation;

    @JsonIgnore
    protected Object // Can be used to set an instance of the listener directly. That instance will then always be reused.
    instance;

    public String getEvent() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setEvent(String event) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getImplementationType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setImplementationType(String implementationType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getImplementation() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setImplementation(String implementation) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<FieldExtension> getFieldExtensions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setFieldExtensions(List<FieldExtension> fieldExtensions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getOnTransaction() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setOnTransaction(String onTransaction) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getCustomPropertiesResolverImplementationType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setCustomPropertiesResolverImplementationType(String customPropertiesResolverImplementationType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getCustomPropertiesResolverImplementation() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setCustomPropertiesResolverImplementation(String customPropertiesResolverImplementation) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Object getInstance() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setInstance(Object instance) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ActivitiListener clone() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setValues(ActivitiListener otherListener) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
