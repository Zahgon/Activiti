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
package org.activiti.bpmn.model;

public class AdhocSubProcess extends SubProcess {

    public static final String ORDERING_PARALLEL = "Parallel";

    public static final String ORDERING_SEQUENTIALL = "Sequential";

    protected String completionCondition;

    protected String ordering = ORDERING_PARALLEL;

    protected boolean cancelRemainingInstances = true;

    public String getCompletionCondition() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setCompletionCondition(String completionCondition) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getOrdering() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setOrdering(String ordering) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasParallelOrdering() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasSequentialOrdering() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isCancelRemainingInstances() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setCancelRemainingInstances(boolean cancelRemainingInstances) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
