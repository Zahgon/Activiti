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
package org.activiti.editor.language.json.converter;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.activiti.bpmn.model.BaseElement;
import org.activiti.bpmn.model.ExtensionElement;
import org.activiti.bpmn.model.FlowElement;
import org.activiti.bpmn.model.UserTask;
import org.activiti.editor.language.json.converter.util.CollectionUtils;
import org.activiti.editor.language.json.model.ModelInfo;
import org.apache.commons.lang3.StringUtils;

/**
 */
public class UserTaskJsonConverter extends BaseBpmnJsonConverter implements FormAwareConverter, FormKeyAwareConverter {

    protected Map<String, String> formMap;

    protected Map<String, ModelInfo> formKeyMap;

    public static void fillTypes(Map<String, Class<? extends BaseBpmnJsonConverter>> convertersToBpmnMap, Map<Class<? extends BaseElement>, Class<? extends BaseBpmnJsonConverter>> convertersToJsonMap) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void fillJsonTypes(Map<String, Class<? extends BaseBpmnJsonConverter>> convertersToBpmnMap) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void fillBpmnTypes(Map<Class<? extends BaseElement>, Class<? extends BaseBpmnJsonConverter>> convertersToJsonMap) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected String getStencilId(BaseElement baseElement) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected void convertElementToJson(ObjectNode propertiesNode, BaseElement baseElement) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected int getExtensionElementValueAsInt(String name, UserTask userTask) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected String getExtensionElementValue(String name, UserTask userTask) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected FlowElement convertJsonToElement(JsonNode elementNode, JsonNode modelNode, Map<String, JsonNode> shapeMap) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void fillAssigneeInfo(JsonNode idmDefNode, JsonNode canCompleteTaskNode, UserTask task) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void fillCandidateUsers(JsonNode idmDefNode, JsonNode canCompleteTaskNode, UserTask task) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void fillCandidateGroups(JsonNode idmDefNode, JsonNode canCompleteTaskNode, UserTask task) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void addInitiatorCanCompleteExtensionElement(boolean canCompleteTask, UserTask task) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void addExtensionElement(String name, JsonNode elementNode, UserTask task) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void addExtensionElement(String name, String elementText, UserTask task) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void fillProperty(String propertyName, String extensionElementName, ObjectNode elementNode, UserTask task) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setFormMap(Map<String, String> formMap) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setFormKeyMap(Map<String, ModelInfo> formKeyMap) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
