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

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.activiti.bpmn.model.Activity;
import org.activiti.bpmn.model.BoundaryEvent;
import org.activiti.bpmn.model.CompensateEventDefinition;
import org.activiti.bpmn.model.FlowElement;
import org.activiti.bpmn.model.FlowNode;
import org.activiti.bpmn.model.Process;
import org.activiti.engine.ActivitiIllegalArgumentException;
import org.activiti.engine.delegate.BpmnError;
import org.activiti.engine.delegate.DelegateExecution;
import org.activiti.engine.delegate.ExecutionListener;
import org.activiti.engine.delegate.Expression;
import org.activiti.engine.delegate.event.ActivitiEventType;
import org.activiti.engine.delegate.event.impl.ActivitiEventBuilder;
import org.activiti.engine.impl.bpmn.helper.ErrorPropagation;
import org.activiti.engine.impl.cmd.CompleteTaskCmd;
import org.activiti.engine.impl.context.Context;
import org.activiti.engine.impl.delegate.ActivityBehavior;
import org.activiti.engine.impl.delegate.SubProcessActivityBehavior;
import org.activiti.engine.impl.interceptor.CommandContext;
import org.activiti.engine.impl.persistence.entity.ExecutionEntity;
import org.activiti.engine.impl.util.CollectionUtil;
import org.activiti.engine.impl.util.ProcessDefinitionUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Implementation of the multi-instance functionality as described in the BPMN 2.0 spec.
 *
 * Multi instance functionality is implemented as an {@link ActivityBehavior} that wraps the original {@link ActivityBehavior} of the activity.
 *
 * Only subclasses of {@link AbstractBpmnActivityBehavior} can have multi-instance behavior. As such, special logic is contained in the {@link AbstractBpmnActivityBehavior} to delegate to the
 * {@link MultiInstanceActivityBehavior} if needed.
 */
public abstract class MultiInstanceActivityBehavior extends FlowNodeActivityBehavior implements SubProcessActivityBehavior {

    private static final long serialVersionUID = 1L;

    protected static final Logger LOGGER = LoggerFactory.getLogger(MultiInstanceActivityBehavior.class);

    // Variable names for outer instance(as described in spec)
    public static final String NUMBER_OF_INSTANCES = "nrOfInstances";

    public static final String NUMBER_OF_ACTIVE_INSTANCES = "nrOfActiveInstances";

    public static final String NUMBER_OF_COMPLETED_INSTANCES = "nrOfCompletedInstances";

    // Instance members
    protected Activity activity;

    protected AbstractBpmnActivityBehavior innerActivityBehavior;

    protected Expression loopCardinalityExpression;

    protected Expression completionConditionExpression;

    protected Expression collectionExpression;

    protected String collectionVariable;

    protected String collectionElementVariable;

    // default variable name for loop counter for inner instances (as described in the spec)
    protected String collectionElementIndexVariable = "loopCounter";

    private String loopDataOutputRef;

    private String outputDataItem;

    /**
     * @param activity
     *          The {@link Activity} which has multi instance behaviour
     * @param innerActivityBehavior
     *          The original {@link ActivityBehavior} of the activity that will be wrapped inside this behavior.
     */
    public MultiInstanceActivityBehavior(Activity activity, AbstractBpmnActivityBehavior innerActivityBehavior) {
        this.activity = activity;
        setInnerActivityBehavior(innerActivityBehavior);
    }

    public void execute(DelegateExecution execution) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void clearLoopDataOutputRef(DelegateExecution execution) {
        if (hasLoopDataOutputRef()) {
            execution.setVariable(getLoopDataOutputRef(), new ArrayList<>());
        }
    }

    protected abstract int createInstances(DelegateExecution execution);

    protected void executeCompensationBoundaryEvents(FlowElement flowElement, DelegateExecution execution) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected Collection<BoundaryEvent> findBoundaryEventsForFlowNode(final String processDefinitionId, final FlowElement flowElement) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected Process getProcessDefinition(String processDefinitionId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // Intercepts signals, and delegates it to the wrapped {@link ActivityBehavior}.
    public void trigger(DelegateExecution execution, String signalName, Object signalData) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // required for supporting embedded subprocesses
    public void lastExecutionEnded(DelegateExecution execution) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // required for supporting external subprocesses
    public void completing(DelegateExecution execution, DelegateExecution subProcessInstance) throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // required for supporting external subprocesses
    public void completed(DelegateExecution execution) throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // Helpers
    // //////////////////////////////////////////////////////////////////////
    @SuppressWarnings("rawtypes")
    protected int resolveNrOfInstances(DelegateExecution execution) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("rawtypes")
    protected void executeOriginalBehavior(DelegateExecution execution, int loopCounter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("rawtypes")
    protected Collection resolveAndValidateCollection(DelegateExecution execution) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected Object resolveCollection(DelegateExecution execution) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected boolean usesCollection() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected boolean isExtraScopeNeeded(FlowNode flowNode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected int resolveLoopCardinality(DelegateExecution execution) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected boolean completionConditionSatisfied(DelegateExecution execution) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void setLoopVariable(DelegateExecution execution, String variableName, Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected Integer getLoopVariable(DelegateExecution execution, String variableName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected Integer getLocalLoopVariable(DelegateExecution execution, String variableName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void removeLocalLoopVariable(DelegateExecution execution, String variableName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void callActivityEndListeners(DelegateExecution execution) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void logLoopDetails(DelegateExecution execution, String custom, int loopCounter, int nrOfCompletedInstances, int nrOfActiveInstances, int nrOfInstances) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected DelegateExecution getMultiInstanceRootExecution(DelegateExecution executionEntity) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void dispatchActivityCompletedEvent(DelegateExecution execution) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // Getters and Setters
    // ///////////////////////////////////////////////////////////
    public Expression getLoopCardinalityExpression() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setLoopCardinalityExpression(Expression loopCardinalityExpression) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Expression getCompletionConditionExpression() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setCompletionConditionExpression(Expression completionConditionExpression) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Expression getCollectionExpression() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setCollectionExpression(Expression collectionExpression) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getCollectionVariable() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setCollectionVariable(String collectionVariable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getCollectionElementVariable() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setCollectionElementVariable(String collectionElementVariable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getCollectionElementIndexVariable() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setCollectionElementIndexVariable(String collectionElementIndexVariable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setInnerActivityBehavior(AbstractBpmnActivityBehavior innerActivityBehavior) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public AbstractBpmnActivityBehavior getInnerActivityBehavior() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getLoopDataOutputRef() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasLoopDataOutputRef() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setLoopDataOutputRef(String loopDataOutputRef) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getOutputDataItem() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasOutputDataItem() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setOutputDataItem(String outputDataItem) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void updateResultCollection(DelegateExecution childExecution, DelegateExecution miRootExecution) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected Object getResultElementItem(DelegateExecution childExecution) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected CommandContext getCommandContext() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected Object getResultElementItem(Map<String, Object> availableVariables) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void propagateLoopDataOutputRefToProcessInstance(ExecutionEntity miRootExecution) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
