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
import java.util.List;
import org.activiti.engine.ActivitiException;
import org.activiti.engine.ActivitiIllegalArgumentException;
import org.activiti.engine.ManagementService;
import org.activiti.engine.impl.cfg.ProcessEngineConfigurationImpl;
import org.activiti.engine.impl.context.Context;
import org.activiti.engine.impl.db.ListQueryParameterObject;
import org.activiti.engine.impl.interceptor.Command;
import org.activiti.engine.impl.interceptor.CommandContext;
import org.activiti.engine.impl.interceptor.CommandExecutor;
import org.activiti.engine.query.Query;
import org.activiti.engine.query.QueryProperty;

/**
 * Abstract superclass for all query types.
 */
public abstract class AbstractQuery<T extends Query<?, ?>, U> extends ListQueryParameterObject implements Command<Object>, Query<T, U>, Serializable {

    private static final long serialVersionUID = 1L;

    public static final String SORTORDER_ASC = "asc";

    public static final String SORTORDER_DESC = "desc";

    private static enum ResultType {

        LIST, LIST_PAGE, SINGLE_RESULT, COUNT
    }

    protected transient CommandExecutor commandExecutor;

    protected transient CommandContext commandContext;

    protected String databaseType;

    protected String orderBy;

    protected ResultType resultType;

    protected QueryProperty orderProperty;

    public static enum NullHandlingOnOrder {

        NULLS_FIRST, NULLS_LAST
    }

    protected NullHandlingOnOrder nullHandlingOnOrder;

    protected AbstractQuery() {
        parameter = this;
    }

    protected AbstractQuery(CommandExecutor commandExecutor) {
        this.commandExecutor = commandExecutor;
    }

    public AbstractQuery(CommandContext commandContext) {
        this.commandContext = commandContext;
    }

    // To be used by custom queries
    public AbstractQuery(ManagementService managementService) {
        this(((ManagementServiceImpl) managementService).getCommandExecutor());
    }

    public AbstractQuery<T, U> setCommandExecutor(CommandExecutor commandExecutor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    @Override
    public T orderBy(QueryProperty property) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public T orderBy(QueryProperty property, NullHandlingOnOrder nullHandlingOnOrder) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public T asc() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public T desc() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public T direction(Direction direction) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void checkQueryOk() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public U singleResult() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public List<U> list() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public List<U> listPage(int firstResult, int maxResults) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long count() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Object execute(CommandContext commandContext) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public abstract long executeCount(CommandContext commandContext);

    /**
     * Executes the actual query to retrieve the list of results.
     *
     * @param page
     *          used if the results must be paged. If null, no paging will be applied.
     */
    public abstract List<U> executeList(CommandContext commandContext, Page page);

    public U executeSingleResult(CommandContext commandContext) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void addOrder(String column, String sortOrder, NullHandlingOnOrder nullHandlingOnOrder) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getOrderBy() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getOrderByColumns() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getDatabaseType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setDatabaseType(String databaseType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private boolean isMysqlOrCompatible(String databaseType) {
        return (ProcessEngineConfigurationImpl.DATABASE_TYPE_MYSQL.equals(databaseType) || ProcessEngineConfigurationImpl.DATABASE_TYPE_MARIADB.equals(databaseType));
    }
}
