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

import static java.util.Arrays.asList;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.script.Bindings;
import javax.script.SimpleScriptContext;
import org.activiti.engine.delegate.VariableScope;

/**
 */
public class ScriptBindings implements Bindings {

    /**
     * The script engine implementations put some key/value pairs into the binding.
     * This list contains those keys, such that they wouldn't be stored as process variable.
     *
     * This list contains the keywords for JUEL, Javascript and Groovy.
     */
    protected static final Set<String> UNSTORED_KEYS = new HashSet<String>(asList("out", "out:print", "lang:import", "context", "elcontext", "print", "println", "nashorn.global"));

    protected List<Resolver> scriptResolvers;

    protected VariableScope variableScope;

    protected Bindings defaultBindings;

    // By default everything is stored (backwards compatibility)
    protected boolean storeScriptVariables = true;

    public ScriptBindings(List<Resolver> scriptResolvers, VariableScope variableScope) {
        this.scriptResolvers = scriptResolvers;
        this.variableScope = variableScope;
        this.defaultBindings = new SimpleScriptContext().getBindings(SimpleScriptContext.ENGINE_SCOPE);
    }

    public ScriptBindings(List<Resolver> scriptResolvers, VariableScope variableScope, boolean storeScriptVariables) {
        this(scriptResolvers, variableScope);
        this.storeScriptVariables = storeScriptVariables;
    }

    public boolean containsKey(Object key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Object get(Object key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Object put(String name, Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Set<Map.Entry<String, Object>> entrySet() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Set<String> keySet() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int size() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Collection<Object> values() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void putAll(Map<? extends String, ? extends Object> toMerge) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Object remove(Object key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void clear() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean containsValue(Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isEmpty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addUnstoredKey(String unstoredKey) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
