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
package org.activiti.engine.impl.bpmn.parser;

import java.io.InputStream;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import org.activiti.bpmn.constants.BpmnXMLConstants;
import org.activiti.bpmn.converter.BpmnXMLConverter;
import org.activiti.bpmn.exceptions.XMLException;
import org.activiti.bpmn.model.BoundaryEvent;
import org.activiti.bpmn.model.BpmnModel;
import org.activiti.bpmn.model.Event;
import org.activiti.bpmn.model.FlowElement;
import org.activiti.bpmn.model.FlowNode;
import org.activiti.bpmn.model.GraphicInfo;
import org.activiti.bpmn.model.Process;
import org.activiti.bpmn.model.SequenceFlow;
import org.activiti.bpmn.model.SubProcess;
import org.activiti.engine.ActivitiException;
import org.activiti.engine.ActivitiIllegalArgumentException;
import org.activiti.engine.delegate.event.impl.ActivitiEventSupport;
import org.activiti.engine.impl.bpmn.parser.factory.ActivityBehaviorFactory;
import org.activiti.engine.impl.bpmn.parser.factory.ListenerFactory;
import org.activiti.engine.impl.cfg.ProcessEngineConfigurationImpl;
import org.activiti.engine.impl.context.Context;
import org.activiti.engine.impl.persistence.entity.DeploymentEntity;
import org.activiti.engine.impl.persistence.entity.ProcessDefinitionEntity;
import org.activiti.engine.impl.util.io.InputStreamSource;
import org.activiti.engine.impl.util.io.ResourceStreamSource;
import org.activiti.engine.impl.util.io.StreamSource;
import org.activiti.engine.impl.util.io.StringStreamSource;
import org.activiti.engine.impl.util.io.UrlStreamSource;
import org.activiti.validation.ProcessValidator;
import org.activiti.validation.ValidationError;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Specific parsing of one BPMN 2.0 XML file, created by the {@link BpmnParser}.
 */
public class BpmnParse implements BpmnXMLConstants {

    protected static final Logger LOGGER = LoggerFactory.getLogger(BpmnParse.class);

    public static final String PROPERTYNAME_INITIAL = "initial";

    public static final String PROPERTYNAME_INITIATOR_VARIABLE_NAME = "initiatorVariableName";

    public static final String PROPERTYNAME_CONDITION = "condition";

    public static final String PROPERTYNAME_CONDITION_TEXT = "conditionText";

    public static final String PROPERTYNAME_TIMER_DECLARATION = "timerDeclarations";

    public static final String PROPERTYNAME_ISEXPANDED = "isExpanded";

    public static final String PROPERTYNAME_START_TIMER = "timerStart";

    public static final String PROPERTYNAME_COMPENSATION_HANDLER_ID = "compensationHandler";

    public static final String PROPERTYNAME_IS_FOR_COMPENSATION = "isForCompensation";

    public static final String PROPERTYNAME_ERROR_EVENT_DEFINITIONS = "errorEventDefinitions";

    public static final String PROPERTYNAME_EVENT_SUBSCRIPTION_DECLARATION = "eventDefinitions";

    protected String name;

    protected boolean validateSchema = true;

    protected boolean validateProcess = true;

    protected StreamSource streamSource;

    protected String sourceSystemId;

    protected BpmnModel bpmnModel;

    protected String targetNamespace;

    /**
     * The deployment to which the parsed process definitions will be added.
     */
    protected DeploymentEntity deployment;

    /**
     * The end result of the parsing: a list of process definition.
     */
    protected List<ProcessDefinitionEntity> processDefinitions = new ArrayList<ProcessDefinitionEntity>();

    /**
     * A map for storing sequence flow based on their id during parsing.
     */
    protected Map<String, SequenceFlow> sequenceFlows;

    protected BpmnParseHandlers bpmnParserHandlers;

    protected ProcessDefinitionEntity currentProcessDefinition;

    protected Process currentProcess;

    protected FlowElement currentFlowElement;

    protected LinkedList<SubProcess> currentSubprocessStack = new LinkedList<SubProcess>();

    /**
     * Mapping containing values stored during the first phase of parsing since other elements can reference these messages.
     *
     * All the map's elements are defined outside the process definition(s), which means that this map doesn't need to be re-initialized for each new process definition.
     */
    protected Map<String, String> prefixs = new HashMap<String, String>();

    // Factories
    protected ActivityBehaviorFactory activityBehaviorFactory;

    protected ListenerFactory listenerFactory;

    /**
     * Constructor to be called by the {@link BpmnParser}.
     */
    public BpmnParse(BpmnParser parser) {
        this.activityBehaviorFactory = parser.getActivityBehaviorFactory();
        this.listenerFactory = parser.getListenerFactory();
        this.bpmnParserHandlers = parser.getBpmnParserHandlers();
    }

    public BpmnParse deployment(DeploymentEntity deployment) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public BpmnParse execute() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public BpmnParse name(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public BpmnParse sourceInputStream(InputStream inputStream) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public BpmnParse sourceResource(String resource) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public BpmnParse sourceUrl(URL url) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public BpmnParse sourceUrl(String url) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public BpmnParse sourceResource(String resource, ClassLoader classLoader) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public BpmnParse sourceString(String string) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void setStreamSource(StreamSource streamSource) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public BpmnParse setSourceSystemId(String sourceSystemId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void applyParseHandlers() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void processFlowElements(Collection<FlowElement> flowElements) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // Diagram interchange
    // /////////////////////////////////////////////////////////////////
    public void processDI() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void createBPMNEdge(String key, List<GraphicInfo> graphicList) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessDefinitionEntity getProcessDefinition(String processDefinitionKey) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /*
     * ------------------- GETTERS AND SETTERS -------------------
     */
    public boolean isValidateSchema() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setValidateSchema(boolean validateSchema) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isValidateProcess() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setValidateProcess(boolean validateProcess) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<ProcessDefinitionEntity> getProcessDefinitions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getTargetNamespace() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public BpmnParseHandlers getBpmnParserHandlers() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setBpmnParserHandlers(BpmnParseHandlers bpmnParserHandlers) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public DeploymentEntity getDeployment() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setDeployment(DeploymentEntity deployment) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public BpmnModel getBpmnModel() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setBpmnModel(BpmnModel bpmnModel) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ActivityBehaviorFactory getActivityBehaviorFactory() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setActivityBehaviorFactory(ActivityBehaviorFactory activityBehaviorFactory) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ListenerFactory getListenerFactory() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setListenerFactory(ListenerFactory listenerFactory) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<String, SequenceFlow> getSequenceFlows() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProcessDefinitionEntity getCurrentProcessDefinition() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setCurrentProcessDefinition(ProcessDefinitionEntity currentProcessDefinition) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public FlowElement getCurrentFlowElement() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setCurrentFlowElement(FlowElement currentFlowElement) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Process getCurrentProcess() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setCurrentProcess(Process currentProcess) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setCurrentSubProcess(SubProcess subProcess) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SubProcess getCurrentSubProcess() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void removeCurrentSubProcess() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
