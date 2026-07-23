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
package org.activiti.engine.impl.delegate.invocation;

import org.activiti.engine.impl.interceptor.DelegateInterceptor;

/**
 * Provides context about the invocation of usercode and handles the actual invocation
 *
 * @see DelegateInterceptor
 */
public abstract class DelegateInvocation {

    protected Object invocationResult;

    protected Object[] invocationParameters;

    public void proceed() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected abstract void invoke();

    public Object getInvocationResult() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Object[] getInvocationParameters() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * returns the target of the current invocation, ie. JavaDelegate, ValueExpression ...
     */
    public abstract Object getTarget();
}
