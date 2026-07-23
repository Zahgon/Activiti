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
import org.activiti.core.el.juel.tree.Bindings;

public class AstDot extends AstProperty {

    protected final String property;

    public AstDot(AstNode base, String property, boolean lvalue) {
        this(base, property, lvalue, false);
    }

    public AstDot(AstNode base, String property, boolean lvalue, boolean ignoreReturnType) {
        super(base, lvalue, true, ignoreReturnType);
        this.property = property;
    }

    @Override
    protected String getProperty(Bindings bindings, ELContext context) throws ELException {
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

    public int getCardinality() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
