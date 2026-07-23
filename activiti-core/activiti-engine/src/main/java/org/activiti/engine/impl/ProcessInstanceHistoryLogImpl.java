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

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.List;
import org.activiti.engine.history.HistoricData;
import org.activiti.engine.history.HistoricProcessInstance;
import org.activiti.engine.history.ProcessInstanceHistoryLog;

/**
 */
public class ProcessInstanceHistoryLogImpl implements ProcessInstanceHistoryLog {

    protected HistoricProcessInstance historicProcessInstance;

    protected List<HistoricData> historicData = new ArrayList<HistoricData>();

    public ProcessInstanceHistoryLogImpl(HistoricProcessInstance historicProcessInstance) {
        this.historicProcessInstance = historicProcessInstance;
    }

    @Override
    public String getId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getBusinessKey() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getProcessDefinitionId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Date getStartTime() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Date getEndTime() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Long getDurationInMillis() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getStartUserId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getStartActivityId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getDeleteReason() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getSuperProcessInstanceId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getTenantId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<HistoricData> getHistoricData() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addHistoricData(HistoricData historicEvent) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addHistoricData(Collection<? extends HistoricData> historicEvents) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void orderHistoricData() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
