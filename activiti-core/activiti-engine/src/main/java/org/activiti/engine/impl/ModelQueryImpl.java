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
import org.activiti.engine.ActivitiIllegalArgumentException;
import org.activiti.engine.impl.interceptor.CommandContext;
import org.activiti.engine.impl.interceptor.CommandExecutor;
import org.activiti.engine.repository.Model;
import org.activiti.engine.repository.ModelQuery;

/**
 */
public class ModelQueryImpl extends AbstractQuery<ModelQuery, Model> implements ModelQuery {

    private static final long serialVersionUID = 1L;

    protected String id;

    protected String category;

    protected String categoryLike;

    protected String categoryNotEquals;

    protected String name;

    protected String nameLike;

    protected String key;

    protected Integer version;

    protected boolean latest;

    protected String deploymentId;

    protected boolean notDeployed;

    protected boolean deployed;

    protected String tenantId;

    protected String tenantIdLike;

    protected boolean withoutTenantId;

    public ModelQueryImpl() {
    }

    public ModelQueryImpl(CommandContext commandContext) {
        super(commandContext);
    }

    public ModelQueryImpl(CommandExecutor commandExecutor) {
        super(commandExecutor);
    }

    public ModelQueryImpl modelId(String modelId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ModelQueryImpl modelCategory(String category) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ModelQueryImpl modelCategoryLike(String categoryLike) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ModelQueryImpl modelCategoryNotEquals(String categoryNotEquals) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ModelQueryImpl modelName(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ModelQueryImpl modelNameLike(String nameLike) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ModelQuery modelKey(String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ModelQueryImpl modelVersion(Integer version) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ModelQuery latestVersion() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ModelQuery deploymentId(String deploymentId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ModelQuery notDeployed() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ModelQuery deployed() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ModelQuery modelTenantId(String tenantId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ModelQuery modelTenantIdLike(String tenantIdLike) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ModelQuery modelWithoutTenantId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // sorting ////////////////////////////////////////////
    public ModelQuery orderByModelCategory() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ModelQuery orderByModelId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ModelQuery orderByModelKey() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ModelQuery orderByModelVersion() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ModelQuery orderByModelName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ModelQuery orderByCreateTime() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ModelQuery orderByLastUpdateTime() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ModelQuery orderByTenantId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // results ////////////////////////////////////////////
    public long executeCount(CommandContext commandContext) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<Model> executeList(CommandContext commandContext, Page page) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // getters ////////////////////////////////////////////
    public String getId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getNameLike() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Integer getVersion() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getCategory() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getCategoryLike() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getCategoryNotEquals() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static long getSerialversionuid() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getKey() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isLatest() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getDeploymentId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isNotDeployed() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isDeployed() {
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
}
