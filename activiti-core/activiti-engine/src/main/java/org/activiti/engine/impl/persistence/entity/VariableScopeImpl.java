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

import static java.util.Collections.emptyMap;
import static java.util.Collections.unmodifiableMap;
import jakarta.el.ELContext;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.activiti.engine.ActivitiException;
import org.activiti.engine.delegate.VariableScope;
import org.activiti.engine.impl.context.Context;
import org.activiti.engine.impl.interceptor.CommandContext;
import org.activiti.engine.impl.variable.VariableType;
import org.activiti.engine.impl.variable.VariableTypes;

/**
 */
public abstract class VariableScopeImpl extends AbstractEntity implements Serializable, VariableScope {

    private static final long serialVersionUID = 1L;

    // The cache used when fetching all variables
    // needs to be null, the logic depends on it for checking if vars were already fetched
    protected Map<String, VariableInstanceEntity> variableInstances;

    // The cache is used when fetching/setting specific variables
    protected Map<String, VariableInstanceEntity> usedVariablesCache = new HashMap<String, VariableInstanceEntity>();

    protected Map<String, VariableInstance> transientVariabes;

    protected ELContext cachedElContext;

    protected abstract Collection<VariableInstanceEntity> loadVariableInstances();

    protected abstract VariableScopeImpl getParentVariableScope();

    protected abstract void initializeVariableInstanceBackPointer(VariableInstanceEntity variableInstance);

    protected void ensureVariableInstancesInitialized() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<String, Object> getVariables() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<String, VariableInstance> getVariableInstances() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<String, Object> getVariables(Collection<String> variableNames) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<String, VariableInstance> getVariableInstances(Collection<String> variableNames) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<String, Object> getVariables(Collection<String> variableNames, boolean fetchAllVariables) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<String, VariableInstance> getVariableInstances(Collection<String> variableNames, boolean fetchAllVariables) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected Map<String, Object> collectVariables(HashMap<String, Object> variables) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected Map<String, VariableInstance> collectVariableInstances(HashMap<String, VariableInstance> variables) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Object getVariable(String variableName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public VariableInstance getVariableInstance(String variableName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Object getVariable(String variableName, boolean fetchAllVariables) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public VariableInstance getVariableInstance(String variableName, boolean fetchAllVariables) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected abstract VariableInstanceEntity getSpecificVariable(String variableName);

    public Object getVariableLocal(String variableName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public VariableInstance getVariableInstanceLocal(String variableName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Object getVariableLocal(String variableName, boolean fetchAllVariables) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public VariableInstance getVariableInstanceLocal(String variableName, boolean fetchAllVariables) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasVariables() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasVariablesLocal() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasVariable(String variableName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasVariableLocal(String variableName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected Set<String> collectVariableNames(Set<String> variableNames) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Set<String> getVariableNames() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<String, Object> getVariablesLocal() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<String, VariableInstance> getVariableInstancesLocal() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<String, Object> getVariablesLocal(Collection<String> variableNames) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<String, VariableInstance> getVariableInstancesLocal(Collection<String> variableNames) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<String, Object> getVariablesLocal(Collection<String> variableNames, boolean fetchAllVariables) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<String, VariableInstance> getVariableInstancesLocal(Collection<String> variableNames, boolean fetchAllVariables) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected abstract List<VariableInstanceEntity> getSpecificVariables(Collection<String> variableNames);

    public Set<String> getVariableNamesLocal() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<String, VariableInstanceEntity> getVariableInstanceEntities() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<String, VariableInstanceEntity> getUsedVariablesCache() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void createVariablesLocal(Map<String, ? extends Object> variables) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setVariables(Map<String, ? extends Object> variables) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setVariablesLocal(Map<String, ? extends Object> variables) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void removeVariables() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void removeVariablesLocal() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void removeVariables(Collection<String> variableNames) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void removeVariablesLocal(Collection<String> variableNames) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setVariable(String variableName, Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setVariable(String variableName, Object value, boolean fetchAllVariables) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void setVariable(String variableName, Object value, ExecutionEntity sourceExecution, boolean fetchAllVariables) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Object setVariableLocal(String variableName, Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Object setVariableLocal(String variableName, Object value, boolean fetchAllVariables) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Object setVariableLocal(String variableName, Object value, ExecutionEntity sourceActivityExecution, boolean fetchAllVariables) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void createVariableLocal(String variableName, Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void createVariableLocal(String variableName, Object value, ExecutionEntity sourceActivityExecution) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void removeVariable(String variableName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void removeVariable(String variableName, ExecutionEntity sourceActivityExecution) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void removeVariableLocal(String variableName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected ExecutionEntity getSourceActivityExecution() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void removeVariableLocal(String variableName, ExecutionEntity sourceActivityExecution) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void deleteVariableInstanceForExplicitUserCall(VariableInstanceEntity variableInstance, ExecutionEntity sourceActivityExecution) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void updateVariableInstance(VariableInstanceEntity variableInstance, Object value, ExecutionEntity sourceActivityExecution) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected VariableInstanceEntity createVariableInstance(String variableName, Object value, ExecutionEntity sourceActivityExecution) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /*
     * Transient variables
     */
    public void setTransientVariablesLocal(Map<String, Object> transientVariables) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setTransientVariableLocal(String variableName, Object variableValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setTransientVariables(Map<String, Object> transientVariables) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setTransientVariable(String variableName, Object variableValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Object getTransientVariableLocal(String variableName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<String, Object> getTransientVariablesLocal() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Object getTransientVariable(String variableName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<String, Object> getTransientVariables() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected Map<String, Object> collectTransientVariables(HashMap<String, Object> variables) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void removeTransientVariableLocal(String variableName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void removeTransientVariablesLocal() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void removeTransientVariable(String variableName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void removeTransientVariables() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected boolean isActivityIdUsedForDetails() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // getters and setters
    // //////////////////////////////////////////////////////
    public ELContext getCachedElContext() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setCachedElContext(ELContext cachedElContext) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public <T> T getVariable(String variableName, Class<T> variableClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public <T> T getVariableLocal(String variableName, Class<T> variableClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
