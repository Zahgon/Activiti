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

import static java.util.Arrays.asList;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.List;
import java.util.Locale;
import javax.xml.datatype.DatatypeFactory;
import javax.xml.datatype.Duration;
import org.activiti.engine.ActivitiIllegalArgumentException;
import org.activiti.engine.api.internal.Internal;
import org.activiti.engine.impl.util.TimeZoneUtil;
import org.activiti.engine.runtime.ClockReader;
import org.joda.time.DateTimeZone;
import org.joda.time.format.ISODateTimeFormat;

@Internal
public class DurationHelper {

    private Calendar start;

    private Calendar end;

    private Duration period;

    private boolean isRepeat;

    private int times;

    private int maxIterations = -1;

    private boolean repeatWithNoBounds;

    private DatatypeFactory datatypeFactory;

    public Calendar getStart() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Calendar getEnd() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Duration getPeriod() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isRepeat() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getTimes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected ClockReader clockReader;

    public DurationHelper(String expressionS, int maxIterations, ClockReader clockReader) throws Exception {
        this.clockReader = clockReader;
        this.maxIterations = maxIterations;
        List<String> expression = asList(expressionS.split("/"));
        datatypeFactory = DatatypeFactory.newInstance();
        if (expression.size() > 3 || expression.isEmpty()) {
            throw new ActivitiIllegalArgumentException("Cannot parse duration");
        }
        if (expression.getFirst().startsWith("R")) {
            isRepeat = true;
            times = expression.getFirst().length() == 1 ? Integer.MAX_VALUE - 1 : Integer.parseInt(expression.getFirst().substring(1));
            if (expression.getFirst().equals("R")) {
                // R without params
                repeatWithNoBounds = true;
            }
            expression = expression.subList(1, expression.size());
        }
        if (isDuration(expression.getFirst())) {
            period = parsePeriod(expression.getFirst());
            end = expression.size() == 1 ? null : parseDate(expression.get(1));
        } else {
            start = parseDate(expression.getFirst());
            if (isDuration(expression.get(1))) {
                period = parsePeriod(expression.get(1));
            } else {
                end = parseDate(expression.get(1));
                period = datatypeFactory.newDuration(end.getTimeInMillis() - start.getTimeInMillis());
            }
        }
        if (start == null) {
            start = clockReader.getCurrentCalendar();
        }
    }

    public DurationHelper(String expressionS, ClockReader clockReader) throws Exception {
        this(expressionS, -1, clockReader);
    }

    public Calendar getCalendarAfter() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Calendar getCalendarAfter(Calendar time) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Boolean isValidDate(Date newTimer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Date getDateAfter() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Calendar getDateAfterRepeat(Calendar date) {
        Calendar current = TimeZoneUtil.convertToTimeZone(start, date.getTimeZone());
        if (repeatWithNoBounds) {
            while (current.before(date) || current.equals(date)) {
                // As long as current date is not past the engine date, we keep looping
                Calendar newTime = add(current, period);
                if (newTime.equals(current) || newTime.before(current)) {
                    break;
                }
                current = newTime;
            }
        } else {
            int maxLoops = times;
            if (maxIterations > 0) {
                maxLoops = maxIterations - times;
            }
            for (int i = 0; i < maxLoops + 1 && !current.after(date); i++) {
                current = add(current, period);
            }
        }
        return current.before(date) ? date : TimeZoneUtil.convertToTimeZone(current, clockReader.getCurrentTimeZone());
    }

    protected Calendar add(Calendar date, Duration duration) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected Calendar parseDate(String date) throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected Duration parsePeriod(String period) throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected boolean isDuration(String time) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
