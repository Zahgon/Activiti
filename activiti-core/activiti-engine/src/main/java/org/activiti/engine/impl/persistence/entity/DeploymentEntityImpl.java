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
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.activiti.engine.ProcessEngineConfiguration;
import org.activiti.engine.impl.context.Context;

/**
 */
public class DeploymentEntityImpl extends AbstractEntityNoRevision implements DeploymentEntity, Serializable {

    private static final long serialVersionUID = 1L;

    protected String name;

    protected String category;

    protected String key;

    protected String tenantId = ProcessEngineConfiguration.NO_TENANT_ID;

    protected Map<String, ResourceEntity> resources;

    protected Date deploymentTime;

    protected boolean isNew;

    protected Integer version;

    private String projectReleaseVersion;

    // Backwards compatibility
    protected String engineVersion;

    /**
     * Will only be used during actual deployment to pass deployed artifacts (eg process definitions). Will be null otherwise.
     */
    protected Map<Class<?>, List<Object>> deployedArtifacts;

    public DeploymentEntityImpl() {
    }

    public void addResource(ResourceEntity resource) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // lazy loading ///////////////////////////////////////////////////////////////
    public Map<String, ResourceEntity> getResources() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Object getPersistentState() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // Deployed artifacts manipulation ////////////////////////////////////////////
    public void addDeployedArtifact(Object deployedArtifact) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public <T> List<T> getDeployedArtifacts(Class<T> clazz) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // getters and setters ////////////////////////////////////////////////////////
    public String getName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setName(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getCategory() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setCategory(String category) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getKey() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setKey(String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getTenantId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setTenantId(String tenantId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setResources(Map<String, ResourceEntity> resources) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Date getDeploymentTime() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setDeploymentTime(Date deploymentTime) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isNew() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setNew(boolean isNew) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getEngineVersion() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setEngineVersion(String engineVersion) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Integer getVersion() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setVersion(Integer version) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getProjectReleaseVersion() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setProjectReleaseVersion(String projectReleaseVersion) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // common methods //////////////////////////////////////////////////////////
    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
