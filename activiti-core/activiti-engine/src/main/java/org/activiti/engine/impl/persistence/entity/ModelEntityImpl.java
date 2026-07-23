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

import java.io.Serializable;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import org.activiti.engine.ProcessEngineConfiguration;

/**
 */
public class ModelEntityImpl extends AbstractEntity implements ModelEntity, Serializable {

    private static final long serialVersionUID = 1L;

    protected String name;

    protected String key;

    protected String category;

    protected Date createTime;

    protected Date lastUpdateTime;

    protected Integer version = 1;

    protected String metaInfo;

    protected String deploymentId;

    protected String editorSourceValueId;

    protected String editorSourceExtraValueId;

    protected String tenantId = ProcessEngineConfiguration.NO_TENANT_ID;

    public ModelEntityImpl() {
    }

    public Object getPersistentState() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // getters and setters ////////////////////////////////////////////////////////
    public String getName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setName(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getKey() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setKey(String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getCategory() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setCategory(String category) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Date getCreateTime() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setCreateTime(Date createTime) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Date getLastUpdateTime() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setLastUpdateTime(Date lastUpdateTime) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Integer getVersion() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setVersion(Integer version) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getMetaInfo() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setMetaInfo(String metaInfo) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getDeploymentId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setDeploymentId(String deploymentId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getEditorSourceValueId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setEditorSourceValueId(String editorSourceValueId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getEditorSourceExtraValueId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setEditorSourceExtraValueId(String editorSourceExtraValueId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getTenantId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setTenantId(String tenantId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasEditorSource() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasEditorSourceExtra() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
