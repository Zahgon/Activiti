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
package org.activiti.engine.impl.test;

import static java.util.Collections.singletonList;
import static org.assertj.core.api.Assertions.assertThat;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import junit.framework.AssertionFailedError;
import org.activiti.bpmn.model.BpmnModel;
import org.activiti.bpmn.model.EndEvent;
import org.activiti.bpmn.model.SequenceFlow;
import org.activiti.bpmn.model.StartEvent;
import org.activiti.bpmn.model.UserTask;
import org.activiti.engine.DynamicBpmnService;
import org.activiti.engine.HistoryService;
import org.activiti.engine.ManagementService;
import org.activiti.engine.ProcessEngine;
import org.activiti.engine.RepositoryService;
import org.activiti.engine.RuntimeService;
import org.activiti.engine.TaskService;
import org.activiti.engine.history.HistoricActivityInstance;
import org.activiti.engine.history.HistoricProcessInstance;
import org.activiti.engine.history.HistoricTaskInstance;
import org.activiti.engine.impl.ProcessEngineImpl;
import org.activiti.engine.impl.cfg.ProcessEngineConfigurationImpl;
import org.activiti.engine.impl.db.DbSqlSession;
import org.activiti.engine.impl.history.HistoryLevel;
import org.activiti.engine.impl.identity.Authentication;
import org.activiti.engine.impl.interceptor.Command;
import org.activiti.engine.impl.interceptor.CommandConfig;
import org.activiti.engine.impl.interceptor.CommandContext;
import org.activiti.engine.impl.interceptor.CommandExecutor;
import org.activiti.engine.repository.Deployment;
import org.activiti.engine.repository.ProcessDefinition;
import org.activiti.engine.runtime.ProcessInstance;

public abstract class AbstractActivitiTestCase extends AbstractTestCase {

    private static final List<String> TABLENAMES_EXCLUDED_FROM_DB_CLEAN_CHECK = singletonList("ACT_GE_PROPERTY");

    protected ProcessEngine processEngine;

    protected String deploymentIdFromDeploymentAnnotation;

    protected List<String> deploymentIdsForAutoCleanup = new ArrayList<String>();

    protected Throwable exception;

    protected ProcessEngineConfigurationImpl processEngineConfiguration;

    protected RepositoryService repositoryService;

    protected RuntimeService runtimeService;

    protected TaskService taskService;

    protected HistoryService historyService;

    protected ManagementService managementService;

    protected DynamicBpmnService dynamicBpmnService;

    @Override
    protected void setUp() throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected abstract void initializeProcessEngine();

    // Default: do nothing
    protected void closeDownProcessEngine() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void runBare() throws Throwable {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void validateHistoryData() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void assertAndEnsureCleanDb() throws Throwable {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void initializeServices() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void assertProcessNotEnded(final String processInstanceId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void assertProcessEnded(final String processInstanceId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void waitForJobExecutorToProcessAllJobs(long maxMillisToWait, long intervalMillis) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void waitForJobExecutorOnCondition(long maxMillisToWait, long intervalMillis, Callable<Boolean> condition) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void executeJobExecutorForTime(long maxMillisToWait, long intervalMillis) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void waitForJobExecutorToProcessAllJobsAndExecutableTimerJobs(long maxMillisToWait, long intervalMillis) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public BpmnModel createOneTaskTestProcess() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public BpmnModel createTwoTasksTestProcess() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public BpmnModel createOneTaskAndStartEventWithFormKeyProcess() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String deployOneTaskTestProcess() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String deployTwoTasksTestProcess() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    //
    // HELPERS
    //
    protected void assertHistoricTasksDeleteReason(ProcessInstance processInstance, String expectedDeleteReason, String... taskNames) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void assertHistoricActivitiesDeleteReason(ProcessInstance processInstance, String expectedDeleteReason, String... activityIds) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
