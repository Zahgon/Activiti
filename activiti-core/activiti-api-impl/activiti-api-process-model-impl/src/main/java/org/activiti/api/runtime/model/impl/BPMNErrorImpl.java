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
import org.activiti.api.process.model.BPMNError;

public class BPMNErrorImpl extends BPMNActivityImpl implements BPMNError {

    private String errorCode;

    private String errorId;

    public BPMNErrorImpl() {
    }

    public BPMNErrorImpl(String elementId) {
        this.setElementId(elementId);
    }

    public BPMNErrorImpl(String elementId, String activityName, String activityType) {
        this.setElementId(elementId);
        this.setActivityName(activityName);
        this.setActivityType(activityType);
    }

    public String getErrorCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setErrorCode(String errorCode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getErrorId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setErrorId(String errorId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean equals(Object o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
