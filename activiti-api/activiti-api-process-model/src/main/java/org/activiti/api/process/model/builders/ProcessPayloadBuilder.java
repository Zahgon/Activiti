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
package org.activiti.api.process.model.builders;

import org.activiti.api.process.model.ProcessInstance;
import org.activiti.api.process.model.payloads.CreateProcessInstancePayload;
import org.activiti.api.process.model.payloads.DeleteProcessPayload;
import org.activiti.api.process.model.payloads.GetProcessInstancesPayload;
import org.activiti.api.process.model.payloads.ResumeProcessPayload;
import org.activiti.api.process.model.payloads.StartProcessPayload;
import org.activiti.api.process.model.payloads.SuspendProcessPayload;

public class ProcessPayloadBuilder {

    public static StartProcessPayloadBuilder start() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static CreateProcessPayloadBuilder create() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static StartProcessPayloadBuilder start(StartProcessPayload from) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static CreateProcessPayloadBuilder create(CreateProcessInstancePayload from) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static DeleteProcessPayloadBuilder delete() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static SuspendProcessPayloadBuilder suspend() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ResumeProcessPayloadBuilder resume() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static UpdateProcessPayloadBuilder update() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static GetVariablesPayloadBuilder variables() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static SetVariablesPayloadBuilder setVariables() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static SetVariablesPayloadBuilder setVariables(ProcessInstance processInstance) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static SetVariablesPayloadBuilder setVariables(String processInstanceId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static RemoveVariablesPayloadBuilder removeVariables() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static SignalPayloadBuilder signal() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static GetProcessDefinitionsPayloadBuilder processDefinitions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static GetProcessInstancesPayloadBuilder processInstances() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static GetProcessInstancesPayload subprocesses(String parentProcessInstanceId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static GetProcessInstancesPayload subprocesses(ProcessInstance parentProcessInstance) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /* shortcuts - This needs to be justified and validated before adding any new one*/
    public static SuspendProcessPayload suspend(String processInstanceId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static SuspendProcessPayload suspend(ProcessInstance processInstance) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ResumeProcessPayload resume(String processInstanceId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ResumeProcessPayload resume(ProcessInstance processInstance) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static DeleteProcessPayload delete(String processInstanceId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static DeleteProcessPayload delete(ProcessInstance processInstance) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
