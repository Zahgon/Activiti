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
package org.activiti.engine.impl.bpmn.listener;

import org.activiti.engine.delegate.DelegateTask;
import org.activiti.engine.delegate.Expression;
import org.activiti.engine.delegate.TaskListener;
import org.activiti.engine.impl.context.Context;
import org.activiti.engine.impl.scripting.ScriptingEngines;

/**
 */
public class ScriptTaskListener implements TaskListener {

    private static final long serialVersionUID = -8915149072830499057L;

    protected Expression script;

    protected Expression language;

    protected Expression resultVariable;

    protected boolean autoStoreVariables;

    public void notify(DelegateTask delegateTask) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void validateParameters() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setScript(Expression script) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setLanguage(Expression language) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setResultVariable(Expression resultVariable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setAutoStoreVariables(boolean autoStoreVariables) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
