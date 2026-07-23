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
package org.activiti.engine.impl.persistence.entity;

import org.activiti.engine.ActivitiException;
import org.activiti.engine.api.internal.Internal;
import org.activiti.engine.delegate.event.ActivitiEventType;
import org.activiti.engine.delegate.event.impl.ActivitiEventBuilder;
import org.activiti.engine.impl.context.Context;

/**
 * Contains a predefined set of states for process definitions and process instances
 */
@Internal
public interface SuspensionState {

    SuspensionState ACTIVE = new SuspensionStateImpl(1, "active");

    SuspensionState SUSPENDED = new SuspensionStateImpl(2, "suspended");

    int getStateCode();

    // default implementation ///////////////////////////////////////////////////
    static class SuspensionStateImpl implements SuspensionState {

        public final int stateCode;

        protected final String name;

        public SuspensionStateImpl(int suspensionCode, String string) {
            this.stateCode = suspensionCode;
            this.name = string;
        }

        public int getStateCode() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public int hashCode() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean equals(Object obj) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public String toString() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    // helper class /////////////////////////////////////////
    public static class SuspensionStateUtil {

        public static void setSuspensionState(ProcessDefinitionEntity processDefinitionEntity, SuspensionState state) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static void setSuspensionState(ExecutionEntity executionEntity, SuspensionState state) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static void setSuspensionState(TaskEntity taskEntity, SuspensionState state) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        protected static void dispatchStateChangeEvent(Object entity, SuspensionState state) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
