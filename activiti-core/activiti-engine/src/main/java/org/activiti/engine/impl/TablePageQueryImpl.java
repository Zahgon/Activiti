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
package org.activiti.engine.impl;

import java.io.Serializable;
import org.activiti.engine.impl.interceptor.Command;
import org.activiti.engine.impl.interceptor.CommandContext;
import org.activiti.engine.impl.interceptor.CommandExecutor;
import org.activiti.engine.management.TablePage;
import org.activiti.engine.management.TablePageQuery;

/**
 */
public class TablePageQueryImpl implements TablePageQuery, Command<TablePage>, Serializable {

    private static final long serialVersionUID = 1L;

    transient CommandExecutor commandExecutor;

    protected String tableName;

    protected String order;

    protected int firstResult;

    protected int maxResults;

    public TablePageQueryImpl() {
    }

    public TablePageQueryImpl(CommandExecutor commandExecutor) {
        this.commandExecutor = commandExecutor;
    }

    public TablePageQueryImpl tableName(String tableName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TablePageQueryImpl orderAsc(String column) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TablePageQueryImpl orderDesc(String column) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getTableName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void addOrder(String column, String sortOrder) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TablePage listPage(int firstResult, int maxResults) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TablePage execute(CommandContext commandContext) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getOrder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
