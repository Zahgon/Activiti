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
package org.activiti.engine.impl;

import java.sql.Connection;
import java.util.List;
import java.util.Map;
import org.activiti.engine.ActivitiException;
import org.activiti.engine.ActivitiIllegalArgumentException;
import org.activiti.engine.ManagementService;
import org.activiti.engine.event.EventLogEntry;
import org.activiti.engine.impl.cmd.CustomSqlExecution;
import org.activiti.engine.impl.cmd.DeleteDeadLetterJobCmd;
import org.activiti.engine.impl.cmd.DeleteEventLogEntry;
import org.activiti.engine.impl.cmd.DeleteJobCmd;
import org.activiti.engine.impl.cmd.DeleteTimerJobCmd;
import org.activiti.engine.impl.cmd.ExecuteCustomSqlCmd;
import org.activiti.engine.impl.cmd.ExecuteJobCmd;
import org.activiti.engine.impl.cmd.GetEventLogEntriesCmd;
import org.activiti.engine.impl.cmd.GetJobExceptionStacktraceCmd;
import org.activiti.engine.impl.cmd.GetPropertiesCmd;
import org.activiti.engine.impl.cmd.GetTableCountCmd;
import org.activiti.engine.impl.cmd.GetTableMetaDataCmd;
import org.activiti.engine.impl.cmd.GetTableNameCmd;
import org.activiti.engine.impl.cmd.JobType;
import org.activiti.engine.impl.cmd.MoveDeadLetterJobToExecutableJobCmd;
import org.activiti.engine.impl.cmd.MoveJobToDeadLetterJobCmd;
import org.activiti.engine.impl.cmd.MoveTimerToExecutableJobCmd;
import org.activiti.engine.impl.cmd.SetJobRetriesCmd;
import org.activiti.engine.impl.cmd.SetTimerJobRetriesCmd;
import org.activiti.engine.impl.db.DbSqlSession;
import org.activiti.engine.impl.db.DbSqlSessionFactory;
import org.activiti.engine.impl.interceptor.Command;
import org.activiti.engine.impl.interceptor.CommandConfig;
import org.activiti.engine.impl.interceptor.CommandContext;
import org.activiti.engine.management.TableMetaData;
import org.activiti.engine.management.TablePageQuery;
import org.activiti.engine.runtime.DeadLetterJobQuery;
import org.activiti.engine.runtime.Job;
import org.activiti.engine.runtime.JobQuery;
import org.activiti.engine.runtime.SuspendedJobQuery;
import org.activiti.engine.runtime.TimerJobQuery;

/**
 */
public class ManagementServiceImpl extends ServiceImpl implements ManagementService {

    public Map<String, Long> getTableCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getTableName(Class<?> activitiEntityClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TableMetaData getTableMetaData(String tableName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void executeJob(String jobId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Job moveTimerToExecutableJob(String jobId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Job moveJobToDeadLetterJob(String jobId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Job moveDeadLetterJobToExecutableJob(String jobId, int retries) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void deleteJob(String jobId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void deleteTimerJob(String jobId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void deleteDeadLetterJob(String jobId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setJobRetries(String jobId, int retries) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setTimerJobRetries(String jobId, int retries) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TablePageQuery createTablePageQuery() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public JobQuery createJobQuery() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TimerJobQuery createTimerJobQuery() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SuspendedJobQuery createSuspendedJobQuery() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public DeadLetterJobQuery createDeadLetterJobQuery() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getJobExceptionStacktrace(String jobId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getTimerJobExceptionStacktrace(String jobId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getSuspendedJobExceptionStacktrace(String jobId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getDeadLetterJobExceptionStacktrace(String jobId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<String, String> getProperties() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String databaseSchemaUpgrade(final Connection connection, final String catalog, final String schema) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public <T> T executeCommand(Command<T> command) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public <T> T executeCommand(CommandConfig config, Command<T> command) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <MapperType, ResultType> ResultType executeCustomSql(CustomSqlExecution<MapperType, ResultType> customSqlExecution) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<EventLogEntry> getEventLogEntries(Long startLogNr, Long pageSize) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<EventLogEntry> getEventLogEntriesByProcessInstanceId(String processInstanceId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void deleteEventLogEntry(long logNr) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
