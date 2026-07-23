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

import java.util.ArrayList;
import java.util.Collection;
import org.activiti.engine.impl.context.Context;
import org.activiti.engine.impl.variable.CacheableVariable;
import org.activiti.engine.impl.variable.JPAEntityListVariableType;
import org.activiti.engine.impl.variable.JPAEntityVariableType;

/**
 * List that initialises binary variable values if command-context is active.
 */
public class HistoricVariableInitializingList extends ArrayList<HistoricVariableInstanceEntity> {

    private static final long serialVersionUID = 1L;

    @Override
    public void add(int index, HistoricVariableInstanceEntity e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean add(HistoricVariableInstanceEntity e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean addAll(Collection<? extends HistoricVariableInstanceEntity> c) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean addAll(int index, Collection<? extends HistoricVariableInstanceEntity> c) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void initializeVariable(HistoricVariableInstanceEntity e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
