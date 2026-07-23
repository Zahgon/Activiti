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

import java.io.Serializable;
import java.util.List;
import org.activiti.engine.ActivitiIllegalArgumentException;
import org.activiti.engine.impl.interceptor.CommandContext;
import org.activiti.engine.impl.interceptor.CommandExecutor;
import org.activiti.engine.repository.Deployment;
import org.activiti.engine.repository.DeploymentQuery;

/**
 */
public class DeploymentQueryImpl extends AbstractQuery<DeploymentQuery, Deployment> implements DeploymentQuery, Serializable {

    private static final long serialVersionUID = 1L;

    protected String deploymentId;

    protected String name;

    protected String nameLike;

    protected String category;

    protected String categoryLike;

    protected String categoryNotEquals;

    protected String key;

    protected String keyLike;

    protected String tenantId;

    protected String tenantIdLike;

    protected boolean withoutTenantId;

    protected String processDefinitionKey;

    protected String processDefinitionKeyLike;

    protected boolean latest;

    protected boolean latestVersion;

    public DeploymentQueryImpl() {
    }

    public DeploymentQueryImpl(CommandContext commandContext) {
        super(commandContext);
    }

    public DeploymentQueryImpl(CommandExecutor commandExecutor) {
        super(commandExecutor);
    }

    public DeploymentQueryImpl deploymentId(String deploymentId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public DeploymentQueryImpl deploymentName(String deploymentName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public DeploymentQueryImpl deploymentNameLike(String nameLike) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public DeploymentQueryImpl deploymentCategory(String deploymentCategory) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public DeploymentQueryImpl deploymentCategoryLike(String categoryLike) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public DeploymentQueryImpl deploymentCategoryNotEquals(String deploymentCategoryNotEquals) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public DeploymentQueryImpl deploymentKey(String deploymentKey) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public DeploymentQueryImpl deploymentKeyLike(String deploymentKeyLike) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public DeploymentQueryImpl deploymentTenantId(String tenantId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public DeploymentQueryImpl deploymentTenantIdLike(String tenantIdLike) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public DeploymentQueryImpl deploymentWithoutTenantId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public DeploymentQueryImpl processDefinitionKey(String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public DeploymentQueryImpl processDefinitionKeyLike(String keyLike) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public DeploymentQueryImpl latest() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DeploymentQuery latestVersion() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // sorting ////////////////////////////////////////////////////////
    public DeploymentQuery orderByDeploymentId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public DeploymentQuery orderByDeploymenTime() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public DeploymentQuery orderByDeploymentName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public DeploymentQuery orderByTenantId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // results ////////////////////////////////////////////////////////
    @Override
    public long executeCount(CommandContext commandContext) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<Deployment> executeList(CommandContext commandContext, Page page) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // getters ////////////////////////////////////////////////////////
    public String getDeploymentId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getNameLike() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getCategory() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getCategoryNotEquals() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getTenantId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getTenantIdLike() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isWithoutTenantId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getProcessDefinitionKey() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getProcessDefinitionKeyLike() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isLatestVersion() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
