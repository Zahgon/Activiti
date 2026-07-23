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
package org.activiti.api.process.model.builders;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import org.activiti.api.process.model.payloads.MessageEventPayload;

public class MessageEventPayloadBuilder {

    private String name;

    private String correlationKey;

    private String businessKey;

    private Map<String, Object> variables;

    public static MessageEventPayloadBuilder from(MessageEventPayload messagePayload) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static MessageEventPayloadBuilder messageEvent(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public MessageEventPayloadBuilder withName(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public MessageEventPayloadBuilder withVariables(Map<String, Object> variables) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public MessageEventPayloadBuilder withVariable(String name, Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public MessageEventPayloadBuilder withCorrelationKey(String correlationKey) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public MessageEventPayloadBuilder withBusinessKey(String businessKey) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public MessageEventPayload build() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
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
}
