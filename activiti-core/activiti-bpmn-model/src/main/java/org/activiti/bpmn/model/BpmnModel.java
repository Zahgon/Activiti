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
package org.activiti.bpmn.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.apache.commons.lang3.StringUtils;

public class BpmnModel {

    protected Map<String, List<ExtensionAttribute>> definitionsAttributes = new LinkedHashMap<String, List<ExtensionAttribute>>();

    protected List<Process> processes = new ArrayList<Process>();

    protected Map<String, GraphicInfo> locationMap = new LinkedHashMap<String, GraphicInfo>();

    protected Map<String, GraphicInfo> labelLocationMap = new LinkedHashMap<String, GraphicInfo>();

    protected Map<String, List<GraphicInfo>> flowLocationMap = new LinkedHashMap<String, List<GraphicInfo>>();

    protected List<Signal> signals = new ArrayList<Signal>();

    protected Map<String, MessageFlow> messageFlowMap = new LinkedHashMap<String, MessageFlow>();

    protected Map<String, Message> messageMap = new LinkedHashMap<String, Message>();

    protected Map<String, Error> errorMap = new LinkedHashMap<String, Error>();

    protected Map<String, ItemDefinition> itemDefinitionMap = new LinkedHashMap<String, ItemDefinition>();

    protected Map<String, DataStore> dataStoreMap = new LinkedHashMap<String, DataStore>();

    protected List<Pool> pools = new ArrayList<Pool>();

    protected List<Import> imports = new ArrayList<Import>();

    protected List<Interface> interfaces = new ArrayList<Interface>();

    protected List<Artifact> globalArtifacts = new ArrayList<Artifact>();

    protected List<Resource> resources = new ArrayList<Resource>();

    protected Map<String, String> namespaceMap = new LinkedHashMap<String, String>();

    protected String targetNamespace;

    protected String sourceSystemId;

    protected List<String> userTaskFormTypes;

    protected List<String> startEventFormTypes;

    protected int nextFlowIdCounter = 1;

    protected Object eventSupport;

    public Map<String, List<ExtensionAttribute>> getDefinitionsAttributes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getDefinitionsAttributeValue(String namespace, String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addDefinitionsAttribute(ExtensionAttribute attribute) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setDefinitionsAttributes(Map<String, List<ExtensionAttribute>> attributes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Process getMainProcess() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Process getProcess(String poolRef) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Process getProcessById(String id) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<Process> getProcesses() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addProcess(Process process) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Pool getPool(String id) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Lane getLane(String id) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public FlowElement getFlowElement(String id) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected FlowElement getFlowElementInSubProcess(String id, SubProcess subProcess) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Artifact getArtifact(String id) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected Artifact getArtifactInSubProcess(String id, SubProcess subProcess) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addGraphicInfo(String key, GraphicInfo graphicInfo) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public GraphicInfo getGraphicInfo(String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void removeGraphicInfo(String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<GraphicInfo> getFlowLocationGraphicInfo(String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void removeFlowGraphicInfoList(String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<String, GraphicInfo> getLocationMap() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasDiagramInterchangeInfo() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<String, List<GraphicInfo>> getFlowLocationMap() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public GraphicInfo getLabelGraphicInfo(String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addLabelGraphicInfo(String key, GraphicInfo graphicInfo) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void removeLabelGraphicInfo(String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<String, GraphicInfo> getLabelLocationMap() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addFlowGraphicInfoList(String key, List<GraphicInfo> graphicInfoList) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Collection<Resource> getResources() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setResources(Collection<Resource> resourceList) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addResource(Resource resource) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean containsResourceId(String resourceId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Resource getResource(String id) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Collection<Signal> getSignals() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setSignals(Collection<Signal> signalList) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addSignal(Signal signal) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean containsSignalId(String signalId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Signal getSignal(String id) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<String, MessageFlow> getMessageFlows() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setMessageFlows(Map<String, MessageFlow> messageFlows) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addMessageFlow(MessageFlow messageFlow) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public MessageFlow getMessageFlow(String id) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean containsMessageFlowId(String messageFlowId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Collection<Message> getMessages() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setMessages(Collection<Message> messageList) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addMessage(Message message) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Message getMessage(String id) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean containsMessageId(String messageId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<String, Error> getErrors() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setErrors(Map<String, Error> errorMap) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addError(String errorRef, String errorName, String errorCode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean containsErrorRef(String errorRef) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getErrorCode(String errorRef) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<String, ItemDefinition> getItemDefinitions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setItemDefinitions(Map<String, ItemDefinition> itemDefinitionMap) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addItemDefinition(String id, ItemDefinition item) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean containsItemDefinitionId(String id) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<String, DataStore> getDataStores() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setDataStores(Map<String, DataStore> dataStoreMap) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public DataStore getDataStore(String id) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addDataStore(String id, DataStore dataStore) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean containsDataStore(String id) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<Pool> getPools() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setPools(List<Pool> pools) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<Import> getImports() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setImports(List<Import> imports) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<Interface> getInterfaces() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setInterfaces(List<Interface> interfaces) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<Artifact> getGlobalArtifacts() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setGlobalArtifacts(List<Artifact> globalArtifacts) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addNamespace(String prefix, String uri) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean containsNamespacePrefix(String prefix) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getNamespace(String prefix) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<String, String> getNamespaces() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getTargetNamespace() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setTargetNamespace(String targetNamespace) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getSourceSystemId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setSourceSystemId(String sourceSystemId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<String> getUserTaskFormTypes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setUserTaskFormTypes(List<String> userTaskFormTypes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<String> getStartEventFormTypes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setStartEventFormTypes(List<String> startEventFormTypes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @JsonIgnore
    public Object getEventSupport() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setEventSupport(Object eventSupport) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getStartFormKey(String processId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
