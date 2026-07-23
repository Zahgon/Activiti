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

import static java.util.Collections.singletonList;
import static java.util.Collections.unmodifiableList;
import java.util.ArrayList;
import java.util.List;
import javax.script.ScriptEngine;
import javax.script.ScriptEngineFactory;

/**
 * Factory to create {@link JuelScriptEngine}s.
 */
public class JuelScriptEngineFactory implements ScriptEngineFactory {

    private static List<String> names;

    private static List<String> extensions;

    private static List<String> mimeTypes;

    static {
        names = singletonList("juel");
        extensions = names;
        mimeTypes = unmodifiableList(new ArrayList<String>(0));
    }

    public String getEngineName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getEngineVersion() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<String> getExtensions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getLanguageName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getLanguageVersion() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getMethodCallSyntax(String obj, String method, String... arguments) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<String> getMimeTypes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<String> getNames() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getOutputStatement(String toDisplay) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getParameter(String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getProgram(String... statements) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ScriptEngine getScriptEngine() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
