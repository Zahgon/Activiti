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

import java.sql.Date;
import java.text.SimpleDateFormat;
import org.activiti.engine.impl.agenda.AbstractOperation;
import org.slf4j.Logger;

/**
 */
public class DebugInfoOperationExecuted extends AbstractDebugInfo {

    protected long preExecutionTime;

    protected long postExecutionTime;

    protected AbstractOperation operation;

    protected String executionId;

    protected String flowElementId;

    protected Class<?> flowElementClass;

    protected SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy/MM/dd HH:mm:ss:SSS");

    public DebugInfoOperationExecuted(AbstractOperation operation) {
        this.operation = operation;
        // Need to capture data here, as it will change when other steps are executed
        if (operation.getExecution() != null) {
            this.executionId = operation.getExecution().getId();
            if (operation.getExecution().getCurrentFlowElement() != null) {
                this.flowElementId = operation.getExecution().getCurrentFlowElement().getId();
                this.flowElementClass = operation.getExecution().getCurrentFlowElement().getClass();
            }
        }
    }

    @Override
    public void printOut(Logger logger) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void printOperationInfo(Logger logger) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getPreExecutionTime() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setPreExecutionTime(long preExecutionTime) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getPostExecutionTime() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setPostExecutionTime(long postExecutionTime) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public AbstractOperation getOperation() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setOperation(AbstractOperation operation) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getExecutionId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setExecutionId(String executionId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getFlowElementId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setFlowElementId(String flowElementId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Class<?> getFlowElementClass() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setFlowElementClass(Class<?> flowElementClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
