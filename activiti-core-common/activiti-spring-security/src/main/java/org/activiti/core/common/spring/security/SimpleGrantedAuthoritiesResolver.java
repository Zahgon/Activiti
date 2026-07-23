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
package org.activiti.core.common.spring.security;

import static java.util.Collections.emptyList;
import java.security.Principal;
import java.util.Collection;
import java.util.Optional;
import org.springframework.lang.NonNull;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;

public class SimpleGrantedAuthoritiesResolver implements GrantedAuthoritiesResolver {

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities(@NonNull Principal principal) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected SecurityException securityException() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected <T> Collection<? extends GrantedAuthority> getAuthorities(Authentication authentication) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected <T> Collection<T> emptyAuthorities() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected Boolean isSupportedPrincipal(Principal principal) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected <T> Class<? extends Authentication> getPrincipalClass() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
