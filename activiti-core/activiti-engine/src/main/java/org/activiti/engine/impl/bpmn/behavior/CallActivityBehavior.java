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
package org.activiti.engine.impl.bpmn.behavior;

import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.activiti.bpmn.model.CallActivity;
import org.activiti.bpmn.model.FlowElement;
import org.activiti.bpmn.model.IOParameter;
import org.activiti.bpmn.model.MapExceptionEntry;
import org.activiti.bpmn.model.Process;
import org.activiti.bpmn.model.ValuedDataObject;
import org.activiti.engine.ActivitiException;
import org.activiti.engine.ProcessEngineConfiguration;
import org.activiti.engine.delegate.DelegateExecution;
import org.activiti.engine.delegate.Expression;
import org.activiti.engine.delegate.event.impl.ActivitiEventBuilder;
import org.activiti.engine.impl.cfg.ProcessEngineConfigurationImpl;
import org.activiti.engine.impl.context.Context;
import org.activiti.engine.impl.delegate.SubProcessActivityBehavior;
import org.activiti.engine.impl.el.ExpressionManager;
import org.activiti.engine.impl.persistence.entity.ExecutionEntity;
import org.activiti.engine.impl.persistence.entity.ExecutionEntityManager;
import org.activiti.engine.impl.util.ProcessDefinitionUtil;
import org.activiti.engine.repository.ProcessDefinition;
import org.apache.commons.lang3.StringUtils;

/**
 * Implementation of the BPMN 2.0 call activity (limited currently to calling a subprocess and not (yet) a global task).
 */
public class CallActivityBehavior extends AbstractBpmnActivityBehavior implements SubProcessActivityBehavior {

    private static final long serialVersionUID = 1L;

    protected String processDefinitionKey;

    protected Expression processDefinitionExpression;

    protected List<MapExceptionEntry> mapExceptions;

    private final VariablesPropagator variablesPropagator;

    public CallActivityBehavior(String processDefinitionKey, List<MapExceptionEntry> mapExceptions) {
        this(processDefinitionKey, mapExceptions, new VariablesPropagator(new NoneVariablesCalculator()));
    }

    public CallActivityBehavior(String processDefinitionKey, List<MapExceptionEntry> mapExceptions, VariablesPropagator variablesPropagator) {
        this.processDefinitionKey = processDefinitionKey;
        this.mapExceptions = mapExceptions;
        this.variablesPropagator = variablesPropagator;
    }

    public CallActivityBehavior(Expression processDefinitionExpression, List<MapExceptionEntry> mapExceptions) {
        this(processDefinitionExpression, mapExceptions, new VariablesPropagator(new NoneVariablesCalculator()));
    }

    public CallActivityBehavior(Expression processDefinitionExpression, List<MapExceptionEntry> mapExceptions, VariablesPropagator variablesPropagator) {
        this.processDefinitionExpression = processDefinitionExpression;
        this.mapExceptions = mapExceptions;
        this.variablesPropagator = variablesPropagator;
    }

    public void execute(DelegateExecution execution) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private String resolveProcessDefinitionKey(DelegateExecution execution) {
        String finalProcessDefinitionKey;
        if (processDefinitionExpression != null) {
            finalProcessDefinitionKey = (String) processDefinitionExpression.getValue(execution);
        } else {
            finalProcessDefinitionKey = processDefinitionKey;
        }
        return finalProcessDefinitionKey;
    }

    public void completing(DelegateExecution execution, DelegateExecution subProcessInstance) throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void completed(DelegateExecution execution) throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setProcessDefinitionKey(String processDefinitionKey) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getProcessDefinitionKey() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // Allow subclass to determine which version of a process to start.
    protected ProcessDefinition findProcessDefinition(String processDefinitionKey, String tenantId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected Map<String, Object> processDataObjects(Collection<ValuedDataObject> dataObjects) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // Allow a subclass to override how variables are initialized.
    protected void initializeVariables(ExecutionEntity subProcessInstance, Map<String, Object> variables) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected Map<String, Object> calculateInboundVariables(DelegateExecution execution, ProcessDefinition processDefinition) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected Map<String, Object> copyProcessVariables(DelegateExecution execution, ExpressionManager expressionManager, CallActivity callActivity, Map<String, Object> variables) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected DelegateExecution copyOutParameters(DelegateExecution execution, DelegateExecution subProcessInstance) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
