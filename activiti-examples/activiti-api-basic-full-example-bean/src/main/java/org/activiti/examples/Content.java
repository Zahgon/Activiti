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
package org.activiti.examples;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import java.util.ArrayList;
import java.util.List;

@JsonTypeInfo(use = JsonTypeInfo.Id.CLASS, include = JsonTypeInfo.As.PROPERTY, property = "@class")
public class Content {

    private String body;

    private boolean approved;

    private List<String> tags;

    @JsonCreator
    public Content(@JsonProperty("body") String body, @JsonProperty("approved") boolean approved, @JsonProperty("tags") List<String> tags) {
        this.body = body;
        this.approved = approved;
        this.tags = tags;
        if (this.tags == null) {
            this.tags = new ArrayList<>();
        }
    }

    public String getBody() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setBody(String body) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isApproved() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setApproved(boolean approved) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<String> getTags() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setTags(List<String> tags) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
