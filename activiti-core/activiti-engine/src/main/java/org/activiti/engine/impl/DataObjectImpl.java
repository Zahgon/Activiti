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
package org.activiti.engine.impl;

import org.activiti.engine.runtime.DataObject;

public class DataObjectImpl implements DataObject {

    private String name;

    private Object value;

    private String description;

    private String localizedName;

    private String localizedDescription;

    private String dataObjectDefinitionKey;

    private String type;

    public DataObjectImpl(String name, Object value, String description, String type, String localizedName, String localizedDescription, String dataObjectDefinitionKey) {
        this.name = name;
        this.value = value;
        this.type = type;
        this.description = description;
        this.localizedName = localizedName;
        this.localizedDescription = localizedDescription;
        this.dataObjectDefinitionKey = dataObjectDefinitionKey;
    }

    public String getName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setName(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getLocalizedName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setLocalizedName(String localizedName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getDescription() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setDescription(String description) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Object getValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setValue(Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setType(String type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getDataObjectDefinitionKey() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setDataObjectDefinitionKey(String dataObjectDefinitionKey) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
