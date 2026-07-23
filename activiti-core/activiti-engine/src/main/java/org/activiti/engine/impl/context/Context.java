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
package org.activiti.engine.impl.context;

import com.fasterxml.jackson.databind.node.ObjectNode;
import java.util.*;
import org.activiti.engine.ActivitiEngineAgenda;
import org.activiti.engine.impl.ProcessDefinitionHelper;
import org.activiti.engine.impl.cfg.ProcessEngineConfigurationImpl;
import org.activiti.engine.impl.cfg.TransactionContext;
import org.activiti.engine.impl.interceptor.CommandContext;
import org.activiti.engine.impl.persistence.deploy.ProcessDefinitionInfoCacheObject;

/**
 */
public class Context {

    protected static ThreadLocal<Stack<CommandContext>> commandContextThreadLocal = new ThreadLocal<Stack<CommandContext>>();

    protected static ThreadLocal<Stack<ProcessEngineConfigurationImpl>> processEngineConfigurationStackThreadLocal = new ThreadLocal<Stack<ProcessEngineConfigurationImpl>>();

    protected static ThreadLocal<Stack<TransactionContext>> transactionContextThreadLocal = new ThreadLocal<Stack<TransactionContext>>();

    protected static ThreadLocal<Map<String, ObjectNode>> bpmnOverrideContextThreadLocal = new ThreadLocal<Map<String, ObjectNode>>();

    protected static ThreadLocal<ProcessDefinitionHelper> processDefinitionHelperThreadLocal = new ThreadLocal<ProcessDefinitionHelper>();

    protected static ResourceBundle.Control resourceBundleControl = new ResourceBundleControl();

    public static CommandContext getCommandContext() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ActivitiEngineAgenda getAgenda() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void setCommandContext(CommandContext commandContext) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void removeCommandContext() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ProcessEngineConfigurationImpl getProcessEngineConfiguration() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void setProcessEngineConfiguration(ProcessEngineConfigurationImpl processEngineConfiguration) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void removeProcessEngineConfiguration() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static TransactionContext getTransactionContext() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void setTransactionContext(TransactionContext transactionContext) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void removeTransactionContext() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected static <T> Stack<T> getStack(ThreadLocal<Stack<T>> threadLocal) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ObjectNode getBpmnOverrideElementProperties(String id, String processDefinitionId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ObjectNode getLocalizationElementProperties(String language, String id, String processDefinitionId, boolean useFallback) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void removeBpmnOverrideContext() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected static ObjectNode getProcessDefinitionInfoNode(String processDefinitionId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected static Map<String, ObjectNode> getBpmnOverrideContext() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected static void addBpmnOverrideElement(String id, ObjectNode infoNode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static class ResourceBundleControl extends ResourceBundle.Control {

        @Override
        public List<Locale> getCandidateLocales(String baseName, Locale locale) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static ProcessDefinitionHelper getProcessDefinitionHelper() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void setProcessDefinitionHelper(ProcessDefinitionHelper processDefinitionHelper) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void removeProcessDefinitionHelper() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
