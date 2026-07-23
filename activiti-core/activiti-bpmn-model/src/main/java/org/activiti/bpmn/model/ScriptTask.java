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

public class ScriptTask extends Task {

    protected String scriptFormat;

    protected String script;

    protected String resultVariable;

    // see
    protected boolean autoStoreVariables = false;

    // https://activiti.atlassian.net/browse/ACT-1626
    public String getScriptFormat() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setScriptFormat(String scriptFormat) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getScript() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setScript(String script) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getResultVariable() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setResultVariable(String resultVariable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isAutoStoreVariables() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setAutoStoreVariables(boolean autoStoreVariables) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ScriptTask clone() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setValues(ScriptTask otherElement) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
