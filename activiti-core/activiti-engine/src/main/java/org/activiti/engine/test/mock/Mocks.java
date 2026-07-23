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
package org.activiti.engine.test.mock;

import java.util.HashMap;
import java.util.Map;

/**
 * Registry for mock objects.
 *
 * <p>
 * Usage: <code>Mocks.register("myMock", myMock);</code>
 * </p>
 *
 * <p>
 * This class lets you register mock objects that will then be used by the {@link MockElResolver}. It binds a map of mock objects to ThreadLocal. This way, the mocks can be set up independent of how
 * the process engine configuration is built.
 * </p>
 */
public class Mocks {

    private static ThreadLocal<Map<String, Object>> mockContainer = new ThreadLocal<Map<String, Object>>();

    private static Map<String, Object> getMocks() {
        Map<String, Object> mocks = mockContainer.get();
        if (mocks == null) {
            mocks = new HashMap<String, Object>();
            Mocks.mockContainer.set(mocks);
        }
        return mocks;
    }

    public static void register(String key, Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Object get(Object key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void reset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
