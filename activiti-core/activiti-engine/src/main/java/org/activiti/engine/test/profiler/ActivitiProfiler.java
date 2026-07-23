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
package org.activiti.engine.test.profiler;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import org.activiti.engine.cfg.ProcessEngineConfigurator;
import org.activiti.engine.impl.cfg.ProcessEngineConfigurationImpl;
import org.activiti.engine.impl.interceptor.CommandInterceptor;

/**
 */
public class ActivitiProfiler implements ProcessEngineConfigurator {

    protected static ActivitiProfiler INSTANCE = new ActivitiProfiler();

    protected ProfileSession currentProfileSession;

    protected List<ProfileSession> profileSessions = new ArrayList<ProfileSession>();

    public static ActivitiProfiler getInstance() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void beforeInit(ProcessEngineConfigurationImpl processEngineConfiguration) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void configure(ProcessEngineConfigurationImpl processEngineConfiguration) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getPriority() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void reset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void startProfileSession(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void stopCurrentProfileSession() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProfileSession getCurrentProfileSession() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setCurrentProfileSession(ProfileSession currentProfileSession) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<ProfileSession> getProfileSessions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setProfileSessions(List<ProfileSession> profileSessions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
