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

import java.util.ArrayList;
import java.util.List;
import org.activiti.engine.ActivitiIllegalArgumentException;
import org.activiti.engine.impl.context.Context;
import org.activiti.engine.impl.interceptor.CommandContext;
import org.activiti.engine.impl.interceptor.CommandExecutor;
import org.activiti.engine.impl.variable.VariableTypes;
import org.activiti.engine.query.Query;

/**
 * Abstract query class that adds methods to query for variable values.
 */
public abstract class AbstractVariableQueryImpl<T extends Query<?, ?>, U> extends AbstractQuery<T, U> {

    private static final long serialVersionUID = 1L;

    protected List<QueryVariableValue> queryVariableValues = new ArrayList<QueryVariableValue>();

    public AbstractVariableQueryImpl() {
    }

    public AbstractVariableQueryImpl(CommandContext commandContext) {
        super(commandContext);
    }

    public AbstractVariableQueryImpl(CommandExecutor commandExecutor) {
        super(commandExecutor);
    }

    @Override
    public abstract long executeCount(CommandContext commandContext);

    @Override
    public abstract List<U> executeList(CommandContext commandContext, Page page);

    public T variableValueEquals(String name, Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    protected T variableValueEquals(String name, Object value, boolean localScope) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public T variableValueEquals(Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    protected T variableValueEquals(Object value, boolean localScope) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public T variableValueEqualsIgnoreCase(String name, String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    protected T variableValueEqualsIgnoreCase(String name, String value, boolean localScope) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public T variableValueNotEqualsIgnoreCase(String name, String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    protected T variableValueNotEqualsIgnoreCase(String name, String value, boolean localScope) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public T variableValueNotEquals(String name, Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    protected T variableValueNotEquals(String name, Object value, boolean localScope) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public T variableValueGreaterThan(String name, Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    protected T variableValueGreaterThan(String name, Object value, boolean localScope) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public T variableValueGreaterThanOrEqual(String name, Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    protected T variableValueGreaterThanOrEqual(String name, Object value, boolean localScope) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public T variableValueLessThan(String name, Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    protected T variableValueLessThan(String name, Object value, boolean localScope) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public T variableValueLessThanOrEqual(String name, Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    protected T variableValueLessThanOrEqual(String name, Object value, boolean localScope) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public T variableValueLike(String name, String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public T variableValueLikeIgnoreCase(String name, String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    protected T variableValueLike(String name, String value, boolean localScope) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    protected T variableValueLikeIgnoreCase(String name, String value, boolean localScope) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void addVariable(String name, Object value, QueryOperator operator, boolean localScope) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected boolean isBoolean(Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void ensureVariablesInitialized() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<QueryVariableValue> getQueryVariableValues() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasLocalQueryVariableValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasNonLocalQueryVariableValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
