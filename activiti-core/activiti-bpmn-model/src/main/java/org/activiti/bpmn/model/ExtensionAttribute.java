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

public class ExtensionAttribute {

    protected String name;

    protected String value;

    protected String namespacePrefix;

    protected String namespace;

    public ExtensionAttribute() {
    }

    public ExtensionAttribute(String name) {
        this.name = name;
    }

    public ExtensionAttribute(String namespace, String name) {
        this.namespace = namespace;
        this.name = name;
    }

    public String getName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setName(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setValue(String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getNamespacePrefix() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setNamespacePrefix(String namespacePrefix) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getNamespace() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setNamespace(String namespace) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ExtensionAttribute clone() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setValues(ExtensionAttribute otherAttribute) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
