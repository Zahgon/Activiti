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
package org.activiti.spring.boot;

import static java.util.Arrays.asList;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import java.util.List;
import org.activiti.engine.impl.history.HistoryLevel;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.core.io.support.ResourcePatternResolver;

@ConfigurationProperties("spring.activiti")
public class ActivitiProperties {

    private boolean checkProcessDefinitions = true;

    private boolean asyncExecutorActivate = true;

    private String deploymentName = "SpringAutoDeployment";

    private String mailServerHost = "localhost";

    private int mailServerPort = 1025;

    private String mailServerUserName;

    private String mailServerPassword;

    private String mailServerDefaultFrom;

    private boolean mailServerUseSsl;

    private boolean mailServerUseTls;

    private String databaseSchemaUpdate = "true";

    private String databaseSchema;

    private boolean dbHistoryUsed = false;

    private HistoryLevel historyLevel = HistoryLevel.NONE;

    private String processDefinitionLocationPrefix = ResourcePatternResolver.CLASSPATH_ALL_URL_PREFIX + "**/processes/";

    private List<String> processDefinitionLocationSuffixes = asList("**.bpmn20.xml", "**.bpmn");

    private List<String> customMybatisMappers;

    private List<String> customMybatisXMLMappers;

    private boolean useStrongUuids = true;

    private boolean copyVariablesToLocalForTasks = true;

    private String deploymentMode = "default";

    private boolean serializePOJOsInVariablesToJson = true;

    private String javaClassFieldForJackson = JsonTypeInfo.Id.CLASS.getDefaultPropertyName();

    private Integer processDefinitionCacheLimit;

    private String processDefinitionCacheName;

    private boolean disableExistingStartEventSubscriptions = false;

    public boolean isAsyncExecutorActivate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setAsyncExecutorActivate(boolean asyncExecutorActivate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isCheckProcessDefinitions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setCheckProcessDefinitions(boolean checkProcessDefinitions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getDeploymentName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setDeploymentName(String deploymentName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getDatabaseSchemaUpdate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setDatabaseSchemaUpdate(String databaseSchemaUpdate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getDatabaseSchema() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setDatabaseSchema(String databaseSchema) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isDbHistoryUsed() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setDbHistoryUsed(boolean isDbHistoryUsed) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HistoryLevel getHistoryLevel() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setHistoryLevel(HistoryLevel historyLevel) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getProcessDefinitionLocationPrefix() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setProcessDefinitionLocationPrefix(String processDefinitionLocationPrefix) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<String> getProcessDefinitionLocationSuffixes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setProcessDefinitionLocationSuffixes(List<String> processDefinitionLocationSuffixes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getMailServerHost() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setMailServerHost(String mailServerHost) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getMailServerPort() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setMailServerPort(int mailServerPort) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getMailServerUserName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setMailServerUserName(String mailServerUserName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getMailServerPassword() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setMailServerPassword(String mailServerPassword) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getMailServerDefaultFrom() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setMailServerDefaultFrom(String mailServerDefaultFrom) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isMailServerUseSsl() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setMailServerUseSsl(boolean mailServerUseSsl) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isMailServerUseTls() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setMailServerUseTls(boolean mailServerUseTls) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<String> getCustomMybatisMappers() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setCustomMybatisMappers(List<String> customMyBatisMappers) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<String> getCustomMybatisXMLMappers() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setCustomMybatisXMLMappers(List<String> customMybatisXMLMappers) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isUseStrongUuids() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setUseStrongUuids(boolean useStrongUuids) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isCopyVariablesToLocalForTasks() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setCopyVariablesToLocalForTasks(boolean copyVariablesToLocalForTasks) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getDeploymentMode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setDeploymentMode(String deploymentMode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isSerializePOJOsInVariablesToJson() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setSerializePOJOsInVariablesToJson(boolean serializePOJOsInVariablesToJson) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getJavaClassFieldForJackson() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setJavaClassFieldForJackson(String javaClassFieldForJackson) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Integer getProcessDefinitionCacheLimit() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setProcessDefinitionCacheLimit(Integer processDefinitionCacheLimit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getProcessDefinitionCacheName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setProcessDefinitionCacheName(String processDefinitionCacheName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setDisableExistingStartEventSubscriptions(boolean disableExistingStartEventSubscriptions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean shouldDisableExistingStartEventSubscriptions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
