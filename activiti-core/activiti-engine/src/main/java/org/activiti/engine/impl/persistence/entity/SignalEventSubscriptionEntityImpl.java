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
package org.activiti.engine.impl.persistence.entity;

import java.text.MessageFormat;
import org.activiti.bpmn.model.Signal;

/**
 */
public class SignalEventSubscriptionEntityImpl extends EventSubscriptionEntityImpl implements SignalEventSubscriptionEntity {

    private static final long serialVersionUID = 1L;

    // Using json here, but not worth of adding json dependency lib for this
    private static final String CONFIGURATION_TEMPLATE = "'{'\"scope\":\"{0}\"'}'";

    public SignalEventSubscriptionEntityImpl() {
        eventType = EVENT_TYPE;
    }

    @Override
    public void setConfiguration(String configuration) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isProcessInstanceScoped() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isGlobalScoped() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected String extractScopeFormConfiguration() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
