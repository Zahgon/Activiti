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
package org.activiti.engine.impl.event.logger.handler;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import org.activiti.engine.delegate.event.ActivitiVariableEvent;
import org.activiti.engine.impl.variable.BooleanType;
import org.activiti.engine.impl.variable.DateType;
import org.activiti.engine.impl.variable.DoubleType;
import org.activiti.engine.impl.variable.IntegerType;
import org.activiti.engine.impl.variable.LongStringType;
import org.activiti.engine.impl.variable.LongType;
import org.activiti.engine.impl.variable.SerializableType;
import org.activiti.engine.impl.variable.ShortType;
import org.activiti.engine.impl.variable.StringType;
import org.activiti.engine.impl.variable.UUIDType;
import org.activiti.engine.impl.variable.VariableType;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 */
public abstract class VariableEventHandler extends AbstractDatabaseEventLoggerEventHandler {

    private static final Logger logger = LoggerFactory.getLogger(VariableEventHandler.class);

    public static final String TYPE_BOOLEAN = "boolean";

    public static final String TYPE_STRING = "string";

    public static final String TYPE_SHORT = "short";

    public static final String TYPE_INTEGER = "integer";

    public static final String TYPE_DOUBLE = "double";

    public static final String TYPE_LONG = "long";

    public static final String TYPE_DATE = "date";

    public static final String TYPE_UUID = "uuid";

    public static final String TYPE_JSON = "json";

    protected Map<String, Object> createData(ActivitiVariableEvent variableEvent) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
