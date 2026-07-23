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
import jakarta.el.ValueReference;
import org.activiti.core.el.juel.misc.LocalMessages;
import org.activiti.core.el.juel.tree.Bindings;

/**
 * @author Christoph Beck
 */
public abstract class AstRightValue extends AstNode {

    public final boolean isLiteralText() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Class<?> getType(Bindings bindings, ELContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final boolean isReadOnly(Bindings bindings, ELContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final void setValue(Bindings bindings, ELContext context, Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final MethodInfo getMethodInfo(Bindings bindings, ELContext context, Class<?> returnType, Class<?>[] paramTypes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Object invoke(Bindings bindings, ELContext context, Class<?> returnType, Class<?>[] paramTypes, Object[] paramValues) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final boolean isLeftValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isMethodInvocation() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final ValueReference getValueReference(Bindings bindings, ELContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
