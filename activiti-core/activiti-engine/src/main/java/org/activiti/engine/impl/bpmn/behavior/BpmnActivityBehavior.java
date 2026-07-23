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
package org.activiti.engine.impl.bpmn.behavior;

import java.io.Serializable;
import java.util.List;
import org.activiti.engine.ActivitiEngineAgenda;
import org.activiti.engine.ActivitiException;
import org.activiti.engine.delegate.event.ActivitiEventType;
import org.activiti.engine.delegate.event.impl.ActivitiEventBuilder;
import org.activiti.engine.impl.context.Context;
import org.activiti.engine.impl.persistence.entity.ExecutionEntity;
import org.activiti.engine.impl.persistence.entity.JobEntity;
import org.activiti.engine.impl.persistence.entity.TimerJobEntity;

/**
 * Helper class for implementing BPMN 2.0 activities, offering convenience methods specific to BPMN 2.0.
 * <p>
 * This class can be used by inheritance or aggregation.
 */
public class BpmnActivityBehavior implements Serializable {

    private static final long serialVersionUID = 1L;

    public void performDefaultOutgoingBehavior(ExecutionEntity activityExecution) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void dispatchJobCanceledEvents(ExecutionEntity activityExecution) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void performIgnoreConditionsOutgoingBehavior(ExecutionEntity activityExecution) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void performOutgoingBehavior(ExecutionEntity execution, boolean checkConditions, boolean throwExceptionIfExecutionStuck) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected ActivitiEngineAgenda getAgenda() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
