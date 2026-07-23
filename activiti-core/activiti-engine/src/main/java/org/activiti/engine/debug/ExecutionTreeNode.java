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
import org.activiti.bpmn.model.FlowElement;
import org.activiti.bpmn.model.SequenceFlow;
import org.activiti.engine.impl.persistence.entity.ExecutionEntity;

/**
 */
public class ExecutionTreeNode implements Iterable<ExecutionTreeNode> {

    protected ExecutionEntity executionEntity;

    protected ExecutionTreeNode parent;

    protected List<ExecutionTreeNode> children;

    public ExecutionTreeNode(ExecutionEntity executionEntity) {
        this.executionEntity = executionEntity;
    }

    public ExecutionEntity getExecutionEntity() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setExecutionEntity(ExecutionEntity executionEntity) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ExecutionTreeNode getParent() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setParent(ExecutionTreeNode parent) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<ExecutionTreeNode> getChildren() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setChildren(List<ExecutionTreeNode> children) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Iterator<ExecutionTreeNode> iterator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ExecutionTreeBfsIterator leafsFirstIterator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /* See http://stackoverflow.com/questions/4965335/how-to-print-binary-tree-diagram */
    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void internalToString(StringBuilder strb, String prefix, boolean isTail) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected String getCurrentFlowElementId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
