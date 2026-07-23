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
import java.util.Collection;
import java.util.List;
import org.activiti.bpmn.model.ActivitiListener;
import org.activiti.bpmn.model.BaseElement;
import org.activiti.bpmn.model.BooleanDataObject;
import org.activiti.bpmn.model.BpmnModel;
import org.activiti.bpmn.model.DateDataObject;
import org.activiti.bpmn.model.DoubleDataObject;
import org.activiti.bpmn.model.EventListener;
import org.activiti.bpmn.model.FieldExtension;
import org.activiti.bpmn.model.FlowElement;
import org.activiti.bpmn.model.ImplementationType;
import org.activiti.bpmn.model.IntegerDataObject;
import org.activiti.bpmn.model.ItemDefinition;
import org.activiti.bpmn.model.LongDataObject;
import org.activiti.bpmn.model.Message;
import org.activiti.bpmn.model.Process;
import org.activiti.bpmn.model.SequenceFlow;
import org.activiti.bpmn.model.Signal;
import org.activiti.bpmn.model.StringDataObject;
import org.activiti.bpmn.model.UserTask;
import org.activiti.bpmn.model.ValuedDataObject;
import org.activiti.editor.constants.EditorJsonConstants;
import org.activiti.editor.constants.StencilConstants;
import org.activiti.editor.language.json.converter.util.CollectionUtils;
import org.apache.commons.lang3.StringUtils;
import org.joda.time.DateTime;
import org.joda.time.format.DateTimeFormatter;
import org.joda.time.format.ISODateTimeFormat;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 */
public class BpmnJsonConverterUtil implements EditorJsonConstants, StencilConstants {

    private static final Logger logger = LoggerFactory.getLogger(BpmnJsonConverterUtil.class);

    private static DateTimeFormatter dateTimeFormatter = ISODateTimeFormat.dateTimeParser();

    private static ObjectMapper objectMapper = new ObjectMapper();

    public static ObjectNode createChildShape(String id, String type, double lowerRightX, double lowerRightY, double upperLeftX, double upperLeftY) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ObjectNode createBoundsNode(double lowerRightX, double lowerRightY, double upperLeftX, double upperLeftY) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ObjectNode createPositionNode(double x, double y) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ObjectNode createResourceNode(String id) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String getStencilId(JsonNode objectNode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String getElementId(JsonNode objectNode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void convertMessagesToJson(Collection<Message> messages, ObjectNode propertiesNode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void convertListenersToJson(List<ActivitiListener> listeners, boolean isExecutionListener, ObjectNode propertiesNode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void convertEventListenersToJson(List<EventListener> listeners, ObjectNode propertiesNode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void convertSignalDefinitionsToJson(BpmnModel bpmnModel, ObjectNode propertiesNode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void convertMessagesToJson(BpmnModel bpmnModel, ObjectNode propertiesNode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void convertJsonToListeners(JsonNode objectNode, BaseElement element) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void convertJsonToMessages(JsonNode objectNode, BpmnModel element) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected static void parseListeners(JsonNode listenersNode, BaseElement element, boolean isTaskListener) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected static void parseMessages(JsonNode messagesNode, BpmnModel element) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void parseEventListeners(JsonNode listenersNode, Process process) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String lookForSourceRef(String flowId, JsonNode childShapesNode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static List<ValuedDataObject> convertJsonToDataProperties(JsonNode objectNode, BaseElement element) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void convertDataPropertiesToJson(List<ValuedDataObject> dataObjects, ObjectNode propertiesNode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static JsonNode validateIfNodeIsTextual(JsonNode node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String getValueAsString(String name, JsonNode objectNode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String getPropertyValueAsString(String name, JsonNode objectNode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static JsonNode getProperty(String name, JsonNode objectNode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
