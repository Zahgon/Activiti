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
import org.activiti.core.el.juel.misc.LocalMessages;
import org.activiti.core.el.juel.tree.Bindings;
import org.activiti.core.el.juel.tree.Node;

public class AstMethod extends AstNode {

    private final AstProperty property;

    private final AstParameters params;

    public AstMethod(AstProperty property, AstParameters params) {
        this.property = property;
        this.params = params;
    }

    public boolean isLiteralText() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Class<?> getType(Bindings bindings, ELContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isReadOnly(Bindings bindings, ELContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setValue(Bindings bindings, ELContext context, Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public MethodInfo getMethodInfo(Bindings bindings, ELContext context, Class<?> returnType, Class<?>[] paramTypes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isLeftValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isMethodInvocation() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final ValueReference getValueReference(Bindings bindings, ELContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void appendStructure(StringBuilder builder, Bindings bindings) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected Object eval(Bindings bindings, ELContext context, boolean answerNullIfBaseIsNull) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Object eval(Bindings bindings, ELContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Object invoke(Bindings bindings, ELContext context, Class<?> returnType, Class<?>[] paramTypes, Object[] paramValues) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getCardinality() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Node getChild(int i) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
