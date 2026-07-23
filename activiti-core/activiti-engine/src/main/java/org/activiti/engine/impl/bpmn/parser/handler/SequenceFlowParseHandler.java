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
import org.activiti.bpmn.model.SequenceFlow;
import org.activiti.engine.impl.bpmn.parser.BpmnParse;

/**
 */
public class SequenceFlowParseHandler extends AbstractBpmnParseHandler<SequenceFlow> {

    public static final String PROPERTYNAME_CONDITION = "condition";

    public static final String PROPERTYNAME_CONDITION_TEXT = "conditionText";

    public Class<? extends BaseElement> getHandledType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void executeParse(BpmnParse bpmnParse, SequenceFlow sequenceFlow) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
