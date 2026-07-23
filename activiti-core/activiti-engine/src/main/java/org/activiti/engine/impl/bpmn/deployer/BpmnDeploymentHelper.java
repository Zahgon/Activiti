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
package org.activiti.engine.impl.bpmn.deployer;

import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import org.activiti.bpmn.model.BpmnModel;
import org.activiti.bpmn.model.Process;
import org.activiti.engine.ActivitiException;
import org.activiti.engine.ProcessEngineConfiguration;
import org.activiti.engine.impl.context.Context;
import org.activiti.engine.impl.interceptor.CommandContext;
import org.activiti.engine.impl.persistence.entity.DeploymentEntity;
import org.activiti.engine.impl.persistence.entity.IdentityLinkEntity;
import org.activiti.engine.impl.persistence.entity.ProcessDefinitionEntity;
import org.activiti.engine.impl.persistence.entity.ProcessDefinitionEntityManager;
import org.activiti.engine.task.IdentityLinkType;
import org.apache.commons.lang3.StringUtils;

/**
 * Methods for working with deployments.  Much of the actual work of {@link BpmnDeployer} is
 * done by orchestrating the different pieces of work this class does; by having them here,
 * we allow other deployers to make use of them.
 */
public class BpmnDeploymentHelper {

    protected TimerManager timerManager;

    protected EventSubscriptionManager eventSubscriptionManager;

    public void verifyProcessDefinitionsDoNotShareKeys(Collection<ProcessDefinitionEntity> processDefinitions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void copyDeploymentValuesToProcessDefinitions(DeploymentEntity deployment, List<ProcessDefinitionEntity> processDefinitions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setResourceNamesOnProcessDefinitions(ParsedDeployment parsedDeployment) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessDefinitionEntity getMostRecentVersionOfProcessDefinition(ProcessDefinitionEntity processDefinition) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessDefinitionEntity getPersistedInstanceOfProcessDefinition(ProcessDefinitionEntity processDefinition) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void updateTimersAndEvents(ProcessDefinitionEntity processDefinition, ProcessDefinitionEntity previousProcessDefinition, ParsedDeployment parsedDeployment) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void disableExistingStartEventSubscriptions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected enum ExpressionType {

        USER, GROUP
    }

    public void addAuthorizationsForNewProcessDefinition(Process process, ProcessDefinitionEntity processDefinition) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void addAuthorizationsFromIterator(CommandContext commandContext, List<String> expressions, ProcessDefinitionEntity processDefinition, ExpressionType expressionType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TimerManager getTimerManager() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setTimerManager(TimerManager timerManager) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public EventSubscriptionManager getEventSubscriptionManager() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setEventSubscriptionManager(EventSubscriptionManager eventSubscriptionManager) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
