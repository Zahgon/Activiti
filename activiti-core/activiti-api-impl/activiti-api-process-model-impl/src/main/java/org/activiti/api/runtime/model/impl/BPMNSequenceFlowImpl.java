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

import java.util.Objects;
import org.activiti.api.process.model.BPMNSequenceFlow;

public class BPMNSequenceFlowImpl extends BPMNElementImpl implements BPMNSequenceFlow {

    private String sourceActivityElementId;

    private String sourceActivityName;

    private String sourceActivityType;

    private String targetActivityElementId;

    private String targetActivityName;

    private String targetActivityType;

    public BPMNSequenceFlowImpl() {
    }

    public BPMNSequenceFlowImpl(String elementId, String sourceActivityElementId, String targetActivityElementId) {
        this.setElementId(elementId);
        this.sourceActivityElementId = sourceActivityElementId;
        this.targetActivityElementId = targetActivityElementId;
    }

    @Override
    public String getSourceActivityElementId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getSourceActivityName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setSourceActivityName(String sourceActivityName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getSourceActivityType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setSourceActivityType(String sourceActivityType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getTargetActivityElementId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getTargetActivityName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setTargetActivityName(String targetActivityName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getTargetActivityType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setTargetActivityType(String targetActivityType) {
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
