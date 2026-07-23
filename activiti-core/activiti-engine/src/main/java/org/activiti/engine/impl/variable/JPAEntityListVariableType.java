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
package org.activiti.engine.impl.variable;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.List;
import org.activiti.engine.ActivitiException;
import org.activiti.engine.ActivitiIllegalArgumentException;
import org.activiti.engine.impl.context.Context;

/**
 * Variable type capable of storing a list of reference to JPA-entities. Only JPA-Entities which are configured by annotations are supported. Use of compound primary keys is not supported. <br>
 * The variable value should be of type {@link List} and can only contain objects of the same type.
 */
public class JPAEntityListVariableType implements VariableType, CacheableVariable {

    public static final String TYPE_NAME = "jpa-entity-list";

    protected JPAEntityMappings mappings;

    protected boolean forceCachedValue;

    public JPAEntityListVariableType() {
        mappings = new JPAEntityMappings();
    }

    @Override
    public void setForceCacheable(boolean forceCachedValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getTypeName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isCachable() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isAbleToStore(Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setValue(Object value, ValueFields valueFields) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Object getValue(ValueFields valueFields) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected byte[] serializeIds(List<String> ids) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected String[] deserializeIds(byte[] bytes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
