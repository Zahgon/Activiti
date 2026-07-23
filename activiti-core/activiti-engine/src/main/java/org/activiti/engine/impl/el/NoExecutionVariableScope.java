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
package org.activiti.engine.impl.el;

import static java.util.Collections.emptyMap;
import static java.util.Collections.emptySet;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import org.activiti.engine.delegate.VariableScope;
import org.activiti.engine.impl.persistence.entity.VariableInstance;

/**
 * Variable-scope only used to resolve variables when NO execution is active but expression-resolving is needed. This occurs eg. when start-form properties have default's defined. Even though
 * variables are not available yet, expressions should be resolved anyway.
 */
public class NoExecutionVariableScope implements VariableScope {

    private static final NoExecutionVariableScope INSTANCE = new NoExecutionVariableScope();

    public static NoExecutionVariableScope getSharedInstance() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<String, Object> getVariables() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<String, Object> getVariablesLocal() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Map<String, Object> getVariables(Collection<String> variableNames) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Map<String, Object> getVariables(Collection<String> variableNames, boolean fetchAllVariables) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Map<String, Object> getVariablesLocal(Collection<String> variableNames) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Map<String, Object> getVariablesLocal(Collection<String> variableNames, boolean fetchAllVariables) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Object getVariable(String variableName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Object getVariable(String variableName, boolean fetchAllVariables) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Object getVariableLocal(String variableName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Object getVariableLocal(String variableName, boolean fetchAllVariables) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <T> T getVariable(String variableName, Class<T> variableClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <T> T getVariableLocal(String variableName, Class<T> variableClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Map<String, VariableInstance> getVariableInstances() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Map<String, VariableInstance> getVariableInstances(Collection<String> variableNames) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Map<String, VariableInstance> getVariableInstances(Collection<String> variableNames, boolean fetchAllVariables) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Map<String, VariableInstance> getVariableInstancesLocal() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Map<String, VariableInstance> getVariableInstancesLocal(Collection<String> variableNames) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Map<String, VariableInstance> getVariableInstancesLocal(Collection<String> variableNames, boolean fetchAllVariables) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public VariableInstance getVariableInstance(String variableName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public VariableInstance getVariableInstance(String variableName, boolean fetchAllVariables) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public VariableInstance getVariableInstanceLocal(String variableName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public VariableInstance getVariableInstanceLocal(String variableName, boolean fetchAllVariables) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Set<String> getVariableNames() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Set<String> getVariableNamesLocal() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setVariable(String variableName, Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setVariable(String variableName, Object value, boolean fetchAllVariables) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Object setVariableLocal(String variableName, Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Object setVariableLocal(String variableName, Object value, boolean fetchAllVariables) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setVariables(Map<String, ? extends Object> variables) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setVariablesLocal(Map<String, ? extends Object> variables) {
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

    public void createVariableLocal(String variableName, Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void createVariablesLocal(Map<String, ? extends Object> variables) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void removeVariable(String variableName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void removeVariableLocal(String variableName) {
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
}
