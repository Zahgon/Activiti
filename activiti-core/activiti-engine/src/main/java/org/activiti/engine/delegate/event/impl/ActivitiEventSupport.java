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

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import org.activiti.engine.ActivitiException;
import org.activiti.engine.ActivitiIllegalArgumentException;
import org.activiti.engine.delegate.event.ActivitiEvent;
import org.activiti.engine.delegate.event.ActivitiEventListener;
import org.activiti.engine.delegate.event.ActivitiEventType;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Class that allows adding and removing event listeners and dispatching events to the appropriate listeners.
 */
public class ActivitiEventSupport {

    private static final Logger LOG = LoggerFactory.getLogger(ActivitiEventSupport.class);

    protected List<ActivitiEventListener> eventListeners;

    protected Map<ActivitiEventType, List<ActivitiEventListener>> typedListeners;

    public ActivitiEventSupport() {
        eventListeners = new CopyOnWriteArrayList<ActivitiEventListener>();
        typedListeners = new HashMap<ActivitiEventType, List<ActivitiEventListener>>();
    }

    public synchronized void addEventListener(ActivitiEventListener listenerToAdd) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public synchronized void addEventListener(ActivitiEventListener listenerToAdd, ActivitiEventType... types) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void removeEventListener(ActivitiEventListener listenerToRemove) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void dispatchEvent(ActivitiEvent event) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void dispatchEvent(ActivitiEvent event, ActivitiEventListener listener) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected synchronized void addTypedEventListener(ActivitiEventListener listener, ActivitiEventType type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
