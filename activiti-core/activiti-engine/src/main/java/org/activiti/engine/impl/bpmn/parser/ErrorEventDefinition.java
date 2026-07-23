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
package org.activiti.engine.impl.bpmn.parser;

import java.io.Serializable;
import java.util.Comparator;

/**
 */
public class ErrorEventDefinition implements Serializable {

    public static Comparator<ErrorEventDefinition> comparator = new Comparator<ErrorEventDefinition>() {

        public int compare(ErrorEventDefinition o1, ErrorEventDefinition o2) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    };

    private static final long serialVersionUID = 1L;

    protected final String handlerActivityId;

    protected String errorCode;

    protected Integer precedence = 0;

    public ErrorEventDefinition(String handlerActivityId) {
        this.handlerActivityId = handlerActivityId;
    }

    public String getErrorCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setErrorCode(String errorCode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getHandlerActivityId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Integer getPrecedence() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setPrecedence(Integer precedence) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean catches(String errorCode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
