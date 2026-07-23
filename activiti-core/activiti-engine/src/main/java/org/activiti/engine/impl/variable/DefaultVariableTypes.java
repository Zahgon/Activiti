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
package org.activiti.engine.impl.variable;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.activiti.engine.ActivitiException;

/**
 */
public class DefaultVariableTypes implements VariableTypes, Serializable {

    private static final long serialVersionUID = 1L;

    private final List<VariableType> typesList = new ArrayList<VariableType>();

    private final Map<String, VariableType> typesMap = new HashMap<String, VariableType>();

    public DefaultVariableTypes addType(VariableType type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public DefaultVariableTypes addType(VariableType type, int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setTypesList(List<VariableType> typesList) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public VariableType getVariableType(String typeName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public VariableType findVariableType(Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getTypeIndex(VariableType type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getTypeIndex(String typeName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public VariableTypes removeType(VariableType type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
