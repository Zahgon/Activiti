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

import org.activiti.api.process.model.Deployment;

public class DeploymentImpl implements Deployment {

    String id;

    String name;

    Integer version;

    String projectReleaseVersion;

    public void setName(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setVersion(Integer version) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setProjectReleaseVersion(String projectReleaseVersion) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Integer getVersion() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getProjectReleaseVersion() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setId(String id) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
