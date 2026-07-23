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

public class BusinessRuleTask extends Task {

    protected String resultVariableName;

    protected boolean exclude;

    protected List<String> ruleNames = new ArrayList<String>();

    protected List<String> inputVariables = new ArrayList<String>();

    protected String className;

    public boolean isExclude() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setExclude(boolean exclude) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getResultVariableName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setResultVariableName(String resultVariableName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<String> getRuleNames() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setRuleNames(List<String> ruleNames) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<String> getInputVariables() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setInputVariables(List<String> inputVariables) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getClassName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setClassName(String className) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public BusinessRuleTask clone() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setValues(BusinessRuleTask otherElement) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
