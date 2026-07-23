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

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import org.activiti.engine.DynamicBpmnConstants;
import org.activiti.engine.DynamicBpmnService;
import org.activiti.engine.impl.cfg.ProcessEngineConfigurationImpl;
import org.activiti.engine.impl.cmd.GetProcessDefinitionInfoCmd;
import org.activiti.engine.impl.cmd.SaveProcessDefinitionInfoCmd;
import org.activiti.engine.repository.ProcessDefinition;

/**
 */
public class DynamicBpmnServiceImpl extends ServiceImpl implements DynamicBpmnService, DynamicBpmnConstants {

    public DynamicBpmnServiceImpl(ProcessEngineConfigurationImpl processEngineConfiguration) {
        super(processEngineConfiguration);
    }

    public ObjectNode getProcessDefinitionInfo(String processDefinitionId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ObjectNode getProcessDefinitionInfo(ProcessDefinition processDefinition) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void saveProcessDefinitionInfo(String processDefinitionId, ObjectNode infoNode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ObjectNode changeServiceTaskClassName(String id, String className) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void changeServiceTaskClassName(String id, String className, ObjectNode infoNode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ObjectNode changeServiceTaskExpression(String id, String expression) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void changeServiceTaskExpression(String id, String expression, ObjectNode infoNode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ObjectNode changeServiceTaskDelegateExpression(String id, String expression) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void changeServiceTaskDelegateExpression(String id, String expression, ObjectNode infoNode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ObjectNode changeScriptTaskScript(String id, String script) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void changeScriptTaskScript(String id, String script, ObjectNode infoNode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ObjectNode changeUserTaskName(String id, String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void changeUserTaskName(String id, String name, ObjectNode infoNode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ObjectNode changeUserTaskDescription(String id, String description) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void changeUserTaskDescription(String id, String description, ObjectNode infoNode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ObjectNode changeUserTaskDueDate(String id, String dueDate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void changeUserTaskDueDate(String id, String dueDate, ObjectNode infoNode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ObjectNode changeUserTaskPriority(String id, String priority) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void changeUserTaskPriority(String id, String priority, ObjectNode infoNode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ObjectNode changeUserTaskCategory(String id, String category) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void changeUserTaskCategory(String id, String category, ObjectNode infoNode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ObjectNode changeUserTaskFormKey(String id, String formKey) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void changeUserTaskFormKey(String id, String formKey, ObjectNode infoNode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ObjectNode changeUserTaskAssignee(String id, String assignee) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void changeUserTaskAssignee(String id, String assignee, ObjectNode infoNode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ObjectNode changeUserTaskOwner(String id, String owner) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void changeUserTaskOwner(String id, String owner, ObjectNode infoNode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ObjectNode changeUserTaskCandidateUser(String id, String candidateUser, boolean overwriteOtherChangedEntries) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void changeUserTaskCandidateUser(String id, String candidateUser, boolean overwriteOtherChangedEntries, ObjectNode infoNode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ObjectNode changeUserTaskCandidateGroup(String id, String candidateGroup, boolean overwriteOtherChangedEntries) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void changeUserTaskCandidateGroup(String id, String candidateGroup, boolean overwriteOtherChangedEntries, ObjectNode infoNode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ObjectNode changeDmnTaskDecisionTableKey(String id, String decisionTableKey) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void changeDmnTaskDecisionTableKey(String id, String decisionTableKey, ObjectNode infoNode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ObjectNode changeSequenceFlowCondition(String id, String condition) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void changeSequenceFlowCondition(String id, String condition, ObjectNode infoNode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ObjectNode getBpmnElementProperties(String id, ObjectNode infoNode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ObjectNode changeLocalizationName(String language, String id, String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void changeLocalizationName(String language, String id, String value, ObjectNode infoNode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ObjectNode changeLocalizationDescription(String language, String id, String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void changeLocalizationDescription(String language, String id, String value, ObjectNode infoNode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ObjectNode getLocalizationElementProperties(String language, String id, ObjectNode infoNode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected boolean doesElementPropertyExist(String id, String propertyName, ObjectNode infoNode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void setElementProperty(String id, String propertyName, String propertyValue, ObjectNode infoNode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void setElementProperty(String id, String propertyName, JsonNode propertyValue, ObjectNode infoNode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected ObjectNode createOrGetBpmnNode(ObjectNode infoNode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected ObjectNode getBpmnNode(ObjectNode infoNode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void setLocalizationProperty(String language, String id, String propertyName, String propertyValue, ObjectNode infoNode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected ObjectNode createOrGetLocalizationNode(ObjectNode infoNode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected ObjectNode getLocalizationNode(ObjectNode infoNode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
