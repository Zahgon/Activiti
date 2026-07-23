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
package org.activiti.engine.impl;

import java.io.Serializable;
import java.util.Date;
import java.util.List;
import org.activiti.engine.ActivitiIllegalArgumentException;
import org.activiti.engine.impl.context.Context;
import org.activiti.engine.impl.interceptor.CommandContext;
import org.activiti.engine.impl.interceptor.CommandExecutor;
import org.activiti.engine.runtime.Job;
import org.activiti.engine.runtime.SuspendedJobQuery;

/**
 */
public class SuspendedJobQueryImpl extends AbstractQuery<SuspendedJobQuery, Job> implements SuspendedJobQuery, Serializable {

    private static final long serialVersionUID = 1L;

    protected String id;

    protected String processInstanceId;

    protected String executionId;

    protected String processDefinitionId;

    protected boolean retriesLeft;

    protected boolean executable;

    protected boolean onlyTimers;

    protected boolean onlyMessages;

    protected Date duedateHigherThan;

    protected Date duedateLowerThan;

    protected Date duedateHigherThanOrEqual;

    protected Date duedateLowerThanOrEqual;

    protected boolean withException;

    protected String exceptionMessage;

    protected String tenantId;

    protected String tenantIdLike;

    protected boolean withoutTenantId;

    protected boolean noRetriesLeft;

    public SuspendedJobQueryImpl() {
    }

    public SuspendedJobQueryImpl(CommandContext commandContext) {
        super(commandContext);
    }

    public SuspendedJobQueryImpl(CommandExecutor commandExecutor) {
        super(commandExecutor);
    }

    public SuspendedJobQueryImpl jobId(String jobId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SuspendedJobQueryImpl processInstanceId(String processInstanceId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SuspendedJobQueryImpl processDefinitionId(String processDefinitionId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SuspendedJobQueryImpl executionId(String executionId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SuspendedJobQueryImpl withRetriesLeft() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SuspendedJobQueryImpl executable() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SuspendedJobQueryImpl timers() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SuspendedJobQueryImpl messages() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SuspendedJobQueryImpl duedateHigherThan(Date date) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SuspendedJobQueryImpl duedateLowerThan(Date date) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SuspendedJobQueryImpl duedateHigherThen(Date date) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SuspendedJobQueryImpl duedateHigherThenOrEquals(Date date) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SuspendedJobQueryImpl duedateLowerThen(Date date) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SuspendedJobQueryImpl duedateLowerThenOrEquals(Date date) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SuspendedJobQueryImpl noRetriesLeft() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SuspendedJobQueryImpl withException() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SuspendedJobQueryImpl exceptionMessage(String exceptionMessage) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SuspendedJobQueryImpl jobTenantId(String tenantId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SuspendedJobQueryImpl jobTenantIdLike(String tenantIdLike) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SuspendedJobQueryImpl jobWithoutTenantId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // sorting //////////////////////////////////////////
    public SuspendedJobQuery orderByJobDuedate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SuspendedJobQuery orderByExecutionId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SuspendedJobQuery orderByJobId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SuspendedJobQuery orderByProcessInstanceId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SuspendedJobQuery orderByJobRetries() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SuspendedJobQuery orderByTenantId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // results //////////////////////////////////////////
    public long executeCount(CommandContext commandContext) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<Job> executeList(CommandContext commandContext, Page page) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // getters //////////////////////////////////////////
    public String getProcessInstanceId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getExecutionId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean getRetriesLeft() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean getExecutable() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Date getNow() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isWithException() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getExceptionMessage() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getTenantId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getTenantIdLike() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isWithoutTenantId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static long getSerialversionuid() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getProcessDefinitionId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isOnlyTimers() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isOnlyMessages() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Date getDuedateHigherThan() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Date getDuedateLowerThan() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Date getDuedateHigherThanOrEqual() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Date getDuedateLowerThanOrEqual() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isNoRetriesLeft() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
