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
package org.activiti.common.util;

import java.text.MessageFormat;
import java.time.*;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeFormatterBuilder;
import java.util.Date;

public class DateFormatterProvider {

    private String dateFormatPattern;

    private ZoneId zoneId = ZoneOffset.UTC;

    public DateFormatterProvider(String dateFormatPattern) {
        this.dateFormatPattern = dateFormatPattern;
    }

    public ZoneId getZoneId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getDateFormatPattern() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setDateFormatPattern(String dateFormatPattern) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Date parse(String value) throws DateTimeException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Date toDate(Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
