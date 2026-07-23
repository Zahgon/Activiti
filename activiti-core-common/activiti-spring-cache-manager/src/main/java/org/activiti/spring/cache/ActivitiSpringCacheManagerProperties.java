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
package org.activiti.spring.cache;

import java.util.LinkedHashMap;
import java.util.Map;
import org.springframework.boot.autoconfigure.cache.CacheProperties;
import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties("activiti.spring.cache-manager")
public class ActivitiSpringCacheManagerProperties {

    public enum CacheProvider {

        noop, simple, caffeine
    }

    private boolean enabled = true;

    private CacheProvider provider = CacheProvider.caffeine;

    private final Map<String, ActivitiCacheProperties> caches = new LinkedHashMap<>();

    private CaffeineCacheProviderProperties caffeine = new CaffeineCacheProviderProperties();

    private SimpleCacheProviderProperties simple = new SimpleCacheProviderProperties();

    public boolean isEnabled() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setEnabled(boolean enabled) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CacheProvider getProvider() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setProvider(CacheProvider provider) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<String, ActivitiCacheProperties> getCaches() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CaffeineCacheProviderProperties getCaffeine() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SimpleCacheProviderProperties getSimple() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setCaffeine(CaffeineCacheProviderProperties caffeine) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setSimple(SimpleCacheProviderProperties simple) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static class ActivitiCacheProperties {

        private boolean enabled = true;

        private CacheProperties.Caffeine caffeine = new CacheProperties.Caffeine();

        public CacheProperties.Caffeine getCaffeine() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void setCaffeine(CacheProperties.Caffeine caffeine) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public boolean isEnabled() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void setEnabled(boolean enabled) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static class CaffeineCacheProviderProperties {

        private boolean allowNullValues = true;

        private boolean useSystemScheduler = true;

        private String defaultSpec = "";

        public boolean isAllowNullValues() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public String getDefaultSpec() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void setAllowNullValues(boolean allowNullValues) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void setDefaultSpec(String defaultSpec) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public boolean isUseSystemScheduler() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void setUseSystemScheduler(boolean useSystemScheduler) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static class SimpleCacheProviderProperties {

        private boolean allowNullValues = true;

        public boolean isAllowNullValues() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void setAllowNullValues(boolean allowNullValues) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
