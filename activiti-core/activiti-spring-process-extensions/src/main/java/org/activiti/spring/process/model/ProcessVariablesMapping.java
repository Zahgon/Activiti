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
package org.activiti.spring.process.model;

import java.util.HashMap;
import java.util.Map;

public class ProcessVariablesMapping {

    private MappingType mappingType;

    private Map<String, Mapping> inputs = new HashMap<>();

    private Map<String, Mapping> outputs = new HashMap<>();

    private boolean ephemeral;

    public Map<String, Mapping> getInputs() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setInputs(Map<String, Mapping> inputs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Mapping getInputMapping(String inputName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<String, Mapping> getOutputs() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setOutputs(Map<String, Mapping> outputs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public MappingType getMappingType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setMappingType(MappingType mappingType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public enum MappingType {

        MAP_ALL, MAP_ALL_INPUTS, MAP_ALL_OUTPUTS
    }

    public boolean isEphemeral() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setEphemeral(boolean ephemeral) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
