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
package org.activiti.engine.delegate.event;

/**
 * Base event listener that can be used when implementing an {@link ActivitiEventListener} to get notified when an entity is created, updated, deleted or if another entity-related event occurs.
 *
 * Override the <code>onXX(..)</code> methods to respond to entity changes accordingly.
 */
public class BaseEntityEventListener implements ActivitiEventListener {

    protected boolean failOnException;

    protected Class<?> entityClass;

    /**
     * Create a new BaseEntityEventListener, notified when an event that targets any type of entity is received. Returning true when {@link #isFailOnException()} is called.
     */
    public BaseEntityEventListener() {
        this(true, null);
    }

    /**
     * Create a new BaseEntityEventListener.
     *
     * @param failOnException
     *          return value for {@link #isFailOnException()}.
     */
    public BaseEntityEventListener(boolean failOnException) {
        this(failOnException, null);
    }

    public BaseEntityEventListener(boolean failOnException, Class<?> entityClass) {
        this.failOnException = failOnException;
        this.entityClass = entityClass;
    }

    @Override
    public final void onEvent(ActivitiEvent event) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isFailOnException() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected boolean isValidEvent(ActivitiEvent event) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void onCreate(ActivitiEvent event) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void onInitialized(ActivitiEvent event) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void onDelete(ActivitiEvent event) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void onUpdate(ActivitiEvent event) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void onEntityEvent(ActivitiEvent event) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
