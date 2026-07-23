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
package org.activiti.engine.test.profiler;

import java.util.HashMap;
import java.util.Map;

/**
 */
public class CommandExecutionResult {

    protected String commandFqn;

    protected long totalTimeInMs;

    protected long databaseTimeInMs;

    protected Map<String, Long> dbSelects = new HashMap<String, Long>();

    protected Map<String, Long> dbInserts = new HashMap<String, Long>();

    protected Map<String, Long> dbUpdates = new HashMap<String, Long>();

    protected Map<String, Long> dbDeletes = new HashMap<String, Long>();

    public String getCommandFqn() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setCommandFqn(String commandFqn) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getTotalTimeInMs() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setTotalTimeInMs(long totalTimeInMs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getDatabaseTimeInMs() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setDatabaseTimeInMs(long databaseTimeInMs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addDatabaseTime(long time) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<String, Long> getDbSelects() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addDbSelect(String select) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setDbSelects(Map<String, Long> dbSelects) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<String, Long> getDbInserts() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addDbInsert(String insert) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setDbInserts(Map<String, Long> dbInserts) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<String, Long> getDbUpdates() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addDbUpdate(String update) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setDbUpdates(Map<String, Long> dbUpdates) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<String, Long> getDbDeletes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addDbDelete(String delete) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setDbDeletes(Map<String, Long> dbDeletes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
