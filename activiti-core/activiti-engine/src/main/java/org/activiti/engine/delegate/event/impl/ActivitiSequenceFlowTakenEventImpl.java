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
import org.activiti.engine.delegate.event.ActivitiSequenceFlowTakenEvent;

/**
 */
public class ActivitiSequenceFlowTakenEventImpl extends ActivitiEventImpl implements ActivitiSequenceFlowTakenEvent {

    protected String id;

    protected String sourceActivityId;

    protected String sourceActivityName;

    protected String sourceActivityType;

    protected String targetActivityId;

    protected String targetActivityName;

    protected String targetActivityType;

    protected String sourceActivityBehaviorClass;

    protected String targetActivityBehaviorClass;

    public ActivitiSequenceFlowTakenEventImpl(ActivitiEventType type) {
        super(type);
    }

    public String getId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setId(String id) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getSourceActivityId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setSourceActivityId(String sourceActivityId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getSourceActivityName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setSourceActivityName(String sourceActivityName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getSourceActivityType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setSourceActivityType(String sourceActivityType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getTargetActivityId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setTargetActivityId(String targetActivityId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getTargetActivityName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setTargetActivityName(String targetActivityName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getTargetActivityType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setTargetActivityType(String targetActivityType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getSourceActivityBehaviorClass() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setSourceActivityBehaviorClass(String sourceActivityBehaviorClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getTargetActivityBehaviorClass() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setTargetActivityBehaviorClass(String targetActivityBehaviorClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
