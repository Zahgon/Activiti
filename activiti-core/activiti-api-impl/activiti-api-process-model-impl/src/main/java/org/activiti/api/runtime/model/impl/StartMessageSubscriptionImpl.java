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
package org.activiti.api.runtime.model.impl;

import java.util.Date;
import java.util.Objects;
import org.activiti.api.process.model.StartMessageSubscription;

public class StartMessageSubscriptionImpl implements StartMessageSubscription {

    private String id;

    private String eventName;

    private String processDefinitionId;

    private String configuration;

    private String activityId;

    private Date created;

    private StartMessageSubscriptionImpl(Builder builder) {
        this.id = builder.id;
        this.eventName = builder.eventName;
        this.processDefinitionId = builder.processDefinitionId;
        this.configuration = builder.configuration;
        this.activityId = builder.activityId;
        this.created = builder.created;
    }

    StartMessageSubscriptionImpl() {
    }

    public String getId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getEventName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getProcessDefinitionId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getConfiguration() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getActivityId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Date getCreated() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean equals(Object obj) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Builder builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Builder builderFrom(StartMessageSubscriptionImpl startMessageSubscriptionImpl) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Builder to build {@link StartMessageSubscriptionImpl}.
     */
    public static final class Builder {

        private String id;

        private String eventName;

        private String processDefinitionId;

        private String configuration;

        private String activityId;

        private Date created;

        public Builder() {
        }

        private Builder(StartMessageSubscriptionImpl startMessageSubscriptionImpl) {
            this.id = startMessageSubscriptionImpl.id;
            this.eventName = startMessageSubscriptionImpl.eventName;
            this.processDefinitionId = startMessageSubscriptionImpl.processDefinitionId;
            this.configuration = startMessageSubscriptionImpl.configuration;
            this.activityId = startMessageSubscriptionImpl.activityId;
            this.created = startMessageSubscriptionImpl.created;
        }

        public Builder withId(String id) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder withEventName(String eventName) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder withProcessDefinitionId(String processDefinitionId) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder withConfiguration(String configuration) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder withActivityId(String activityId) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder withCreated(Date created) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public StartMessageSubscriptionImpl build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
