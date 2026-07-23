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

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 */
public class ProfileSession {

    protected String name;

    protected Date startTime;

    protected Date endTime;

    protected long totalTime;

    protected ThreadLocal<CommandExecutionResult> currentCommandExecution = new ThreadLocal<CommandExecutionResult>();

    protected Map<String, List<CommandExecutionResult>> commandExecutionResults = new HashMap<String, List<CommandExecutionResult>>();

    public ProfileSession(String name) {
        this.name = name;
        this.startTime = new Date();
    }

    public CommandExecutionResult getCurrentCommandExecution() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setCurrentCommandExecution(CommandExecutionResult commandExecutionResult) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void clearCurrentCommandExecution() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public synchronized void addCommandExecution(String classFqn, CommandExecutionResult commandExecutionResult) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setName(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Date getStartTime() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setStartTime(Date startTime) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Date getEndTime() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setEndTime(Date endTimeStamp) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getTotalTime() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setTotalTime(long totalTime) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<String, List<CommandExecutionResult>> getCommandExecutions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setCommandExecutions(Map<String, List<CommandExecutionResult>> commandExecutionResults) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<String, CommandStats> calculateSummaryStatistics() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
