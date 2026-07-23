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
package org.activiti.spring;

import java.util.ArrayList;
import java.util.Collection;
import javax.sql.DataSource;
import org.activiti.api.runtime.shared.identity.UserGroupManager;
import org.activiti.core.common.spring.project.ApplicationUpgradeContextService;
import org.activiti.engine.ActivitiException;
import org.activiti.engine.ProcessEngine;
import org.activiti.engine.ProcessEngineConfiguration;
import org.activiti.engine.ProcessEngines;
import org.activiti.engine.impl.cfg.ProcessEngineConfigurationImpl;
import org.activiti.engine.impl.cfg.StandaloneProcessEngineConfiguration;
import org.activiti.engine.impl.interceptor.CommandConfig;
import org.activiti.engine.impl.interceptor.CommandInterceptor;
import org.activiti.engine.impl.variable.EntityManagerSession;
import org.activiti.spring.autodeployment.*;
import org.springframework.beans.BeansException;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;
import org.springframework.core.io.Resource;
import org.springframework.jdbc.datasource.TransactionAwareDataSourceProxy;
import org.springframework.transaction.PlatformTransactionManager;

public class SpringProcessEngineConfiguration extends ProcessEngineConfigurationImpl implements ApplicationContextAware {

    protected PlatformTransactionManager transactionManager;

    protected String deploymentName = "SpringAutoDeployment";

    protected Resource[] deploymentResources = new Resource[0];

    protected String deploymentMode = "default";

    protected ApplicationContext applicationContext;

    protected Integer transactionSynchronizationAdapterOrder = null;

    private Collection<AutoDeploymentStrategy> deploymentStrategies = new ArrayList<>();

    private DefaultAutoDeploymentStrategy defaultAutoDeploymentStrategy;

    public SpringProcessEngineConfiguration() {
        this(null);
    }

    public SpringProcessEngineConfiguration(ApplicationUpgradeContextService applicationUpgradeContextService) {
        this.transactionsExternallyManaged = true;
        defaultAutoDeploymentStrategy = new DefaultAutoDeploymentStrategy(applicationUpgradeContextService);
        deploymentStrategies.add(defaultAutoDeploymentStrategy);
        deploymentStrategies.add(new SingleResourceAutoDeploymentStrategy(applicationUpgradeContextService));
        deploymentStrategies.add(new ResourceParentFolderAutoDeploymentStrategy(applicationUpgradeContextService));
        deploymentStrategies.add(new FailOnNoProcessAutoDeploymentStrategy(applicationUpgradeContextService));
        deploymentStrategies.add(new NeverFailAutoDeploymentStrategy(applicationUpgradeContextService));
        deploymentStrategies.add(new NoneAutoDeploymentStrategy(applicationUpgradeContextService));
        if (applicationUpgradeContextService != null) {
            this.isRollbackDeployment = applicationUpgradeContextService.isRollbackDeployment();
        }
    }

    @Override
    public ProcessEngine buildProcessEngine() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public UserGroupManager getUserGroupManager() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setTransactionSynchronizationAdapterOrder(Integer transactionSynchronizationAdapterOrder) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void initDefaultCommandConfig() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public CommandInterceptor createTransactionInterceptor() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void initTransactionContextFactory() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void initJpa() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void autoDeployResources(ProcessEngine processEngine) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ProcessEngineConfiguration setDataSource(DataSource dataSource) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public PlatformTransactionManager getTransactionManager() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setTransactionManager(PlatformTransactionManager transactionManager) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getDeploymentName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setDeploymentName(String deploymentName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Resource[] getDeploymentResources() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setDeploymentResources(Resource[] deploymentResources) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ApplicationContext getApplicationContext() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setApplicationContext(ApplicationContext applicationContext) throws BeansException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getDeploymentMode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setDeploymentMode(String deploymentMode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected AutoDeploymentStrategy getAutoDeploymentStrategy(final String mode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
