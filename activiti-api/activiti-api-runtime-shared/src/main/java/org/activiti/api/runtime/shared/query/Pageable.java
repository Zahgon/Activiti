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
package org.activiti.api.runtime.shared.query;

public class Pageable {

    private int startIndex;

    private int maxItems;

    private Order order;

    private Pageable(int startIndex, int maxItems, Order order) {
        this.startIndex = startIndex;
        this.maxItems = maxItems;
        this.order = order;
    }

    public static Pageable of(int startIndex, int maxItems) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Pageable of(int startIndex, int maxItems, Order order) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getStartIndex() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getMaxItems() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Order getOrder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
