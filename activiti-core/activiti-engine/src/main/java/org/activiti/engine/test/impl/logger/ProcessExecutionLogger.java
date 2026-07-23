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
package org.activiti.engine.test.impl.logger;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.activiti.engine.impl.persistence.entity.ExecutionEntity;
import org.activiti.engine.test.impl.logger.DebugInfoExecutionTree.DebugInfoExecutionTreeNode;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 */
public class ProcessExecutionLogger {

    private static final Logger logger = LoggerFactory.getLogger(ProcessExecutionLogger.class);

    protected Map<String, List<DebugInfo>> debugInfoMap = new HashMap<String, List<DebugInfo>>();

    // To avoid going to the db (and thus influencing process execution/tests), we store all encountered executions here,
    // to build up a tree representation with that information afterwards.
    protected Map<String, ExecutionEntity> createdExecutions = new HashMap<String, ExecutionEntity>();

    protected Map<String, ExecutionEntity> deletedExecutions = new HashMap<String, ExecutionEntity>();

    public ProcessExecutionLogger() {
    }

    public void addDebugInfo(AbstractDebugInfo debugInfo) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public synchronized void addDebugInfo(AbstractDebugInfo debugInfo, boolean generateExecutionTreeRepresentation) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected List<DebugInfoExecutionTree> generateExecutionTrees() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void internalPopulateExecutionTree(DebugInfoExecutionTreeNode parentNode, Map<String, List<ExecutionEntity>> parentMapping) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void logDebugInfo() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void logDebugInfo(boolean clearAfterLogging) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void clear() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void executionCreated(ExecutionEntity executionEntity) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void executionDeleted(ExecutionEntity executionEntity) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
