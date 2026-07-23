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

import org.activiti.engine.impl.cfg.ProcessEngineConfigurationImpl;
import org.activiti.engine.impl.persistence.entity.data.DataManager;
import org.activiti.engine.impl.persistence.entity.data.ProcessDefinitionInfoDataManager;

/**
 */
public class ProcessDefinitionInfoEntityManagerImpl extends AbstractEntityManager<ProcessDefinitionInfoEntity> implements ProcessDefinitionInfoEntityManager {

    protected ProcessDefinitionInfoDataManager processDefinitionInfoDataManager;

    public ProcessDefinitionInfoEntityManagerImpl(ProcessEngineConfigurationImpl processEngineConfiguration, ProcessDefinitionInfoDataManager processDefinitionInfoDataManager) {
        super(processEngineConfiguration);
        this.processDefinitionInfoDataManager = processDefinitionInfoDataManager;
    }

    @Override
    protected DataManager<ProcessDefinitionInfoEntity> getDataManager() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void insertProcessDefinitionInfo(ProcessDefinitionInfoEntity processDefinitionInfo) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void updateProcessDefinitionInfo(ProcessDefinitionInfoEntity updatedProcessDefinitionInfo) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void deleteProcessDefinitionInfo(String processDefinitionId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void updateInfoJson(String id, byte[] json) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void deleteInfoJson(ProcessDefinitionInfoEntity processDefinitionInfo) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessDefinitionInfoEntity findProcessDefinitionInfoByProcessDefinitionId(String processDefinitionId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public byte[] findInfoJsonById(String infoJsonId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
