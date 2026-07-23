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
package org.activiti.core.common.spring.security.policies;

import java.util.List;

public class SecurityPolicy {

    private String name;

    private List<String> groups;

    private List<String> users;

    private String serviceName;

    private SecurityPolicyAccess access;

    private List<String> keys;

    public String getName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setName(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<String> getGroups() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setGroups(List<String> groups) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<String> getUsers() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setUsers(List<String> users) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getServiceName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setServiceName(String serviceName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SecurityPolicyAccess getAccess() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setAccess(SecurityPolicyAccess access) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<String> getKeys() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setKeys(List<String> keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
