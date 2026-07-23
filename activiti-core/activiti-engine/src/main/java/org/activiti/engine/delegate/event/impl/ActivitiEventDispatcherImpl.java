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
package org.activiti.engine.delegate.event.impl;

import org.activiti.bpmn.model.BpmnModel;
import org.activiti.engine.delegate.event.ActivitiEntityEvent;
import org.activiti.engine.delegate.event.ActivitiEvent;
import org.activiti.engine.delegate.event.ActivitiEventDispatcher;
import org.activiti.engine.delegate.event.ActivitiEventListener;
import org.activiti.engine.delegate.event.ActivitiEventType;
import org.activiti.engine.impl.context.Context;
import org.activiti.engine.impl.interceptor.CommandContext;
import org.activiti.engine.impl.util.ProcessDefinitionUtil;
import org.activiti.engine.repository.ProcessDefinition;

/**
 * Class capable of dispatching events.
 */
public class ActivitiEventDispatcherImpl implements ActivitiEventDispatcher {

    protected ActivitiEventSupport eventSupport;

    protected boolean enabled = true;

    public ActivitiEventDispatcherImpl() {
        eventSupport = new ActivitiEventSupport();
    }

    public void setEnabled(boolean enabled) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isEnabled() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void addEventListener(ActivitiEventListener listenerToAdd) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void addEventListener(ActivitiEventListener listenerToAdd, ActivitiEventType... types) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void removeEventListener(ActivitiEventListener listenerToRemove) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void dispatchEvent(ActivitiEvent event) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected BpmnModel extractBpmnModelFromEvent(ActivitiEvent event) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
