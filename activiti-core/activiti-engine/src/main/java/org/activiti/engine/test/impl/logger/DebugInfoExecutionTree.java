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
import java.util.List;
import org.slf4j.Logger;

/**
 */
public class DebugInfoExecutionTree {

    protected DebugInfoExecutionTreeNode processInstance;

    public DebugInfoExecutionTreeNode getProcessInstance() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setProcessInstance(DebugInfoExecutionTreeNode processInstance) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static class DebugInfoExecutionTreeNode {

        protected String id;

        protected String processDefinitionId;

        protected String activityId;

        protected String activityName;

        protected DebugInfoExecutionTreeNode parentNode;

        protected List<DebugInfoExecutionTreeNode> childNodes = new ArrayList<DebugInfoExecutionTreeNode>();

        /* See http://stackoverflow.com/questions/4965335/how-to-print-binary-tree-diagram */
        public void print(Logger logger) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        protected void print(Logger logger, String prefix, boolean isTail) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        protected String getCurrentFlowElementInfo() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public String getId() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void setId(String id) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public String getProcessDefinitionId() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void setProcessDefinitionId(String processDefinitionId) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public String getActivityId() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void setActivityId(String activityId) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public String getActivityName() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void setActivityName(String activityName) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public DebugInfoExecutionTreeNode getParentNode() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void setParentNode(DebugInfoExecutionTreeNode parentNode) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public List<DebugInfoExecutionTreeNode> getChildNodes() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void setChildNodes(List<DebugInfoExecutionTreeNode> childNodes) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
