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
package org.activiti.engine.impl.calendar;

import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.Map;
import org.activiti.engine.ActivitiIllegalArgumentException;
import org.activiti.engine.api.internal.Internal;
import org.activiti.engine.impl.context.Context;

@Internal
public class DefaultBusinessCalendar implements BusinessCalendar {

    private static Map<String, Integer> units = new HashMap<String, Integer>();

    static {
        units.put("millis", Calendar.MILLISECOND);
        units.put("seconds", Calendar.SECOND);
        units.put("second", Calendar.SECOND);
        units.put("minute", Calendar.MINUTE);
        units.put("minutes", Calendar.MINUTE);
        units.put("hour", Calendar.HOUR);
        units.put("hours", Calendar.HOUR);
        units.put("day", Calendar.DAY_OF_YEAR);
        units.put("days", Calendar.DAY_OF_YEAR);
        units.put("week", Calendar.WEEK_OF_YEAR);
        units.put("weeks", Calendar.WEEK_OF_YEAR);
        units.put("month", Calendar.MONTH);
        units.put("months", Calendar.MONTH);
        units.put("year", Calendar.YEAR);
        units.put("years", Calendar.YEAR);
    }

    @Override
    public Date resolveDuedate(String duedateDescription, int maxIterations) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Date resolveDuedate(String duedate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Boolean validateDuedate(String duedateDescription, int maxIterations, Date endDate, Date newTimer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Date resolveEndDate(String endDate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected Date addSingleUnitQuantity(Date startDate, String singleUnitQuantity) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
