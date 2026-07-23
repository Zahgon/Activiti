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
package org.activiti.validation;

import java.util.HashMap;
import java.util.Map;

public class ValidationError {

    protected String validatorSetName;

    protected String problem;

    // Default description in english.
    // Other languages can map the validatorSetName/validatorName to the
    // translated version.
    protected String defaultDescription;

    protected String processDefinitionId;

    protected String processDefinitionName;

    protected int xmlLineNumber;

    protected int xmlColumnNumber;

    protected String activityId;

    protected String activityName;

    protected boolean isWarning;

    protected String key;

    protected Map<String, String> params = new HashMap<>();

    public String getValidatorSetName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setValidatorSetName(String validatorSetName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getProblem() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setProblem(String problem) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getDefaultDescription() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setDefaultDescription(String defaultDescription) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getProcessDefinitionId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setProcessDefinitionId(String processDefinitionId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getProcessDefinitionName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setProcessDefinitionName(String processDefinitionName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getXmlLineNumber() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setXmlLineNumber(int xmlLineNumber) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getXmlColumnNumber() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setXmlColumnNumber(int xmlColumnNumber) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getActivityId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setActivityId(String activityId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getActivityName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setActivityName(String activityName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isWarning() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setWarning(boolean isWarning) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getKey() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setKey(String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<String, String> getParams() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setParams(Map<String, String> params) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
