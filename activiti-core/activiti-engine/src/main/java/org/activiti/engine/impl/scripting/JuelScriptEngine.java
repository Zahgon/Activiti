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
package org.activiti.engine.impl.scripting;

import jakarta.el.ArrayELResolver;
import jakarta.el.BeanELResolver;
import jakarta.el.CompositeELResolver;
import jakarta.el.ELContext;
import jakarta.el.ELException;
import jakarta.el.ELResolver;
import jakarta.el.ExpressionFactory;
import jakarta.el.FunctionMapper;
import jakarta.el.ListELResolver;
import jakarta.el.MapELResolver;
import jakarta.el.ResourceBundleELResolver;
import jakarta.el.ValueExpression;
import jakarta.el.VariableMapper;
import java.io.IOException;
import java.io.Reader;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import javax.script.AbstractScriptEngine;
import javax.script.Bindings;
import javax.script.Compilable;
import javax.script.CompiledScript;
import javax.script.ScriptContext;
import javax.script.ScriptEngine;
import javax.script.ScriptEngineFactory;
import javax.script.ScriptException;
import javax.script.SimpleBindings;
import org.activiti.core.el.ELResolverReflectionBlockerDecorator;
import org.activiti.engine.ActivitiException;
import org.activiti.engine.impl.bpmn.data.ItemInstance;
import org.activiti.engine.impl.el.CustomMapperJsonNodeELResolver;
import org.activiti.engine.impl.el.DynamicBeanPropertyELResolver;
import org.activiti.engine.impl.util.ReflectUtil;

/**
 * ScriptEngine that used JUEL for script evaluation and compilation (JSR-223).
 *
 * Uses EL 1.1 if available, to resolve expressions. Otherwise it reverts to EL 1.0, using {@link ExpressionFactory}.
 */
public class JuelScriptEngine extends AbstractScriptEngine implements Compilable {

    private ScriptEngineFactory scriptEngineFactory;

    private ExpressionFactory expressionFactory;

    public JuelScriptEngine(ScriptEngineFactory scriptEngineFactory) {
        this.scriptEngineFactory = scriptEngineFactory;
        // Resolve the ExpressionFactory
        expressionFactory = ExpressionFactory.newInstance();
    }

    public JuelScriptEngine() {
        this(null);
    }

    public CompiledScript compile(String script) throws ScriptException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CompiledScript compile(Reader reader) throws ScriptException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Object eval(String script, ScriptContext scriptContext) throws ScriptException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Object eval(Reader reader, ScriptContext scriptContext) throws ScriptException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ScriptEngineFactory getFactory() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Bindings createBindings() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Object evaluateExpression(ValueExpression expr, ScriptContext ctx) throws ScriptException {
        try {
            return expr.getValue(createElContext(ctx));
        } catch (ELException elexp) {
            throw new ScriptException(elexp);
        }
    }

    private ELResolver createElResolver() {
        CompositeELResolver compositeResolver = new CompositeELResolver();
        compositeResolver.add(new ArrayELResolver());
        compositeResolver.add(new ListELResolver());
        compositeResolver.add(new MapELResolver());
        compositeResolver.add(new CustomMapperJsonNodeELResolver());
        compositeResolver.add(new ResourceBundleELResolver());
        compositeResolver.add(new DynamicBeanPropertyELResolver(ItemInstance.class, "getFieldValue", "setFieldValue"));
        compositeResolver.add(new ELResolverReflectionBlockerDecorator(new BeanELResolver()));
        return compositeResolver;
    }

    private String readFully(Reader reader) throws ScriptException {
        char[] array = new char[8192];
        StringBuilder strBuffer = new StringBuilder();
        int count;
        try {
            while ((count = reader.read(array, 0, array.length)) > 0) {
                strBuffer.append(array, 0, count);
            }
        } catch (IOException exp) {
            throw new ScriptException(exp);
        }
        return strBuffer.toString();
    }

    private ValueExpression parse(String script, ScriptContext scriptContext) throws ScriptException {
        try {
            return expressionFactory.createValueExpression(createElContext(scriptContext), script, Object.class);
        } catch (ELException ele) {
            throw new ScriptException(ele);
        }
    }

    private ELContext createElContext(final ScriptContext scriptCtx) {
        // Check if the ELContext is already stored on the ScriptContext
        Object existingELCtx = scriptCtx.getAttribute("elcontext");
        if (existingELCtx instanceof ELContext) {
            return (ELContext) existingELCtx;
        }
        scriptCtx.setAttribute("context", scriptCtx, ScriptContext.ENGINE_SCOPE);
        // Built-in function are added to ScriptCtx
        scriptCtx.setAttribute("out:print", getPrintMethod(), ScriptContext.ENGINE_SCOPE);
        SecurityManager securityManager = null;
        if (securityManager == null) {
            scriptCtx.setAttribute("lang:import", getImportMethod(), ScriptContext.ENGINE_SCOPE);
        }
        ELContext elContext = new ELContext() {

            ELResolver resolver = createElResolver();

            VariableMapper varMapper = new ScriptContextVariableMapper(scriptCtx);

            FunctionMapper funcMapper = new ScriptContextFunctionMapper(scriptCtx);

            @Override
            public ELResolver getELResolver() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            @Override
            public VariableMapper getVariableMapper() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            @Override
            public FunctionMapper getFunctionMapper() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        };
        // Store the elcontext in the scriptContext to be able to reuse
        scriptCtx.setAttribute("elcontext", elContext, ScriptContext.ENGINE_SCOPE);
        return elContext;
    }

    private static Method getPrintMethod() {
        try {
            return JuelScriptEngine.class.getMethod("print", new Class[] { Object.class });
        } catch (Exception exp) {
            // Will never occur
            return null;
        }
    }

    public static void print(Object object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static Method getImportMethod() {
        try {
            return JuelScriptEngine.class.getMethod("importFunctions", new Class[] { ScriptContext.class, String.class, Object.class });
        } catch (Exception exp) {
            // Will never occur
            return null;
        }
    }

    public static void importFunctions(ScriptContext ctx, String namespace, Object obj) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Class representing a compiled script using JUEL.
     */
    private class JuelCompiledScript extends CompiledScript {

        private ValueExpression valueExpression;

        JuelCompiledScript(ValueExpression valueExpression) {
            this.valueExpression = valueExpression;
        }

        public ScriptEngine getEngine() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Object eval(ScriptContext ctx) throws ScriptException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * ValueMapper that uses the ScriptContext to get variable values or value expressions.
     */
    private class ScriptContextVariableMapper extends VariableMapper {

        private ScriptContext scriptContext;

        ScriptContextVariableMapper(ScriptContext scriptCtx) {
            this.scriptContext = scriptCtx;
        }

        @Override
        public ValueExpression resolveVariable(String variableName) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public ValueExpression setVariable(String name, ValueExpression value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * FunctionMapper that uses the ScriptContext to resolve functions in EL.
     */
    private class ScriptContextFunctionMapper extends FunctionMapper {

        private ScriptContext scriptContext;

        ScriptContextFunctionMapper(ScriptContext ctx) {
            this.scriptContext = ctx;
        }

        private String getFullFunctionName(String prefix, String localName) {
            return prefix + ":" + localName;
        }

        @Override
        public Method resolveFunction(String prefix, String localName) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
