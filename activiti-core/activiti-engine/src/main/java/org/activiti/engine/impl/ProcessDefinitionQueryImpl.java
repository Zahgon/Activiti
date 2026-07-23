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
import java.util.Set;
import org.activiti.api.runtime.shared.identity.UserGroupManager;
import org.activiti.engine.ActivitiException;
import org.activiti.engine.ActivitiIllegalArgumentException;
import org.activiti.engine.impl.context.Context;
import org.activiti.engine.impl.interceptor.CommandContext;
import org.activiti.engine.impl.interceptor.CommandExecutor;
import org.activiti.engine.impl.persistence.entity.SuspensionState;
import org.activiti.engine.repository.ProcessDefinition;
import org.activiti.engine.repository.ProcessDefinitionQuery;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ProcessDefinitionQueryImpl extends AbstractQuery<ProcessDefinitionQuery, ProcessDefinition> implements ProcessDefinitionQuery {

    private static final long serialVersionUID = 1L;

    private static final Logger log = LoggerFactory.getLogger(ProcessDefinitionQueryImpl.class);

    private String id;

    private Set<String> ids;

    private String category;

    private String categoryLike;

    private String categoryNotEquals;

    private String name;

    private String nameLike;

    private String deploymentId;

    private Set<String> deploymentIds;

    private String key;

    private String idOrKey;

    private String keyLike;

    private Set<String> keys;

    private String resourceName;

    private String resourceNameLike;

    private Integer version;

    private Integer versionGt;

    private Integer versionGte;

    private Integer versionLt;

    private Integer versionLte;

    private boolean latest;

    private SuspensionState suspensionState;

    private String authorizationUserId;

    private List<String> authorizationGroups;

    private String procDefId;

    private String tenantId;

    private String tenantIdLike;

    private boolean withoutTenantId;

    private String eventSubscriptionName;

    private String eventSubscriptionType;

    public ProcessDefinitionQueryImpl() {
    }

    public ProcessDefinitionQueryImpl(CommandContext commandContext) {
        super(commandContext);
    }

    public ProcessDefinitionQueryImpl(CommandExecutor commandExecutor) {
        super(commandExecutor);
    }

    public ProcessDefinitionQueryImpl processDefinitionId(String processDefinitionId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ProcessDefinitionQuery processDefinitionIds(Set<String> processDefinitionIds) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessDefinitionQueryImpl processDefinitionCategory(String category) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessDefinitionQueryImpl processDefinitionCategoryLike(String categoryLike) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessDefinitionQueryImpl processDefinitionCategoryNotEquals(String categoryNotEquals) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessDefinitionQueryImpl processDefinitionName(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessDefinitionQueryImpl processDefinitionNameLike(String nameLike) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessDefinitionQueryImpl deploymentId(String deploymentId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessDefinitionQueryImpl deploymentIds(Set<String> deploymentIds) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessDefinitionQueryImpl processDefinitionKey(String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ProcessDefinitionQuery processDefinitionIdOrKey(String idOrKey) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessDefinitionQueryImpl processDefinitionKeys(Set<String> keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessDefinitionQueryImpl processDefinitionKeyLike(String keyLike) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessDefinitionQueryImpl processDefinitionResourceName(String resourceName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessDefinitionQueryImpl processDefinitionResourceNameLike(String resourceNameLike) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessDefinitionQueryImpl processDefinitionVersion(Integer version) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessDefinitionQuery processDefinitionVersionGreaterThan(Integer processDefinitionVersion) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessDefinitionQuery processDefinitionVersionGreaterThanOrEquals(Integer processDefinitionVersion) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessDefinitionQuery processDefinitionVersionLowerThan(Integer processDefinitionVersion) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessDefinitionQuery processDefinitionVersionLowerThanOrEquals(Integer processDefinitionVersion) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void checkVersion(Integer version) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessDefinitionQueryImpl latestVersion() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessDefinitionQuery active() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessDefinitionQuery suspended() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessDefinitionQuery processDefinitionTenantId(String tenantId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessDefinitionQuery processDefinitionTenantIdLike(String tenantIdLike) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessDefinitionQuery processDefinitionWithoutTenantId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessDefinitionQuery messageEventSubscription(String messageName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessDefinitionQuery messageEventSubscriptionName(String messageName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessDefinitionQuery processDefinitionStarter(String procDefId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessDefinitionQuery eventSubscription(String eventType, String eventName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<String> getAuthorizationGroups() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // sorting ////////////////////////////////////////////
    public ProcessDefinitionQuery orderByDeploymentId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessDefinitionQuery orderByProcessDefinitionKey() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessDefinitionQuery orderByProcessDefinitionCategory() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessDefinitionQuery orderByProcessDefinitionId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessDefinitionQuery orderByProcessDefinitionVersion() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessDefinitionQuery orderByProcessDefinitionAppVersion() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessDefinitionQuery orderByProcessDefinitionName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessDefinitionQuery orderByTenantId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // results ////////////////////////////////////////////
    public long executeCount(CommandContext commandContext) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<ProcessDefinition> executeList(CommandContext commandContext, Page page) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void checkQueryOk() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // getters ////////////////////////////////////////////
    public String getDeploymentId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Set<String> getDeploymentIds() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Set<String> getIds() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getNameLike() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getKey() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getIdOrKey() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getKeyLike() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Set<String> getKeys() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Integer getVersion() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Integer getVersionGt() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Integer getVersionGte() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Integer getVersionLt() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Integer getVersionLte() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isLatest() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getCategory() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getCategoryLike() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getResourceName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getResourceNameLike() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SuspensionState getSuspensionState() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setSuspensionState(SuspensionState suspensionState) {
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

    public String getAuthorizationUserId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getProcDefId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getEventSubscriptionName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getEventSubscriptionType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessDefinitionQueryImpl startableByUser(String userId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessDefinitionQuery startableByGroups(List<String> groupIds) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
