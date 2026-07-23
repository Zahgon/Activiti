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

import static java.util.Collections.emptyMap;
import java.util.List;
import java.util.Map;

public class Message extends BaseElement {

    protected String name;

    protected String itemRef;

    private Message(Builder builder) {
        this.id = builder.id;
        this.xmlRowNumber = builder.xmlRowNumber;
        this.xmlColumnNumber = builder.xmlColumnNumber;
        this.extensionElements = builder.extensionElements;
        this.attributes = builder.attributes;
        this.name = builder.name;
        this.itemRef = builder.itemRef;
    }

    public Message() {
    }

    public Message(String id, String name, String itemRef) {
        this.id = id;
        this.name = name;
        this.itemRef = itemRef;
    }

    public String getName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setName(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getItemRef() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setItemRef(String itemRef) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Message clone() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setValues(Message otherElement) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Builder builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Builder builderFrom(Message message) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Builder to build {@link Message}.
     */
    public static final class Builder {

        private String id;

        private int xmlRowNumber;

        private int xmlColumnNumber;

        private Map<String, List<ExtensionElement>> extensionElements = emptyMap();

        private Map<String, List<ExtensionAttribute>> attributes = emptyMap();

        private String name;

        private String itemRef;

        private Builder() {
        }

        private Builder(Message message) {
            this.id = message.id;
            this.xmlRowNumber = message.xmlRowNumber;
            this.xmlColumnNumber = message.xmlColumnNumber;
            this.extensionElements = message.extensionElements;
            this.attributes = message.attributes;
            this.name = message.name;
            this.itemRef = message.itemRef;
        }

        public Builder id(String id) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder xmlRowNumber(int xmlRowNumber) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder xmlColumnNumber(int xmlColumnNumber) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder extensionElements(Map<String, List<ExtensionElement>> extensionElements) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder attributes(Map<String, List<ExtensionAttribute>> attributes) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder name(String name) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder itemRef(String itemRef) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Message build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
