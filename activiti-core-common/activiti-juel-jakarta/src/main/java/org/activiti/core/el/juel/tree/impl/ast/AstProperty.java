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
package org.activiti.core.el.juel.tree.impl.ast;

import jakarta.el.ELContext;
import jakarta.el.ELException;
import jakarta.el.MethodInfo;
import jakarta.el.MethodNotFoundException;
import jakarta.el.PropertyNotFoundException;
import jakarta.el.ValueReference;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import org.activiti.core.el.juel.misc.LocalMessages;
import org.activiti.core.el.juel.tree.Bindings;

public abstract class AstProperty extends AstNode {

    protected final AstNode prefix;

    protected final boolean lvalue;

    // allow null as property value?
    protected final boolean strict;

    protected final boolean ignoreReturnType;

    public AstProperty(AstNode prefix, boolean lvalue, boolean strict) {
        this(prefix, lvalue, strict, false);
    }

    public AstProperty(AstNode prefix, boolean lvalue, boolean strict, boolean ignoreReturnType) {
        this.prefix = prefix;
        this.lvalue = lvalue;
        this.strict = strict;
        this.ignoreReturnType = ignoreReturnType;
    }

    protected abstract Object getProperty(Bindings bindings, ELContext context) throws ELException;

    protected AstNode getPrefix() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ValueReference getValueReference(Bindings bindings, ELContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Object eval(Bindings bindings, ELContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final boolean isLiteralText() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final boolean isLeftValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isMethodInvocation() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Class<?> getType(Bindings bindings, ELContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isReadOnly(Bindings bindings, ELContext context) throws ELException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setValue(Bindings bindings, ELContext context, Object value) throws ELException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected Method findMethod(String name, Class<?> clazz, Class<?> returnType, Class<?>[] paramTypes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public MethodInfo getMethodInfo(Bindings bindings, ELContext context, Class<?> returnType, Class<?>[] paramTypes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Object invoke(Bindings bindings, ELContext context, Class<?> returnType, Class<?>[] paramTypes, Object[] paramValues) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public AstNode getChild(int i) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
