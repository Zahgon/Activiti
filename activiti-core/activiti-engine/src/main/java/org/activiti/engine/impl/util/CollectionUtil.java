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
package org.activiti.engine.impl.util;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import org.activiti.engine.ActivitiIllegalArgumentException;

/**
 * helper/convenience methods for working with collections.
 */
public class CollectionUtil {

    // No need to instantiate
    private CollectionUtil() {
    }

    public static Map<String, Object> singletonMap(String key, Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Map<String, Object> map(Object... objects) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> Map<String, T> mapOfClass(Class<T> clazz, Object... objects) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isEmpty(Collection<?> collection) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isNotEmpty(Collection<?> collection) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
