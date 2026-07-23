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
package org.activiti.engine.impl.bpmn.helper;

import java.util.List;
import org.activiti.engine.ActivitiIllegalArgumentException;
import org.activiti.engine.delegate.event.ActivitiEvent;
import org.activiti.engine.delegate.event.ActivitiEventListener;
import org.activiti.engine.impl.context.Context;
import org.activiti.engine.impl.interceptor.CommandContext;
import org.activiti.engine.impl.persistence.entity.EventSubscriptionEntityManager;
import org.activiti.engine.impl.persistence.entity.SignalEventSubscriptionEntity;
import org.activiti.engine.repository.ProcessDefinition;

/**
 * An {@link ActivitiEventListener} that throws a signal event when an event is dispatched to it.
 */
public class SignalThrowingEventListener extends BaseDelegateEventListener {

    protected String signalName;

    protected boolean processInstanceScope = true;

    @Override
    public void onEvent(ActivitiEvent event) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setSignalName(String signalName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setProcessInstanceScope(boolean processInstanceScope) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isFailOnException() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
