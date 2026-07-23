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
package org.activiti.engine.test.profiler;

import java.sql.Connection;
import java.util.Collection;
import java.util.List;
import org.activiti.engine.impl.db.BulkDeleteOperation;
import org.activiti.engine.impl.db.DbSqlSession;
import org.activiti.engine.impl.db.DbSqlSessionFactory;
import org.activiti.engine.impl.persistence.cache.EntityCache;
import org.activiti.engine.impl.persistence.entity.Entity;

/**
 */
public class ProfilingDbSqlSession extends DbSqlSession {

    protected CommandExecutionResult commandExecutionResult;

    public ProfilingDbSqlSession(DbSqlSessionFactory dbSqlSessionFactory, EntityCache entityCache) {
        super(dbSqlSessionFactory, entityCache);
    }

    public ProfilingDbSqlSession(DbSqlSessionFactory dbSqlSessionFactory, EntityCache entityCache, Connection connection, String catalog, String schema) {
        super(dbSqlSessionFactory, entityCache, connection, catalog, schema);
    }

    // public ProfilingDbSqlSession(DbSqlSessionFactory dbSqlSessionFactory) {
    // super(dbSqlSessionFactory);
    // }
    //
    // public ProfilingDbSqlSession(DbSqlSessionFactory dbSqlSessionFactory,
    // Connection connection, String catalog, String schema) {
    // super(dbSqlSessionFactory, connection, catalog, schema);
    // }
    @Override
    public void flush() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void commit() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // SELECT ONE
    @Override
    public Object selectOne(String statement, Object parameter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <T extends Entity> T selectById(Class<T> entityClass, String id, boolean useCache) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // SELECT LIST
    @Override
    public List selectListWithRawParameter(String statement, Object parameter, int firstResult, int maxResults, boolean useCache) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List selectListWithRawParameterWithoutFilter(String statement, Object parameter, int firstResult, int maxResults) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // INSERTS
    @Override
    protected void flushRegularInsert(Entity entity, Class<? extends Entity> clazz) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected void flushBulkInsert(Collection<Entity> entities, Class<? extends Entity> clazz) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // UPDATES
    @Override
    protected void flushUpdates() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // DELETES
    @Override
    protected void flushDeleteEntities(Class<? extends Entity> entityClass, Collection<Entity> entitiesToDelete) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected void flushBulkDeletes(Class<? extends Entity> entityClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CommandExecutionResult getCurrentCommandExecution() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
