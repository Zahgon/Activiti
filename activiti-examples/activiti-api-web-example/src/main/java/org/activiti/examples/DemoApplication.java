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

import java.util.List;
import java.util.Map;
import org.activiti.api.process.model.ProcessDefinition;
import org.activiti.api.process.model.ProcessInstance;
import org.activiti.api.process.model.builders.ProcessPayloadBuilder;
import org.activiti.api.process.runtime.ProcessRuntime;
import org.activiti.api.process.runtime.connector.Connector;
import org.activiti.api.runtime.shared.query.Pageable;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
public class DemoApplication implements CommandLineRunner {

    private ProcessRuntime processRuntime;

    public DemoApplication(ProcessRuntime processRuntime) {
        this.processRuntime = processRuntime;
    }

    public static void main(String[] args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @PostMapping("/documents")
    public String processFile(@RequestBody String content) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @GetMapping("/process-definitions")
    public List<ProcessDefinition> getProcessDefinition() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void run(String... args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Bean
    public Connector processTextConnector() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Bean
    public Connector tagTextConnector() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Bean
    public Connector discardTextConnector() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
