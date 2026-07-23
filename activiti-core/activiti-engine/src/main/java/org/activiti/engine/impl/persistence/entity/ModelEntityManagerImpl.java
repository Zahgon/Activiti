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

import java.util.List;
import java.util.Map;
import org.activiti.engine.impl.ModelQueryImpl;
import org.activiti.engine.impl.Page;
import org.activiti.engine.impl.cfg.ProcessEngineConfigurationImpl;
import org.activiti.engine.impl.persistence.entity.data.DataManager;
import org.activiti.engine.impl.persistence.entity.data.ModelDataManager;
import org.activiti.engine.repository.Model;

/**
 */
public class ModelEntityManagerImpl extends AbstractEntityManager<ModelEntity> implements ModelEntityManager {

    protected ModelDataManager modelDataManager;

    public ModelEntityManagerImpl(ProcessEngineConfigurationImpl processEngineConfiguration, ModelDataManager modelDataManager) {
        super(processEngineConfiguration);
        this.modelDataManager = modelDataManager;
    }

    @Override
    protected DataManager<ModelEntity> getDataManager() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ModelEntity findById(String entityId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void insert(ModelEntity model) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void updateModel(ModelEntity updatedModel) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void delete(String modelId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void insertEditorSourceForModel(String modelId, byte[] modelSource) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void deleteEditorSource(ModelEntity model) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void deleteEditorSourceExtra(ModelEntity model) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void insertEditorSourceExtraForModel(String modelId, byte[] modelSource) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<Model> findModelsByQueryCriteria(ModelQueryImpl query, Page page) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long findModelCountByQueryCriteria(ModelQueryImpl query) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public byte[] findEditorSourceByModelId(String modelId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public byte[] findEditorSourceExtraByModelId(String modelId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<Model> findModelsByNativeQuery(Map<String, Object> parameterMap, int firstResult, int maxResults) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long findModelCountByNativeQuery(Map<String, Object> parameterMap) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ModelDataManager getModelDataManager() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setModelDataManager(ModelDataManager modelDataManager) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
