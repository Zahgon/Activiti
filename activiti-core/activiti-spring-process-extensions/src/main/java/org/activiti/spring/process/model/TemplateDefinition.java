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
package org.activiti.spring.process.model;

import java.util.Objects;

public class TemplateDefinition {

    public enum TemplateType {

        VARIABLE, FILE
    }

    private String from;

    private String subject;

    private TemplateType type;

    private String value;

    TemplateDefinition() {
    }

    public TemplateDefinition(TemplateType type, String value) {
        this.type = type;
        this.value = value;
    }

    public String getFrom() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setFrom(String from) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getSubject() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setSubject(String subject) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setValue(String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TemplateType getType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setType(TemplateType type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean equals(Object o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
