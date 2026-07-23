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
package org.activiti.engine.impl.bpmn.helper;

import com.fasterxml.jackson.databind.node.ObjectNode;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.List;
import java.util.Map;
import org.activiti.bpmn.model.FlowElement;
import org.activiti.bpmn.model.MapExceptionEntry;
import org.activiti.bpmn.model.Task;
import org.activiti.engine.ActivitiException;
import org.activiti.engine.ActivitiIllegalArgumentException;
import org.activiti.engine.DynamicBpmnConstants;
import org.activiti.engine.delegate.BpmnError;
import org.activiti.engine.delegate.CustomPropertiesResolver;
import org.activiti.engine.delegate.DelegateExecution;
import org.activiti.engine.delegate.DelegateTask;
import org.activiti.engine.delegate.ExecutionListener;
import org.activiti.engine.delegate.Expression;
import org.activiti.engine.delegate.JavaDelegate;
import org.activiti.engine.delegate.TaskListener;
import org.activiti.engine.delegate.TransactionDependentExecutionListener;
import org.activiti.engine.delegate.TransactionDependentTaskListener;
import org.activiti.engine.impl.bpmn.behavior.AbstractBpmnActivityBehavior;
import org.activiti.engine.impl.bpmn.behavior.ServiceTaskJavaDelegateActivityBehavior;
import org.activiti.engine.impl.bpmn.parser.FieldDeclaration;
import org.activiti.engine.impl.context.Context;
import org.activiti.engine.impl.delegate.ActivityBehavior;
import org.activiti.engine.impl.delegate.SubProcessActivityBehavior;
import org.activiti.engine.impl.delegate.TriggerableActivityBehavior;
import org.activiti.engine.impl.delegate.invocation.ExecutionListenerInvocation;
import org.activiti.engine.impl.delegate.invocation.TaskListenerInvocation;
import org.activiti.engine.impl.persistence.entity.ExecutionEntity;
import org.activiti.engine.impl.util.ReflectUtil;
import org.apache.commons.lang3.StringUtils;

/**
 * Helper class for bpmn constructs that allow class delegation.
 *
 * This class will lazily instantiate the referenced classes when needed at runtime.
 */
public class ClassDelegate extends AbstractBpmnActivityBehavior implements TaskListener, ExecutionListener, TransactionDependentExecutionListener, TransactionDependentTaskListener, SubProcessActivityBehavior, CustomPropertiesResolver {

    private static final long serialVersionUID = 1L;

    protected String serviceTaskId;

    protected String className;

    protected List<FieldDeclaration> fieldDeclarations;

    protected ExecutionListener executionListenerInstance;

    protected TransactionDependentExecutionListener transactionDependentExecutionListenerInstance;

    protected TaskListener taskListenerInstance;

    protected TransactionDependentTaskListener transactionDependentTaskListenerInstance;

    protected ActivityBehavior activityBehaviorInstance;

    protected Expression skipExpression;

    protected List<MapExceptionEntry> mapExceptions;

    protected CustomPropertiesResolver customPropertiesResolverInstance;

    public ClassDelegate(String className, List<FieldDeclaration> fieldDeclarations, Expression skipExpression) {
        this.className = className;
        this.fieldDeclarations = fieldDeclarations;
        this.skipExpression = skipExpression;
    }

    public ClassDelegate(String id, String className, List<FieldDeclaration> fieldDeclarations, Expression skipExpression, List<MapExceptionEntry> mapExceptions) {
        this(className, fieldDeclarations, skipExpression);
        this.serviceTaskId = id;
        this.mapExceptions = mapExceptions;
    }

    public ClassDelegate(String className, List<FieldDeclaration> fieldDeclarations) {
        this(className, fieldDeclarations, null);
    }

    public ClassDelegate(Class<?> clazz, List<FieldDeclaration> fieldDeclarations) {
        this(clazz.getName(), fieldDeclarations, null);
    }

    public ClassDelegate(Class<?> clazz, List<FieldDeclaration> fieldDeclarations, Expression skipExpression) {
        this(clazz.getName(), fieldDeclarations, skipExpression);
    }

    // Execution listener
    @Override
    public void notify(DelegateExecution execution) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // Transaction Dependent execution listener
    @Override
    public void notify(String processInstanceId, String executionId, FlowElement flowElement, Map<String, Object> executionVariables, Map<String, Object> customPropertiesMap) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Map<String, Object> getCustomPropertiesMap(DelegateExecution execution) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // Task listener
    @Override
    public void notify(DelegateTask delegateTask) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void notify(String processInstanceId, String executionId, Task task, Map<String, Object> executionVariables, Map<String, Object> customPropertiesMap) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected ExecutionListener getExecutionListenerInstance() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected TransactionDependentExecutionListener getTransactionDependentExecutionListenerInstance() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected CustomPropertiesResolver getCustomPropertiesResolverInstance() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected TaskListener getTaskListenerInstance() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected TransactionDependentTaskListener getTransactionDependentTaskListenerInstance() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // Activity Behavior
    public void execute(DelegateExecution execution) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // Signallable activity behavior
    public void trigger(DelegateExecution execution, String signalName, Object signalData) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // Subprocess activityBehaviour
    @Override
    public void completing(DelegateExecution execution, DelegateExecution subProcessInstance) throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void completed(DelegateExecution execution) throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected ActivityBehavior getActivityBehaviorInstance() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // Adds properties to the given delegation instance (eg multi instance) if
    // needed
    protected ActivityBehavior determineBehaviour(ActivityBehavior delegateInstance) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected Object instantiateDelegate(String className, List<FieldDeclaration> fieldDeclarations) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // --HELPER METHODS (also usable by external classes)
    // ----------------------------------------
    public static Object defaultInstantiateDelegate(Class<?> clazz, List<FieldDeclaration> fieldDeclarations) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Object defaultInstantiateDelegate(String className, List<FieldDeclaration> fieldDeclarations) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void applyFieldDeclaration(List<FieldDeclaration> fieldDeclarations, Object target) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void applyFieldDeclaration(List<FieldDeclaration> fieldDeclarations, Object target, boolean throwExceptionOnMissingField) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void applyFieldDeclaration(FieldDeclaration declaration, Object target) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void applyFieldDeclaration(FieldDeclaration declaration, Object target, boolean throwExceptionOnMissingField) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean fieldTypeCompatible(FieldDeclaration declaration, Field field) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getClassName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
