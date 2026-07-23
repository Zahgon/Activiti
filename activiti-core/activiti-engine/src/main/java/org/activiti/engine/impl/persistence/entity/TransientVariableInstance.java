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

import org.activiti.engine.delegate.VariableScope;

/**
 * A dummy implementation of {@link VariableInstance}, used for storing transient variables
 * on a {@link VariableScope}, as the {@link VariableScope} works with instances of {@link VariableInstance}
 * and not with raw key/values.
 *
 * Nothing more than a thin wrapper around a name and value. All the other methods are not implemented.
 */
public class TransientVariableInstance implements VariableInstance {

    public static String TYPE_TRANSIENT = "transient";

    protected String variableName;

    protected Object variableValue;

    public TransientVariableInstance(String variableName, Object variableValue) {
        this.variableName = variableName;
        this.variableValue = variableValue;
    }

    @Override
    public String getName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getTextValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setTextValue(String textValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getTextValue2() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setTextValue2(String textValue2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Long getLongValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setLongValue(Long longValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Double getDoubleValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setDoubleValue(Double doubleValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public byte[] getBytes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setBytes(byte[] bytes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Object getCachedValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setCachedValue(Object cachedValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setId(String id) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isInserted() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setInserted(boolean inserted) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isUpdated() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setUpdated(boolean updated) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isDeleted() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setDeleted(boolean deleted) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Object getPersistentState() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setRevision(int revision) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getRevision() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getRevisionNext() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setName(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setProcessInstanceId(String processInstanceId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setExecutionId(String executionId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Object getValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setValue(Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getTypeName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setTypeName(String typeName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getProcessInstanceId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getTaskId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setTaskId(String taskId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getExecutionId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
