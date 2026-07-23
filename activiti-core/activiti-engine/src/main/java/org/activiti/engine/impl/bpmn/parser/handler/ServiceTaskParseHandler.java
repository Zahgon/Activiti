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
package org.activiti.engine.impl.bpmn.parser.handler;

import org.activiti.bpmn.model.BaseElement;
import org.activiti.bpmn.model.ImplementationType;
import org.activiti.bpmn.model.ServiceTask;
import org.activiti.engine.impl.bpmn.parser.BpmnParse;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ServiceTaskParseHandler extends AbstractActivityBpmnParseHandler<ServiceTask> {

    private static Logger logger = LoggerFactory.getLogger(ServiceTaskParseHandler.class);

    public Class<? extends BaseElement> getHandledType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void executeParse(BpmnParse bpmnParse, ServiceTask serviceTask) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void createActivityBehaviorForServiceTaskType(BpmnParse bpmnParse, ServiceTask serviceTask) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void createMailActivityBehavior(BpmnParse bpmnParse, ServiceTask serviceTask) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void createMuleActivityBehavior(BpmnParse bpmnParse, ServiceTask serviceTask) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void createCamelActivityBehavior(BpmnParse bpmnParse, ServiceTask serviceTask) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void createShellActivityBehavior(BpmnParse bpmnParse, ServiceTask serviceTask) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void createActivityBehaviorForCustomServiceTaskType(BpmnParse bpmnParse, ServiceTask serviceTask) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void createClassDelegateServiceTask(BpmnParse bpmnParse, ServiceTask serviceTask) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void createServiceTaskDelegateExpressionActivityBehavior(BpmnParse bpmnParse, ServiceTask serviceTask) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void createServiceTaskExpressionActivityBehavior(BpmnParse bpmnParse, ServiceTask serviceTask) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void createWebServiceActivityBehavior(BpmnParse bpmnParse, ServiceTask serviceTask) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void createDefaultServiceTaskActivityBehavior(BpmnParse bpmnParse, ServiceTask serviceTask) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
