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

import org.activiti.engine.impl.db.HasRevision;

/**
 * Abstract superclass for the common properties of all {@link Entity} implementations.
 */
public abstract class AbstractEntity implements Entity, HasRevision {

    protected String id;

    protected int revision = 1;

    protected boolean isInserted;

    protected boolean isUpdated;

    protected boolean isDeleted;

    @Override
    public String getId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setId(String id) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getRevisionNext() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getRevision() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setRevision(int revision) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isInserted() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setInserted(boolean isInserted) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isUpdated() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setUpdated(boolean isUpdated) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isDeleted() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setDeleted(boolean isDeleted) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
