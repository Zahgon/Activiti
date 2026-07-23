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
package org.activiti.engine.impl.persistence.entity;

import java.io.Serializable;
import java.io.UnsupportedEncodingException;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import org.activiti.engine.ActivitiException;
import org.activiti.engine.ProcessEngineConfiguration;
import org.activiti.engine.impl.db.BulkDeleteable;
import org.apache.commons.lang3.StringUtils;

/**
 * Abstract job entity class.
 */
public abstract class AbstractJobEntityImpl extends AbstractEntity implements AbstractJobEntity, BulkDeleteable, Serializable {

    private static final long serialVersionUID = 1L;

    protected Date duedate;

    protected String executionId;

    protected String processInstanceId;

    protected String processDefinitionId;

    protected boolean isExclusive = DEFAULT_EXCLUSIVE;

    protected int retries;

    protected int maxIterations;

    protected String repeat;

    protected Date endDate;

    protected String jobHandlerType;

    protected String jobHandlerConfiguration;

    protected ByteArrayRef exceptionByteArrayRef;

    protected String exceptionMessage;

    protected String tenantId = ProcessEngineConfiguration.NO_TENANT_ID;

    protected String jobType;

    public Object getPersistentState() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // getters and setters ////////////////////////////////////////////////////////
    public void setExecution(ExecutionEntity execution) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Date getDuedate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setDuedate(Date duedate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getExecutionId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setExecutionId(String executionId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getRetries() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setRetries(int retries) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getProcessInstanceId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setProcessInstanceId(String processInstanceId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isExclusive() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setExclusive(boolean isExclusive) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getProcessDefinitionId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setProcessDefinitionId(String processDefinitionId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getRepeat() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setRepeat(String repeat) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Date getEndDate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setEndDate(Date endDate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getMaxIterations() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setMaxIterations(int maxIterations) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getJobHandlerType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setJobHandlerType(String jobHandlerType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getJobHandlerConfiguration() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setJobHandlerConfiguration(String jobHandlerConfiguration) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getJobType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setJobType(String jobType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getTenantId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setTenantId(String tenantId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getExceptionStacktrace() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setExceptionStacktrace(String exception) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getExceptionMessage() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setExceptionMessage(String exceptionMessage) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ByteArrayRef getExceptionByteArrayRef() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected byte[] getUtf8Bytes(String str) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
