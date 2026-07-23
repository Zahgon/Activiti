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

import org.activiti.engine.delegate.event.ActivitiEventDispatcher;
import org.activiti.engine.delegate.event.ActivitiEventType;
import org.activiti.engine.delegate.event.impl.ActivitiEventBuilder;
import org.activiti.engine.impl.cfg.ProcessEngineConfigurationImpl;
import org.activiti.engine.impl.persistence.AbstractManager;
import org.activiti.engine.impl.persistence.CountingExecutionEntity;
import org.activiti.engine.impl.persistence.entity.data.DataManager;

/**
 */
public abstract class AbstractEntityManager<EntityImpl extends Entity> extends AbstractManager implements EntityManager<EntityImpl> {

    public AbstractEntityManager(ProcessEngineConfigurationImpl processEngineConfiguration) {
        super(processEngineConfiguration);
    }

    /*
     * CRUD operations
     */
    @Override
    public EntityImpl findById(String entityId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public EntityImpl create() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void insert(EntityImpl entity) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void insert(EntityImpl entity, boolean fireCreateEvent) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public EntityImpl update(EntityImpl entity) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public EntityImpl update(EntityImpl entity, boolean fireUpdateEvent) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void delete(String id) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void delete(EntityImpl entity) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void delete(EntityImpl entity, boolean fireDeleteEvent) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected abstract DataManager<EntityImpl> getDataManager();

    /* Execution related entity count methods */
    protected boolean isExecutionRelatedEntityCountEnabledGlobally() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected boolean isExecutionRelatedEntityCountEnabled(ExecutionEntity executionEntity) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected boolean isExecutionRelatedEntityCountEnabled(CountingExecutionEntity executionEntity) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
