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

import static org.apache.commons.lang3.StringUtils.isNotEmpty;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public abstract class BaseElement implements HasExtensionAttributes {

    protected String id;

    protected int xmlRowNumber;

    protected int xmlColumnNumber;

    protected Map<String, List<ExtensionElement>> extensionElements = new LinkedHashMap<String, List<ExtensionElement>>();

    /**
     * extension attributes could be part of each element
     */
    protected Map<String, List<ExtensionAttribute>> attributes = new LinkedHashMap<String, List<ExtensionAttribute>>();

    public String getId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setId(String id) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getXmlRowNumber() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setXmlRowNumber(int xmlRowNumber) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getXmlColumnNumber() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setXmlColumnNumber(int xmlColumnNumber) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<String, List<ExtensionElement>> getExtensionElements() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addExtensionElement(ExtensionElement extensionElement) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setExtensionElements(Map<String, List<ExtensionElement>> extensionElements) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Map<String, List<ExtensionAttribute>> getAttributes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getAttributeValue(String namespace, String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private boolean isNamespaceMatching(String namespace, ExtensionAttribute attribute) {
        return ((namespace == null && attribute.getNamespace() == null) || (namespace != null && namespace.equals(attribute.getNamespace())));
    }

    @Override
    public void addAttribute(ExtensionAttribute attribute) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setAttributes(Map<String, List<ExtensionAttribute>> attributes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setValues(BaseElement otherElement) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private boolean hasElements(List<?> listOfElements) {
        return listOfElements != null && !listOfElements.isEmpty();
    }

    public abstract BaseElement clone();
}
