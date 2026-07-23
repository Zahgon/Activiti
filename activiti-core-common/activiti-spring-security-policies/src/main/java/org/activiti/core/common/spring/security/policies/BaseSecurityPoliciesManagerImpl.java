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

import static java.util.Arrays.asList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.activiti.api.runtime.shared.security.SecurityManager;
import org.activiti.core.common.spring.security.policies.conf.SecurityPoliciesProperties;

public abstract class BaseSecurityPoliciesManagerImpl implements SecurityPoliciesManager {

    protected SecurityManager securityManager;

    protected SecurityPoliciesProperties securityPoliciesProperties;

    public BaseSecurityPoliciesManagerImpl(SecurityManager securityManager, SecurityPoliciesProperties securityPoliciesProperties) {
        this.securityManager = securityManager;
        this.securityPoliciesProperties = securityPoliciesProperties;
    }

    public boolean arePoliciesDefined() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Map<String, Set<String>> getAllowedKeys(SecurityPolicyAccess... securityPoliciesAccess) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private boolean isUserInPolicy(SecurityPolicy ssp, String userId) {
        return (ssp.getUsers() != null && !ssp.getUsers().isEmpty() && ssp.getUsers().contains(userId));
    }

    private boolean isGroupInPolicy(SecurityPolicy ssp, List<String> groups) {
        if (ssp.getGroups() != null && groups != null) {
            for (String g : ssp.getGroups()) {
                if (groups.contains(g)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public boolean canRead(String processDefinitionKey, String appName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean canWrite(String processDefinitionKey, String appName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasPermission(String processDefinitionKey, SecurityPolicyAccess securityPolicyAccess, String appName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    //startsWith logic supports the case of audit where only definition id might be available and it would start with the key
    //protected scope means we can override where exact matching more appropriate (consider keys ProcessWithVariables and ProcessWithVariables2)
    //even for audit would be better if we had a known separator which cant be part of key - this seems best we can do for now
    protected boolean anEntryInSetStartsKey(Set<String> keys, String processDefinitionKey) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected SecurityPoliciesProperties getSecurityPoliciesProperties() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
