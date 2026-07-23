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
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.activiti.engine.ProcessEngineConfiguration;
import org.activiti.engine.impl.bpmn.data.IOSpecification;
import org.activiti.engine.impl.context.Context;

public class ProcessDefinitionEntityImpl extends AbstractEntity implements ProcessDefinitionEntity, Serializable {

    private static final long serialVersionUID = 1L;

    protected String name;

    protected String description;

    protected String key;

    protected int version;

    protected String category;

    protected String deploymentId;

    protected String resourceName;

    protected String tenantId = ProcessEngineConfiguration.NO_TENANT_ID;

    protected Integer historyLevel;

    protected String diagramResourceName;

    protected boolean isGraphicalNotationDefined;

    protected Map<String, Object> variables;

    protected boolean hasStartFormKey;

    protected int suspensionState = SuspensionState.ACTIVE.getStateCode();

    protected boolean isIdentityLinksInitialized;

    protected List<IdentityLinkEntity> definitionIdentityLinkEntities = new ArrayList<IdentityLinkEntity>();

    protected IOSpecification ioSpecification;

    protected Integer appVersion;

    // Backwards compatibility
    protected String engineVersion;

    public Object getPersistentState() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // getters and setters
    // //////////////////////////////////////////////////////
    public List<IdentityLinkEntity> getIdentityLinks() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getKey() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setKey(String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setName(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setDescription(String description) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getDescription() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getDeploymentId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setDeploymentId(String deploymentId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getVersion() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setVersion(int version) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getResourceName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setResourceName(String resourceName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getTenantId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setTenantId(String tenantId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Integer getHistoryLevel() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setHistoryLevel(Integer historyLevel) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<String, Object> getVariables() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setVariables(Map<String, Object> variables) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getCategory() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setCategory(String category) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getDiagramResourceName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setDiagramResourceName(String diagramResourceName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasStartFormKey() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean getHasStartFormKey() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setStartFormKey(boolean hasStartFormKey) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setHasStartFormKey(boolean hasStartFormKey) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isGraphicalNotationDefined() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasGraphicalNotation() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setGraphicalNotationDefined(boolean isGraphicalNotationDefined) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getSuspensionState() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setSuspensionState(int suspensionState) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isSuspended() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getEngineVersion() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setEngineVersion(String engineVersion) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public IOSpecification getIoSpecification() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setIoSpecification(IOSpecification ioSpecification) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setAppVersion(Integer appVersion) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Integer getAppVersion() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
