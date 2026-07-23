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

import jakarta.el.ELResolver;
import java.util.List;
import org.activiti.core.el.CustomFunctionProvider;
import org.activiti.engine.ProcessEngine;
import org.activiti.engine.impl.cfg.ProcessEngineConfigurationImpl;
import org.activiti.engine.impl.cfg.SpringBeanFactoryProxyMap;
import org.springframework.beans.BeansException;
import org.springframework.beans.factory.DisposableBean;
import org.springframework.beans.factory.FactoryBean;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;

/**
 */
public class ProcessEngineFactoryBean implements FactoryBean<ProcessEngine>, DisposableBean, ApplicationContextAware {

    protected ProcessEngineConfigurationImpl processEngineConfiguration;

    protected ApplicationContext applicationContext;

    protected ProcessEngine processEngine;

    public void destroy() throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setApplicationContext(ApplicationContext applicationContext) throws BeansException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngine getObject() throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void configureExpressionManager() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void configureExternallyManagedTransactions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Class<ProcessEngine> getObjectType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isSingleton() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessEngineConfigurationImpl getProcessEngineConfiguration() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setProcessEngineConfiguration(ProcessEngineConfigurationImpl processEngineConfiguration) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
