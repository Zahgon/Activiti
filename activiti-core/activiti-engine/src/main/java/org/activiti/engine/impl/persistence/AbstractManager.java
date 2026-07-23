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
package org.activiti.engine.impl.persistence;

import org.activiti.engine.delegate.event.ActivitiEventDispatcher;
import org.activiti.engine.impl.asyncexecutor.AsyncExecutor;
import org.activiti.engine.impl.asyncexecutor.JobManager;
import org.activiti.engine.impl.cfg.ProcessEngineConfigurationImpl;
import org.activiti.engine.impl.context.Context;
import org.activiti.engine.impl.history.HistoryManager;
import org.activiti.engine.impl.interceptor.CommandContext;
import org.activiti.engine.impl.interceptor.CommandExecutor;
import org.activiti.engine.impl.persistence.entity.AttachmentEntityManager;
import org.activiti.engine.impl.persistence.entity.ByteArrayEntityManager;
import org.activiti.engine.impl.persistence.entity.CommentEntityManager;
import org.activiti.engine.impl.persistence.entity.DeadLetterJobEntityManager;
import org.activiti.engine.impl.persistence.entity.DeploymentEntityManager;
import org.activiti.engine.impl.persistence.entity.EventSubscriptionEntityManager;
import org.activiti.engine.impl.persistence.entity.ExecutionEntityManager;
import org.activiti.engine.impl.persistence.entity.HistoricActivityInstanceEntityManager;
import org.activiti.engine.impl.persistence.entity.HistoricDetailEntityManager;
import org.activiti.engine.impl.persistence.entity.HistoricIdentityLinkEntityManager;
import org.activiti.engine.impl.persistence.entity.HistoricProcessInstanceEntityManager;
import org.activiti.engine.impl.persistence.entity.HistoricTaskInstanceEntityManager;
import org.activiti.engine.impl.persistence.entity.HistoricVariableInstanceEntityManager;
import org.activiti.engine.impl.persistence.entity.IdentityLinkEntityManager;
import org.activiti.engine.impl.persistence.entity.JobEntityManager;
import org.activiti.engine.impl.persistence.entity.ModelEntityManager;
import org.activiti.engine.impl.persistence.entity.ProcessDefinitionEntityManager;
import org.activiti.engine.impl.persistence.entity.ProcessDefinitionInfoEntityManager;
import org.activiti.engine.impl.persistence.entity.ResourceEntityManager;
import org.activiti.engine.impl.persistence.entity.SuspendedJobEntityManager;
import org.activiti.engine.impl.persistence.entity.TaskEntityManager;
import org.activiti.engine.impl.persistence.entity.TimerJobEntityManager;
import org.activiti.engine.impl.persistence.entity.VariableInstanceEntityManager;
import org.activiti.engine.runtime.Clock;

/**
 */
public abstract class AbstractManager {

    protected ProcessEngineConfigurationImpl processEngineConfiguration;

    public AbstractManager(ProcessEngineConfigurationImpl processEngineConfiguration) {
        this.processEngineConfiguration = processEngineConfiguration;
    }

    // Command scoped
    protected CommandContext getCommandContext() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected <T> T getSession(Class<T> sessionClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // Engine scoped
    protected ProcessEngineConfigurationImpl getProcessEngineConfiguration() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected CommandExecutor getCommandExecutor() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected Clock getClock() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected AsyncExecutor getAsyncExecutor() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected ActivitiEventDispatcher getEventDispatcher() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected HistoryManager getHistoryManager() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected JobManager getJobManager() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected DeploymentEntityManager getDeploymentEntityManager() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected ResourceEntityManager getResourceEntityManager() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected ByteArrayEntityManager getByteArrayEntityManager() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected ProcessDefinitionEntityManager getProcessDefinitionEntityManager() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected ProcessDefinitionInfoEntityManager getProcessDefinitionInfoEntityManager() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected ModelEntityManager getModelEntityManager() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected ExecutionEntityManager getExecutionEntityManager() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected TaskEntityManager getTaskEntityManager() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected IdentityLinkEntityManager getIdentityLinkEntityManager() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected EventSubscriptionEntityManager getEventSubscriptionEntityManager() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected VariableInstanceEntityManager getVariableInstanceEntityManager() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected JobEntityManager getJobEntityManager() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected TimerJobEntityManager getTimerJobEntityManager() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected SuspendedJobEntityManager getSuspendedJobEntityManager() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected DeadLetterJobEntityManager getDeadLetterJobEntityManager() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected HistoricProcessInstanceEntityManager getHistoricProcessInstanceEntityManager() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected HistoricDetailEntityManager getHistoricDetailEntityManager() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected HistoricActivityInstanceEntityManager getHistoricActivityInstanceEntityManager() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected HistoricVariableInstanceEntityManager getHistoricVariableInstanceEntityManager() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected HistoricTaskInstanceEntityManager getHistoricTaskInstanceEntityManager() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected HistoricIdentityLinkEntityManager getHistoricIdentityLinkEntityManager() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected AttachmentEntityManager getAttachmentEntityManager() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected CommentEntityManager getCommentEntityManager() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
