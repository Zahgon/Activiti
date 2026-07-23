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

import java.lang.reflect.Field;
import java.lang.reflect.Method;

/**
 * Class containing meta-data about Entity-classes.
 */
public class EntityMetaData {

    private boolean isJPAEntity;

    private Class<?> entityClass;

    private Method idMethod;

    private Field idField;

    public boolean isJPAEntity() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setJPAEntity(boolean isJPAEntity) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Class<?> getEntityClass() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setEntityClass(Class<?> entityClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Method getIdMethod() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setIdMethod(Method idMethod) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Field getIdField() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setIdField(Field idField) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Class<?> getIdType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
