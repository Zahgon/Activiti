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
package org.activiti.core.el.juel.misc;

import jakarta.el.ELException;
import java.beans.PropertyEditor;
import java.beans.PropertyEditorManager;
import java.math.BigDecimal;
import java.math.BigInteger;

/**
 * Type Conversions as described in EL 2.1 specification (section 1.17).
 */
public class TypeConverterImpl implements TypeConverter {

    private static final long serialVersionUID = 1L;

    protected Boolean coerceToBoolean(Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected Character coerceToCharacter(Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected BigDecimal coerceToBigDecimal(Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected BigInteger coerceToBigInteger(Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected Double coerceToDouble(Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected Float coerceToFloat(Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected Long coerceToLong(Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected Integer coerceToInteger(Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected Short coerceToShort(Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected Byte coerceToByte(Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected String coerceToString(Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    protected <T extends Enum<T>> T coerceToEnum(Object value, Class<T> type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected Object coerceStringToType(String value, Class<?> type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    protected Object coerceToType(Object value, Class<?> type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean equals(Object obj) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public <T> T convert(Object value, Class<T> type) throws ELException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
