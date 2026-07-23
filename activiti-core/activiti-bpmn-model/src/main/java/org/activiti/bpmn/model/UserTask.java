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
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class UserTask extends Task {

    protected String assignee;

    protected String owner;

    protected String priority;

    protected String formKey;

    protected String dueDate;

    protected String businessCalendarName;

    protected String category;

    protected String extensionId;

    protected List<String> candidateUsers = new ArrayList<String>();

    protected List<String> candidateGroups = new ArrayList<String>();

    protected List<FormProperty> formProperties = new ArrayList<FormProperty>();

    protected List<ActivitiListener> taskListeners = new ArrayList<ActivitiListener>();

    protected String skipExpression;

    protected Map<String, Set<String>> customUserIdentityLinks = new HashMap<String, Set<String>>();

    protected Map<String, Set<String>> customGroupIdentityLinks = new HashMap<String, Set<String>>();

    protected List<CustomProperty> customProperties = new ArrayList<CustomProperty>();

    public String getAssignee() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setAssignee(String assignee) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getOwner() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setOwner(String owner) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getPriority() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setPriority(String priority) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getFormKey() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setFormKey(String formKey) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getDueDate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setDueDate(String dueDate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getBusinessCalendarName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setBusinessCalendarName(String businessCalendarName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getCategory() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setCategory(String category) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getExtensionId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setExtensionId(String extensionId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isExtended() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<String> getCandidateUsers() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setCandidateUsers(List<String> candidateUsers) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<String> getCandidateGroups() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setCandidateGroups(List<String> candidateGroups) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<FormProperty> getFormProperties() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setFormProperties(List<FormProperty> formProperties) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<ActivitiListener> getTaskListeners() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setTaskListeners(List<ActivitiListener> taskListeners) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addCustomUserIdentityLink(String userId, String type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addCustomGroupIdentityLink(String groupId, String type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<String, Set<String>> getCustomUserIdentityLinks() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setCustomUserIdentityLinks(Map<String, Set<String>> customUserIdentityLinks) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<String, Set<String>> getCustomGroupIdentityLinks() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setCustomGroupIdentityLinks(Map<String, Set<String>> customGroupIdentityLinks) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<CustomProperty> getCustomProperties() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setCustomProperties(List<CustomProperty> customProperties) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getSkipExpression() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setSkipExpression(String skipExpression) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public UserTask clone() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setValues(UserTask otherElement) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void accept(ReferenceOverrider referenceOverrider) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
