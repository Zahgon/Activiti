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

import jakarta.persistence.EntityManager;
import java.lang.reflect.InvocationTargetException;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import org.activiti.engine.ActivitiException;
import org.activiti.engine.ActivitiIllegalArgumentException;
import org.activiti.engine.impl.context.Context;
import org.activiti.engine.impl.util.ReflectUtil;

/**
 */
public class JPAEntityMappings {

    private Map<String, EntityMetaData> classMetaDatamap;

    private JPAEntityScanner enitityScanner;

    public JPAEntityMappings() {
        classMetaDatamap = new HashMap<String, EntityMetaData>();
        enitityScanner = new JPAEntityScanner();
    }

    public boolean isJPAEntity(Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public EntityMetaData getEntityMetaData(Class<?> clazz) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private EntityMetaData scanClass(Class<?> clazz) {
        return enitityScanner.scanClass(clazz);
    }

    public String getJPAClassString(Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getJPAIdString(Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Object getIdValue(Object value, EntityMetaData metaData) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Object getJPAEntity(String className, String idString) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Object findEntity(Class<?> entityClass, Object primaryKey) {
        EntityManager em = Context.getCommandContext().getSession(EntityManagerSession.class).getEntityManager();
        Object entity = em.find(entityClass, primaryKey);
        if (entity == null) {
            throw new ActivitiException("Entity does not exist: " + entityClass.getName() + " - " + primaryKey);
        }
        return entity;
    }

    public Object createId(EntityMetaData metaData, String string) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getIdString(Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
