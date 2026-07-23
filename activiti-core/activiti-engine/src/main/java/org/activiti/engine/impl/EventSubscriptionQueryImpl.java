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
import java.util.List;
import org.activiti.engine.ActivitiIllegalArgumentException;
import org.activiti.engine.impl.interceptor.CommandContext;
import org.activiti.engine.impl.interceptor.CommandExecutor;
import org.activiti.engine.impl.persistence.entity.EventSubscriptionEntity;

/**
 */
public class EventSubscriptionQueryImpl extends AbstractQuery<EventSubscriptionQueryImpl, EventSubscriptionEntity> implements Serializable {

    private static final long serialVersionUID = 1L;

    protected String eventSubscriptionId;

    protected String eventName;

    protected String eventType;

    protected String executionId;

    protected String processInstanceId;

    protected String activityId;

    protected String tenantId;

    protected String configuration;

    public EventSubscriptionQueryImpl(CommandContext commandContext) {
        super(commandContext);
    }

    public EventSubscriptionQueryImpl(CommandExecutor commandExecutor) {
        super(commandExecutor);
    }

    public EventSubscriptionQueryImpl eventSubscriptionId(String eventSubscriptionId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public EventSubscriptionQueryImpl eventName(String eventName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public EventSubscriptionQueryImpl executionId(String executionId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public EventSubscriptionQueryImpl processInstanceId(String processInstanceId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public EventSubscriptionQueryImpl activityId(String activityId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public EventSubscriptionQueryImpl eventType(String eventType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getTenantId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public EventSubscriptionQueryImpl tenantId(String tenantId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public EventSubscriptionQueryImpl configuration(String configuration) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public EventSubscriptionQueryImpl orderByCreated() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // results //////////////////////////////////////////
    @Override
    public long executeCount(CommandContext commandContext) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<EventSubscriptionEntity> executeList(CommandContext commandContext, Page page) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // getters //////////////////////////////////////////
    public String getEventSubscriptionId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getEventName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getEventType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getExecutionId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getProcessInstanceId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getActivityId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getConfiguration() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
