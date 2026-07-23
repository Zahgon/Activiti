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
import java.lang.reflect.Array;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import org.activiti.core.el.juel.misc.LocalMessages;
import org.activiti.core.el.juel.tree.Bindings;
import org.activiti.core.el.juel.tree.FunctionNode;

public class AstFunction extends AstRightValue implements FunctionNode {

    private final int index;

    private final String name;

    private final AstParameters params;

    private final boolean varargs;

    public AstFunction(String name, int index, AstParameters params) {
        this(name, index, params, false);
    }

    public AstFunction(String name, int index, AstParameters params, boolean varargs) {
        this.name = name;
        this.index = index;
        this.params = params;
        this.varargs = varargs;
    }

    protected Object invoke(Bindings bindings, ELContext context, Object base, Method method) throws InvocationTargetException, IllegalAccessException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Object eval(Bindings bindings, ELContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void appendStructure(StringBuilder b, Bindings bindings) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getIndex() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isVarArgs() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getParamCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected AstNode getParam(int i) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getCardinality() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public AstNode getChild(int i) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
