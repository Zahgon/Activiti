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

import java.util.List;
import org.activiti.engine.HistoryService;
import org.activiti.engine.history.HistoricActivityInstanceQuery;
import org.activiti.engine.history.HistoricDetailQuery;
import org.activiti.engine.history.HistoricIdentityLink;
import org.activiti.engine.history.HistoricProcessInstanceQuery;
import org.activiti.engine.history.HistoricTaskInstanceQuery;
import org.activiti.engine.history.HistoricVariableInstanceQuery;
import org.activiti.engine.history.NativeHistoricActivityInstanceQuery;
import org.activiti.engine.history.NativeHistoricDetailQuery;
import org.activiti.engine.history.NativeHistoricProcessInstanceQuery;
import org.activiti.engine.history.NativeHistoricTaskInstanceQuery;
import org.activiti.engine.history.NativeHistoricVariableInstanceQuery;
import org.activiti.engine.history.ProcessInstanceHistoryLogQuery;
import org.activiti.engine.impl.cfg.ProcessEngineConfigurationImpl;
import org.activiti.engine.impl.cmd.DeleteHistoricProcessInstanceCmd;
import org.activiti.engine.impl.cmd.DeleteHistoricTaskInstanceCmd;
import org.activiti.engine.impl.cmd.GetHistoricIdentityLinksForTaskCmd;

/**
 */
public class HistoryServiceImpl extends ServiceImpl implements HistoryService {

    public HistoryServiceImpl(ProcessEngineConfigurationImpl processEngineConfiguration) {
        super(processEngineConfiguration);
    }

    public HistoricProcessInstanceQuery createHistoricProcessInstanceQuery() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricActivityInstanceQuery createHistoricActivityInstanceQuery() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricTaskInstanceQuery createHistoricTaskInstanceQuery() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricDetailQuery createHistoricDetailQuery() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NativeHistoricDetailQuery createNativeHistoricDetailQuery() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoricVariableInstanceQuery createHistoricVariableInstanceQuery() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NativeHistoricVariableInstanceQuery createNativeHistoricVariableInstanceQuery() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void deleteHistoricTaskInstance(String taskId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void deleteHistoricProcessInstance(String processInstanceId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public NativeHistoricProcessInstanceQuery createNativeHistoricProcessInstanceQuery() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public NativeHistoricTaskInstanceQuery createNativeHistoricTaskInstanceQuery() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public NativeHistoricActivityInstanceQuery createNativeHistoricActivityInstanceQuery() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<HistoricIdentityLink> getHistoricIdentityLinksForProcessInstance(String processInstanceId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<HistoricIdentityLink> getHistoricIdentityLinksForTask(String taskId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ProcessInstanceHistoryLogQuery createProcessInstanceHistoryLogQuery(String processInstanceId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
