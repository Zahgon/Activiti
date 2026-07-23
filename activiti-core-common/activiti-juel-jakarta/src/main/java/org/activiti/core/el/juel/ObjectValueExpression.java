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
package org.activiti.core.el.juel;

import jakarta.el.ELContext;
import jakarta.el.ELException;
import jakarta.el.ValueExpression;
import org.activiti.core.el.juel.misc.LocalMessages;
import org.activiti.core.el.juel.misc.TypeConverter;

/**
 * Object wrapper expression.
 *
 * @author Christoph Beck
 */
public final class ObjectValueExpression extends ValueExpression {

    private static final long serialVersionUID = 1L;

    private final TypeConverter converter;

    private final Object object;

    private final Class<?> type;

    /**
     * Wrap an object into a value expression.
     * @param converter type converter
     * @param object the object to wrap
     * @param type the expected type this object will be coerced in {@link #getValue(ELContext)}.
     */
    public ObjectValueExpression(TypeConverter converter, Object object, Class<?> type) {
        super();
        this.converter = converter;
        this.object = object;
        this.type = type;
        if (type == null) {
            throw new NullPointerException(LocalMessages.get("error.value.notype"));
        }
    }

    @Override
    public boolean equals(Object obj) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Object getValue(ELContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getExpressionString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isLiteralText() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Class<?> getType(ELContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isReadOnly(ELContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setValue(ELContext context, Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Class<?> getExpectedType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
