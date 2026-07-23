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
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.apache.commons.lang3.StringUtils;

public class ExtensionElement extends BaseElement {

    protected String name;

    protected String namespacePrefix;

    protected String namespace;

    protected String elementText;

    protected Map<String, List<ExtensionElement>> childElements = new LinkedHashMap<String, List<ExtensionElement>>();

    public String getElementText() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setElementText(String elementText) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setName(String name) {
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

    public Map<String, List<ExtensionElement>> getChildElements() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addChildElement(ExtensionElement childElement) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setChildElements(Map<String, List<ExtensionElement>> childElements) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ExtensionElement clone() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setValues(ExtensionElement otherElement) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
