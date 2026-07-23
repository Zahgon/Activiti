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
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.activiti.bpmn.model.Activity;
import org.activiti.bpmn.model.Artifact;
import org.activiti.bpmn.model.Association;
import org.activiti.bpmn.model.BaseElement;
import org.activiti.bpmn.model.BoundaryEvent;
import org.activiti.bpmn.model.BpmnModel;
import org.activiti.bpmn.model.DataAssociation;
import org.activiti.bpmn.model.DataStoreReference;
import org.activiti.bpmn.model.ErrorEventDefinition;
import org.activiti.bpmn.model.Event;
import org.activiti.bpmn.model.EventDefinition;
import org.activiti.bpmn.model.ExtensionElement;
import org.activiti.bpmn.model.FieldExtension;
import org.activiti.bpmn.model.FlowElement;
import org.activiti.bpmn.model.FlowElementsContainer;
import org.activiti.bpmn.model.FlowNode;
import org.activiti.bpmn.model.FormProperty;
import org.activiti.bpmn.model.FormValue;
import org.activiti.bpmn.model.Gateway;
import org.activiti.bpmn.model.GraphicInfo;
import org.activiti.bpmn.model.Lane;
import org.activiti.bpmn.model.MessageEventDefinition;
import org.activiti.bpmn.model.MessageFlow;
import org.activiti.bpmn.model.MultiInstanceLoopCharacteristics;
import org.activiti.bpmn.model.Process;
import org.activiti.bpmn.model.SequenceFlow;
import org.activiti.bpmn.model.ServiceTask;
import org.activiti.bpmn.model.SignalEventDefinition;
import org.activiti.bpmn.model.StartEvent;
import org.activiti.bpmn.model.SubProcess;
import org.activiti.bpmn.model.TerminateEventDefinition;
import org.activiti.bpmn.model.TimerEventDefinition;
import org.activiti.bpmn.model.UserTask;
import org.activiti.editor.constants.EditorJsonConstants;
import org.activiti.editor.constants.StencilConstants;
import org.activiti.editor.language.json.converter.util.CollectionUtils;
import org.activiti.editor.language.json.converter.util.JsonConverterUtil;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 */
public abstract class BaseBpmnJsonConverter implements EditorJsonConstants, StencilConstants {

    protected static final Logger LOGGER = LoggerFactory.getLogger(BaseBpmnJsonConverter.class);

    public static final String NAMESPACE = "http://activiti.com/modeler";

    protected ObjectMapper objectMapper = new ObjectMapper();

    protected ActivityProcessor processor;

    protected BpmnModel model;

    protected ObjectNode flowElementNode;

    protected double subProcessX;

    protected double subProcessY;

    protected ArrayNode shapesArrayNode;

    public void convertToJson(BaseElement baseElement, ActivityProcessor processor, BpmnModel model, FlowElementsContainer container, ArrayNode shapesArrayNode, double subProcessX, double subProcessY) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void processDataStoreReferences(FlowElementsContainer container, String dataStoreReferenceId, ArrayNode outgoingArrayNode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void createDataAssociation(DataAssociation dataAssociation, boolean incoming, Activity activity) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void convertToBpmnModel(JsonNode elementNode, JsonNode modelNode, ActivityProcessor processor, BaseElement parentElement, Map<String, JsonNode> shapeMap, BpmnModel bpmnModel) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected abstract void convertElementToJson(ObjectNode propertiesNode, BaseElement baseElement);

    protected abstract BaseElement convertJsonToElement(JsonNode elementNode, JsonNode modelNode, Map<String, JsonNode> shapeMap);

    protected abstract String getStencilId(BaseElement baseElement);

    protected void setPropertyValue(String name, String value, ObjectNode propertiesNode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void addFormProperties(List<FormProperty> formProperties, ObjectNode propertiesNode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void addFieldExtensions(List<FieldExtension> extensions, ObjectNode propertiesNode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void addEventProperties(Event event, ObjectNode propertiesNode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void convertJsonToFormProperties(JsonNode objectNode, BaseElement element) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void convertJsonToTimerDefinition(JsonNode objectNode, Event event) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void convertJsonToSignalDefinition(JsonNode objectNode, Event event) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void convertJsonToMessageDefinition(JsonNode objectNode, Event event) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void convertJsonToErrorDefinition(JsonNode objectNode, Event event) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected String getValueAsString(String name, JsonNode objectNode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected boolean getValueAsBoolean(String name, JsonNode objectNode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected List<String> getValueAsList(String name, JsonNode objectNode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void addField(String name, JsonNode elementNode, ServiceTask task) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void addField(String name, String propertyName, JsonNode elementNode, ServiceTask task) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected String getPropertyValueAsString(String name, JsonNode objectNode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected boolean getPropertyValueAsBoolean(String name, JsonNode objectNode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected List<String> getPropertyValueAsList(String name, JsonNode objectNode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected JsonNode getProperty(String name, JsonNode objectNode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected String convertListToCommaSeparatedString(List<String> stringList) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
