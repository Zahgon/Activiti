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
package org.activiti.engine.impl.scripting;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.script.Bindings;
import javax.script.ScriptContext;
import javax.script.ScriptEngine;
import javax.script.ScriptEngineFactory;
import javax.script.ScriptEngineManager;
import javax.script.ScriptException;
import org.activiti.engine.ActivitiException;
import org.activiti.engine.delegate.VariableScope;

/**
 */
public class ScriptingEngines {

    public static final String DEFAULT_SCRIPTING_LANGUAGE = "juel";

    public static final String GROOVY_SCRIPTING_LANGUAGE = "groovy";

    private final ScriptEngineManager scriptEngineManager;

    protected ScriptBindingsFactory scriptBindingsFactory;

    protected boolean cacheScriptingEngines = true;

    protected Map<String, ScriptEngine> cachedEngines;

    public ScriptingEngines(ScriptBindingsFactory scriptBindingsFactory) {
        this(new ScriptEngineManager());
        this.scriptBindingsFactory = scriptBindingsFactory;
    }

    public ScriptingEngines(ScriptEngineManager scriptEngineManager) {
        this.scriptEngineManager = scriptEngineManager;
        cachedEngines = new HashMap<String, ScriptEngine>();
    }

    public ScriptingEngines addScriptEngineFactory(ScriptEngineFactory scriptEngineFactory) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setScriptEngineFactories(List<ScriptEngineFactory> scriptEngineFactories) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Object evaluate(String script, String language, VariableScope variableScope) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Object evaluate(String script, String language, VariableScope variableScope, boolean storeScriptVariables) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setCacheScriptingEngines(boolean cacheScriptingEngines) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isCacheScriptingEngines() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected Object evaluate(String script, String language, Bindings bindings) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected ScriptEngine getEngineByName(String language) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected Bindings createBindings(VariableScope variableScope) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected Bindings createBindings(VariableScope variableScope, boolean storeScriptVariables) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ScriptBindingsFactory getScriptBindingsFactory() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setScriptBindingsFactory(ScriptBindingsFactory scriptBindingsFactory) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
