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
import java.math.BigDecimal;
import java.math.BigInteger;

/**
 * Arithmetic Operations as specified in chapter 1.7.
 *
 * @author Christoph Beck
 */
public class NumberOperations {

    private static final Long LONG_ZERO = Long.valueOf(0L);

    private static final boolean isDotEe(String value) {
        int length = value.length();
        for (int i = 0; i < length; i++) {
            switch(value.charAt(i)) {
                case '.':
                case 'E':
                case 'e':
                    return true;
            }
        }
        return false;
    }

    private static final boolean isDotEe(Object value) {
        return value instanceof String && isDotEe((String) value);
    }

    private static final boolean isFloatOrDouble(Object value) {
        return value instanceof Float || value instanceof Double;
    }

    private static final boolean isFloatOrDoubleOrDotEe(Object value) {
        return isFloatOrDouble(value) || isDotEe(value);
    }

    private static final boolean isBigDecimalOrBigInteger(Object value) {
        return value instanceof BigDecimal || value instanceof BigInteger;
    }

    private static final boolean isBigDecimalOrFloatOrDoubleOrDotEe(Object value) {
        return value instanceof BigDecimal || isFloatOrDoubleOrDotEe(value);
    }

    public static final Number add(TypeConverter converter, Object o1, Object o2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static final Number sub(TypeConverter converter, Object o1, Object o2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static final Number mul(TypeConverter converter, Object o1, Object o2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static final Number div(TypeConverter converter, Object o1, Object o2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static final Number mod(TypeConverter converter, Object o1, Object o2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static final Number neg(TypeConverter converter, Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
