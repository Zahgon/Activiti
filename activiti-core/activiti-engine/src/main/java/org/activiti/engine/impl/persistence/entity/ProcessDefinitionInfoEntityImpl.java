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

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/**
 */
public class ProcessDefinitionInfoEntityImpl extends AbstractEntity implements ProcessDefinitionInfoEntity, Serializable {

    private static final long serialVersionUID = 1L;

    protected String processDefinitionId;

    protected String infoJsonId;

    public ProcessDefinitionInfoEntityImpl() {
    }

    public Object getPersistentState() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // getters and setters //////////////////////////////////////////////////////
    public String getProcessDefinitionId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setProcessDefinitionId(String processDefinitionId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getInfoJsonId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setInfoJsonId(String infoJsonId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
