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
package org.activiti.bpmn.converter;

import java.io.ByteArrayOutputStream;
import java.io.OutputStreamWriter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.xml.stream.XMLOutputFactory;
import javax.xml.stream.XMLStreamWriter;
import org.activiti.bpmn.converter.export.BPMNDIExport;
import org.activiti.bpmn.converter.export.CollaborationExport;
import org.activiti.bpmn.converter.export.DataStoreExport;
import org.activiti.bpmn.converter.export.DefinitionsRootExport;
import org.activiti.bpmn.converter.export.ProcessExport;
import org.activiti.bpmn.converter.export.SignalAndMessageDefinitionExport;
import org.activiti.bpmn.exceptions.XMLException;
import org.activiti.bpmn.model.Artifact;
import org.activiti.bpmn.model.BpmnModel;
import org.activiti.bpmn.model.DataObject;
import org.activiti.bpmn.model.FlowElement;
import org.activiti.bpmn.model.GraphicInfo;
import org.activiti.bpmn.model.Process;
import org.activiti.bpmn.model.SequenceFlow;
import org.activiti.bpmn.model.SubProcess;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 */
public class SubprocessXMLConverter extends BpmnXMLConverter {

    protected static final Logger LOGGER = LoggerFactory.getLogger(SubprocessXMLConverter.class);

    @Override
    public byte[] convertToXML(BpmnModel model, String encoding) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected List<BpmnModel> parseSubModels(BpmnModel model) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private List<BpmnModel> parseSubModels(FlowElement subElement, Map<String, GraphicInfo> locations, Map<String, List<GraphicInfo>> flowLocations, Map<String, GraphicInfo> labelLocations) {
        List<BpmnModel> subModels = new ArrayList<BpmnModel>();
        BpmnModel subModel = new BpmnModel();
        String elementId = null;
        // find nested subprocess models
        Collection<FlowElement> subFlowElements = ((SubProcess) subElement).getFlowElements();
        // set main process in submodel to subprocess
        Process newMainProcess = new Process();
        newMainProcess.setId(subElement.getId());
        newMainProcess.getFlowElements().addAll(subFlowElements);
        newMainProcess.getArtifacts().addAll(((SubProcess) subElement).getArtifacts());
        subModel.addProcess(newMainProcess);
        for (FlowElement element : subFlowElements) {
            elementId = element.getId();
            if (element instanceof SubProcess) {
                subModels.addAll(parseSubModels(element, locations, flowLocations, labelLocations));
            }
            if (element instanceof SequenceFlow && null != flowLocations.get(elementId)) {
                // must be an edge
                subModel.getFlowLocationMap().put(elementId, flowLocations.get(elementId));
            } else {
                // do not include data objects because they do not have a corresponding shape in the BPMNDI data
                if (!(element instanceof DataObject) && null != locations.get(elementId)) {
                    // must be a shape
                    subModel.getLocationMap().put(elementId, locations.get(elementId));
                }
            }
            // also check for any labels
            if (null != labelLocations.get(elementId)) {
                subModel.getLabelLocationMap().put(elementId, labelLocations.get(elementId));
            }
        }
        subModels.add(subModel);
        return subModels;
    }
}
