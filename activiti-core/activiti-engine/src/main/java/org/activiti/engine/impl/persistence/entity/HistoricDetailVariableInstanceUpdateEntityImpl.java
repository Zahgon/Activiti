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
package org.activiti.engine.impl.persistence.entity;

import org.activiti.engine.impl.variable.VariableType;
import org.apache.commons.lang3.StringUtils;

/**
 */
public class HistoricDetailVariableInstanceUpdateEntityImpl extends HistoricDetailEntityImpl implements HistoricDetailVariableInstanceUpdateEntity {

    private static final long serialVersionUID = 1L;

    protected int revision;

    protected String name;

    protected VariableType variableType;

    protected Long longValue;

    protected Double doubleValue;

    protected String textValue;

    protected String textValue2;

    protected ByteArrayRef byteArrayRef;

    protected Object cachedValue;

    public HistoricDetailVariableInstanceUpdateEntityImpl() {
        this.detailType = "VariableUpdate";
    }

    public Object getPersistentState() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Object getValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getVariableTypeName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getRevisionNext() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // byte array value /////////////////////////////////////////////////////////
    @Override
    public byte[] getBytes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ByteArrayRef getByteArrayRef() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setBytes(byte[] bytes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // getters and setters ////////////////////////////////////////////////////////
    public int getRevision() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setRevision(int revision) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getVariableName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setName(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public VariableType getVariableType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setVariableType(VariableType variableType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Long getLongValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setLongValue(Long longValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Double getDoubleValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setDoubleValue(Double doubleValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getTextValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setTextValue(String textValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getTextValue2() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setTextValue2(String textValue2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Object getCachedValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setCachedValue(Object cachedValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // common methods ///////////////////////////////////////////////////////////////
    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
