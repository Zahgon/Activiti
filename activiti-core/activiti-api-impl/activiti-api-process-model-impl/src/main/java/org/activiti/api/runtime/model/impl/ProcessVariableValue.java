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
package org.activiti.api.runtime.model.impl;

import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

public class ProcessVariableValue implements Serializable {

    private static final long serialVersionUID = 1L;

    private String type;

    private String value;

    ProcessVariableValue() {
    }

    private ProcessVariableValue(Builder builder) {
        this.type = builder.type;
        this.value = builder.value;
    }

    public ProcessVariableValue(String type, String value) {
        this.type = type;
        this.value = value;
    }

    public String getType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean equals(Object obj) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<String, String> toMap() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String toJson() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private String escape(String value) {
        StringBuilder builder = new StringBuilder();
        builder.append("\"");
        for (char c : value.toCharArray()) {
            if (c == '\'')
                builder.append("\\'");
            else if (c == '\"')
                builder.append("\\\"");
            else if (c == '\r')
                builder.append("\\r");
            else if (c == '\n')
                builder.append("\\n");
            else if (c == '\t')
                builder.append("\\t");
            else if (c < 32 || c >= 127)
                builder.append(String.format("\\u%04x", (int) c));
            else
                builder.append(c);
        }
        builder.append("\"");
        return builder.toString();
    }

    public static ITypeStage builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Definition of a stage for staged builder.
     */
    public interface ITypeStage {

        /**
         * Builder method for type parameter.
         * @param type field to set
         * @return builder
         */
        public IValueStage type(String type);
    }

    /**
     * Definition of a stage for staged builder.
     */
    public interface IValueStage {

        /**
         * Builder method for value parameter.
         * @param value field to set
         * @return builder
         */
        public IBuildStage value(String value);
    }

    /**
     * Definition of a stage for staged builder.
     */
    public interface IBuildStage {

        /**
         * Builder method of the builder.
         * @return built class
         */
        public ProcessVariableValue build();
    }

    /**
     * Builder to build {@link ProcessVariableValue}.
     */
    public static final class Builder implements ITypeStage, IValueStage, IBuildStage {

        private String type;

        private String value;

        private Builder() {
        }

        @Override
        public IValueStage type(String type) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public IBuildStage value(String value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public ProcessVariableValue build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
