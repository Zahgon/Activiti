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
package org.activiti.engine.delegate.event.impl;

import org.activiti.engine.delegate.event.ActivitiEventType;
import org.activiti.engine.delegate.event.ActivitiVariableEvent;
import org.activiti.engine.impl.variable.VariableType;

/**
 * Implementation of {@link ActivitiVariableEvent}.
 */
public class ActivitiVariableEventImpl extends ActivitiEventImpl implements ActivitiVariableEvent {

    protected String variableName;

    protected Object variableValue;

    protected VariableType variableType;

    protected String taskId;

    public ActivitiVariableEventImpl(ActivitiEventType type) {
        super(type);
    }

    @Override
    public String getVariableName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setVariableName(String variableName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Object getVariableValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setVariableValue(Object variableValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public VariableType getVariableType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setVariableType(VariableType variableType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getTaskId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setTaskId(String taskId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isTaskVariable() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
