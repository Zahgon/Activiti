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

public class MessageEventDefinition extends EventDefinition {

    protected String messageRef;

    protected String messageExpression;

    protected String correlationKey;

    protected List<FieldExtension> fieldExtensions = new ArrayList<FieldExtension>();

    public List<FieldExtension> getFieldExtensions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setFieldExtensions(List<FieldExtension> fieldExtensions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getMessageRef() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setMessageRef(String messageRef) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getMessageExpression() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setMessageExpression(String messageExpression) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getCorrelationKey() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setCorrelationKey(String correlationKey) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public MessageEventDefinition clone() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setValues(MessageEventDefinition otherDefinition) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
