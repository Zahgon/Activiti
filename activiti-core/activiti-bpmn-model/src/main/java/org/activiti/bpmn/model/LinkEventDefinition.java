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
package org.activiti.bpmn.model;

import java.util.ArrayList;
import java.util.List;

public class LinkEventDefinition extends EventDefinition {

    private String name;

    private String target;

    private List<String> sources;

    public LinkEventDefinition clone() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setName(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getTarget() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setTarget(String target) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<String> getSources() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setSources(List<String> sources) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addSource(String source) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setValues(LinkEventDefinition otherDefinition) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
