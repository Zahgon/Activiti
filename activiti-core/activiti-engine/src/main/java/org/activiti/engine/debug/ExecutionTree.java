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
package org.activiti.engine.debug;

import java.util.Iterator;
import java.util.List;
import org.activiti.engine.impl.persistence.entity.ExecutionEntity;

/**
 */
public class ExecutionTree implements Iterable<ExecutionTreeNode> {

    protected ExecutionTreeNode root;

    public ExecutionTree() {
    }

    public ExecutionTreeNode getRoot() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setRoot(ExecutionTreeNode root) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ExecutionTreeNode getTreeNode(String executionId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected ExecutionTreeNode getTreeNode(String executionId, ExecutionTreeNode currentNode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Iterator<ExecutionTreeNode> iterator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ExecutionTreeBfsIterator bfsIterator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ExecutionTreeBfsIterator leafsFirstIterator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
