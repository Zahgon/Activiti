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
package org.activiti.engine.delegate;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.activiti.bpmn.model.BpmnModel;
import org.activiti.bpmn.model.ExtensionElement;
import org.activiti.bpmn.model.FieldExtension;
import org.activiti.bpmn.model.FlowElement;
import org.activiti.bpmn.model.Process;
import org.activiti.bpmn.model.SequenceFlow;
import org.activiti.bpmn.model.TaskWithFieldExtensions;
import org.activiti.engine.ActivitiException;
import org.activiti.engine.impl.context.Context;
import org.activiti.engine.impl.delegate.ActivityBehavior;
import org.activiti.engine.impl.el.ExpressionManager;
import org.activiti.engine.impl.el.FixedValue;
import org.activiti.engine.impl.persistence.entity.ExecutionEntity;
import org.activiti.engine.impl.util.ProcessDefinitionUtil;
import org.apache.commons.lang3.StringUtils;

/**
 * Class that provides helper operations for use in the {@link JavaDelegate},
 * {@link ActivityBehavior}, {@link ExecutionListener} and {@link TaskListener}
 * interfaces.
 */
public class DelegateHelper {

    public static void leaveDelegate(DelegateExecution delegateExecution) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void leaveDelegate(DelegateExecution delegateExecution, String sequenceFlowId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static BpmnModel getBpmnModel(DelegateExecution execution) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FlowElement getFlowElement(DelegateExecution execution) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isExecutingExecutionListener(DelegateExecution execution) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Map<String, List<ExtensionElement>> getExtensionElements(DelegateExecution execution) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Map<String, List<ExtensionElement>> getFlowElementExtensionElements(DelegateExecution execution) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Map<String, List<ExtensionElement>> getListenerExtensionElements(DelegateExecution execution) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static List<FieldExtension> getFields(DelegateExecution execution) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static List<FieldExtension> getFlowElementFields(DelegateExecution execution) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static List<FieldExtension> getListenerFields(DelegateExecution execution) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FieldExtension getField(DelegateExecution execution, String fieldName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FieldExtension getFlowElementField(DelegateExecution execution, String fieldName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FieldExtension getListenerField(DelegateExecution execution, String fieldName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Expression createExpressionForField(FieldExtension fieldExtension) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Expression getFieldExpression(DelegateExecution execution, String fieldName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Expression getFieldExpression(DelegateTask task, String fieldName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Expression getFlowElementFieldExpression(DelegateExecution execution, String fieldName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Expression getListenerFieldExpression(DelegateExecution execution, String fieldName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
