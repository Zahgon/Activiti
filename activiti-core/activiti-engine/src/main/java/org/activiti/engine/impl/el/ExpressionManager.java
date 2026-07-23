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
package org.activiti.engine.impl.el;

import jakarta.el.ArrayELResolver;
import jakarta.el.BeanELResolver;
import jakarta.el.CompositeELResolver;
import jakarta.el.ELContext;
import jakarta.el.ELResolver;
import jakarta.el.ExpressionFactory;
import jakarta.el.ListELResolver;
import jakarta.el.MapELResolver;
import jakarta.el.ValueExpression;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import org.activiti.core.el.ActivitiElContext;
import org.activiti.core.el.CustomFunctionProvider;
import org.activiti.core.el.ELContextBuilder;
import org.activiti.core.el.ELResolverReflectionBlockerDecorator;
import org.activiti.core.el.ReadOnlyMapELResolver;
import org.activiti.engine.delegate.Expression;
import org.activiti.engine.delegate.VariableScope;
import org.activiti.engine.impl.bpmn.data.ItemInstance;
import org.activiti.engine.impl.persistence.entity.VariableScopeImpl;

/**
 * <p>
 * Central manager for all expressions.
 * </p>
 * <p>
 * Process parsers will use this to build expression objects that are stored in the process definitions.
 * </p>
 * <p>
 * Then also this class is used as an entry point for runtime evaluation of the expressions.
 * </p>
 */
public class ExpressionManager {

    protected ExpressionFactory expressionFactory;

    protected Map<Object, Object> beans;

    protected List<CustomFunctionProvider> customFunctionProviders;

    protected List<ELResolver> customELResolvers;

    public ExpressionManager() {
        this(null);
    }

    public ExpressionManager(boolean initFactory) {
        this(null, initFactory);
    }

    public ExpressionManager(Map<Object, Object> beans) {
        this(beans, true);
    }

    public ExpressionManager(Map<Object, Object> beans, boolean initFactory) {
        // Use the ExpressionFactoryImpl in activiti build in version of juel,
        // with parametrised method expressions enabled
        if (initFactory) {
            expressionFactory = ExpressionFactory.newInstance();
        }
        this.beans = beans;
    }

    public Expression createExpression(String expression) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setExpressionFactory(ExpressionFactory expressionFactory) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<CustomFunctionProvider> getCustomFunctionProviders() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setCustomFunctionProviders(List<CustomFunctionProvider> customFunctionProviders) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<ELResolver> getCustomELResolvers() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setCustomELResolvers(List<ELResolver> customELResolvers) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ELContext getElContext(VariableScope variableScope) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected ActivitiElContext createElContext(VariableScope variableScope) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected ELResolver createElResolver(VariableScope variableScope) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void addBeansResolver(CompositeELResolver elResolver) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void addBaseResolvers(CompositeELResolver elResolver) {
        elResolver.add(new ArrayELResolver());
        elResolver.add(new ListELResolver());
        elResolver.add(new MapELResolver());
        elResolver.add(new CustomMapperJsonNodeELResolver());
        // TODO: needs verification
        elResolver.add(new DynamicBeanPropertyELResolver(ItemInstance.class, "getFieldValue", "setFieldValue"));
        elResolver.add(new ELResolverReflectionBlockerDecorator(new BeanELResolver()));
    }

    public Map<Object, Object> getBeans() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setBeans(Map<Object, Object> beans) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ELContext getElContext(Map<String, Object> availableVariables) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
