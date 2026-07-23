/*
 * Included from Quartz Scheduler https://github.com/quartz-scheduler/quartz/blob/quartz-1.8.4/quartz/src/main/java/org/quartz/CronExpression.java
 *
 * Copyright 2001-2009 Terracotta, Inc.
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

import java.io.Serializable;
import java.text.ParseException;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.SortedSet;
import java.util.StringTokenizer;
import java.util.TimeZone;
import java.util.TreeSet;
import org.activiti.engine.runtime.ClockReader;

/**
 * Provides a parser and evaluator for unix-like cron expressions. Cron expressions provide the ability to specify complex time combinations such as &quot;At 8:00am every Monday through Friday&quot;
 * or &quot;At 1:30am every last Friday of the month&quot;.
 * <P>
 * Cron expressions are comprised of 6 required fields and one optional field separated by white space. The fields respectively are described as follows:
 *
 * <table cellspacing="8">
 * <tr>
 * <th align="left">Field Name</th>
 * <th align="left">&nbsp;</th>
 * <th align="left">Allowed Values</th>
 * <th align="left">&nbsp;</th>
 * <th align="left">Allowed Special Characters</th>
 * </tr>
 * <tr>
 * <td align="left"><code>Seconds</code></td>
 * <td align="left">&nbsp;</th>
 * <td align="left"><code>0-59</code></td>
 * <td align="left">&nbsp;</th>
 * <td align="left"><code>, - * /</code></td>
 * </tr>
 * <tr>
 * <td align="left"><code>Minutes</code></td>
 * <td align="left">&nbsp;</th>
 * <td align="left"><code>0-59</code></td>
 * <td align="left">&nbsp;</th>
 * <td align="left"><code>, - * /</code></td>
 * </tr>
 * <tr>
 * <td align="left"><code>Hours</code></td>
 * <td align="left">&nbsp;</th>
 * <td align="left"><code>0-23</code></td>
 * <td align="left">&nbsp;</th>
 * <td align="left"><code>, - * /</code></td>
 * </tr>
 * <tr>
 * <td align="left"><code>Day-of-month</code></td>
 * <td align="left">&nbsp;</th>
 * <td align="left"><code>1-31</code></td>
 * <td align="left">&nbsp;</th>
 * <td align="left"><code>, - * ? / L W</code></td>
 * </tr>
 * <tr>
 * <td align="left"><code>Month</code></td>
 * <td align="left">&nbsp;</th>
 * <td align="left"><code>1-12 or JAN-DEC</code></td>
 * <td align="left">&nbsp;</th>
 * <td align="left"><code>, - * /</code></td>
 * </tr>
 * <tr>
 * <td align="left"><code>Day-of-Week</code></td>
 * <td align="left">&nbsp;</th>
 * <td align="left"><code>1-7 or SUN-SAT</code></td>
 * <td align="left">&nbsp;</th>
 * <td align="left"><code>, - * ? / L #</code></td>
 * </tr>
 * <tr>
 * <td align="left"><code>Year (Optional)</code></td>
 * <td align="left">&nbsp;</th>
 * <td align="left"><code>empty, 1970-2199</code></td>
 * <td align="left">&nbsp;</th>
 * <td align="left"><code>, - * /</code></td>
 * </tr>
 * </table>
 * <P>
 * The '*' character is used to specify all values. For example, &quot;*&quot; in the minute field means &quot;every minute&quot;.
 * <P>
 * The '?' character is allowed for the day-of-month and day-of-week fields. It is used to specify 'no specific value'. This is useful when you need to specify something in one of the two fields, but
 * not the other.
 * <P>
 * The '-' character is used to specify ranges For example &quot;10-12&quot; in the hour field means &quot;the hours 10, 11 and 12&quot;.
 * <P>
 * The ',' character is used to specify additional values. For example &quot;MON,WED,FRI&quot; in the day-of-week field means &quot;the days Monday, Wednesday, and Friday&quot;.
 * <P>
 * The '/' character is used to specify increments. For example &quot;0/15&quot; in the seconds field means &quot;the seconds 0, 15, 30, and 45&quot;. And &quot;5/15&quot; in the seconds field means
 * &quot;the seconds 5, 20, 35, and 50&quot;. Specifying '*' before the '/' is equivalent to specifying 0 is the value to start with. Essentially, for each field in the expression, there is a set of
 * numbers that can be turned on or off. For seconds and minutes, the numbers range from 0 to 59. For hours 0 to 23, for days of the month 0 to 31, and for months 1 to 12. The &quot;/&quot; character
 * simply helps you turn on every &quot;nth&quot; value in the given set. Thus &quot;7/6&quot; in the month field only turns on month &quot;7&quot;, it does NOT mean every 6th month, please note that
 * subtlety.
 * <P>
 * The 'L' character is allowed for the day-of-month and day-of-week fields. This character is short-hand for &quot;last&quot;, but it has different meaning in each of the two fields. For example, the
 * value &quot;L&quot; in the day-of-month field means &quot;the last day of the month&quot; - day 31 for January, day 28 for February on non-leap years. If used in the day-of-week field by itself, it
 * simply means &quot;7&quot; or &quot;SAT&quot;. But if used in the day-of-week field after another value, it means &quot;the last xxx day of the month&quot; - for example &quot;6L&quot; means
 * &quot;the last friday of the month&quot;. You can also specify an offset from the last day of the month, such as "L-3" which would mean the third-to-last day of the calendar month. <i>When using
 * the 'L' option, it is important not to specify lists, or ranges of values, as you'll get confusing/unexpected results.</i>
 * <P>
 * The 'W' character is allowed for the day-of-month field. This character is used to specify the weekday (Monday-Friday) nearest the given day. As an example, if you were to specify &quot;15W&quot;
 * as the value for the day-of-month field, the meaning is: &quot;the nearest weekday to the 15th of the month&quot;. So if the 15th is a Saturday, the trigger will fire on Friday the 14th. If the
 * 15th is a Sunday, the trigger will fire on Monday the 16th. If the 15th is a Tuesday, then it will fire on Tuesday the 15th. However if you specify &quot;1W&quot; as the value for day-of-month, and
 * the 1st is a Saturday, the trigger will fire on Monday the 3rd, as it will not 'jump' over the boundary of a month's days. The 'W' character can only be specified when the day-of-month is a single
 * day, not a range or list of days.
 * <P>
 * The 'L' and 'W' characters can also be combined for the day-of-month expression to yield 'LW', which translates to &quot;last weekday of the month&quot;.
 * <P>
 * The '#' character is allowed for the day-of-week field. This character is used to specify &quot;the nth&quot; XXX day of the month. For example, the value of &quot;6#3&quot; in the day-of-week
 * field means the third Friday of the month (day 6 = Friday and &quot;#3&quot; = the 3rd one in the month). Other examples: &quot;2#1&quot; = the first Monday of the month and &quot;4#5&quot; = the
 * fifth Wednesday of the month. Note that if you specify &quot;#5&quot; and there is not 5 of the given day-of-week in the month, then no firing will occur that month. If the '#' character is used,
 * there can only be one expression in the day-of-week field (&quot;3#1,6#3&quot; is not valid, since there are two expressions).
 * <P>
 * <!--The 'C' character is allowed for the day-of-month and day-of-week fields. This character is short-hand for "calendar". This means values are calculated against the associated calendar, if any.
 * If no calendar is associated, then it is equivalent to having an all-inclusive calendar. A value of "5C" in the day-of-month field means "the first day included by the calendar on or after the
 * 5th". A value of "1C" in the day-of-week field means "the first day included by the calendar on or after Sunday".-->
 * <P>
 * The legal characters and the names of months and days of the week are not case sensitive.
 *
 * <p>
 * <b>NOTES:</b>
 * <ul>
 * <li>Support for specifying both a day-of-week and a day-of-month value is not complete (you'll need to use the '?' character in one of these fields).</li>
 * <li>Overflowing ranges is supported - that is, having a larger number on the left hand side than the right. You might do 22-2 to catch 10 o'clock at night until 2 o'clock in the morning, or you
 * might have NOV-FEB. It is very important to note that overuse of overflowing ranges creates ranges that don't make sense and no effort has been made to determine which interpretation CronExpression
 * chooses. An example would be "0 0 14-6 ? * FRI-MON".</li>
 * </ul>
 * </p>
 *
 * @author Sharada Jambula, James House
 * @author Contributions from Mads Henderson
 * @author Refactoring from CronTrigger to CronExpression by Aaron Craven
 */
public class CronExpression implements Serializable, Cloneable {

    private static final long serialVersionUID = 12423409423L;

    protected static final int SECOND = 0;

    protected static final int MINUTE = 1;

    protected static final int HOUR = 2;

    protected static final int DAY_OF_MONTH = 3;

    protected static final int MONTH = 4;

    protected static final int DAY_OF_WEEK = 5;

    protected static final int YEAR = 6;

    // '*'
    protected static final int ALL_SPEC_INT = 99;

    // '?'
    protected static final int NO_SPEC_INT = 98;

    protected static final Integer ALL_SPEC = Integer.valueOf(ALL_SPEC_INT);

    protected static final Integer NO_SPEC = Integer.valueOf(NO_SPEC_INT);

    protected static final Map<String, Integer> monthMap = new HashMap<String, Integer>(20);

    protected static final Map<String, Integer> dayMap = new HashMap<String, Integer>(60);

    static {
        monthMap.put("JAN", Integer.valueOf(0));
        monthMap.put("FEB", Integer.valueOf(1));
        monthMap.put("MAR", Integer.valueOf(2));
        monthMap.put("APR", Integer.valueOf(3));
        monthMap.put("MAY", Integer.valueOf(4));
        monthMap.put("JUN", Integer.valueOf(5));
        monthMap.put("JUL", Integer.valueOf(6));
        monthMap.put("AUG", Integer.valueOf(7));
        monthMap.put("SEP", Integer.valueOf(8));
        monthMap.put("OCT", Integer.valueOf(9));
        monthMap.put("NOV", Integer.valueOf(10));
        monthMap.put("DEC", Integer.valueOf(11));
        dayMap.put("SUN", Integer.valueOf(1));
        dayMap.put("MON", Integer.valueOf(2));
        dayMap.put("TUE", Integer.valueOf(3));
        dayMap.put("WED", Integer.valueOf(4));
        dayMap.put("THU", Integer.valueOf(5));
        dayMap.put("FRI", Integer.valueOf(6));
        dayMap.put("SAT", Integer.valueOf(7));
    }

    private String cronExpression;

    private TimeZone timeZone;

    protected transient TreeSet<Integer> seconds;

    protected transient TreeSet<Integer> minutes;

    protected transient TreeSet<Integer> hours;

    protected transient TreeSet<Integer> daysOfMonth;

    protected transient TreeSet<Integer> months;

    protected transient TreeSet<Integer> daysOfWeek;

    protected transient TreeSet<Integer> years;

    protected transient boolean lastdayOfWeek;

    protected transient int nthdayOfWeek;

    protected transient boolean lastdayOfMonth;

    protected transient boolean nearestWeekday;

    protected transient int lastdayOffset;

    protected transient boolean expressionParsed;

    public static final int MAX_YEAR = Calendar.getInstance().get(Calendar.YEAR) + 100;

    private ClockReader clockReader;

    /**
     * Constructs a new <CODE>CronExpression</CODE> based on the specified parameter.
     *
     * @param cronExpression
     *          String representation of the cron expression the new object should represent
     * @param clockReader
     *          The reader which will provide the current time
     * @param timeZone
     *          The time zone that will be used for calculations
     *
     * @throws java.text.ParseException
     *           if the string expression cannot be parsed into a valid <CODE>CronExpression</CODE>
     */
    public CronExpression(String cronExpression, ClockReader clockReader, TimeZone timeZone) throws ParseException {
        this(cronExpression, clockReader);
        this.timeZone = timeZone;
    }

    /**
     * Constructs a new <CODE>CronExpression</CODE> based on the specified parameter.
     *
     * @param cronExpression
     *          String representation of the cron expression the new object should represent
     * @throws java.text.ParseException
     *           if the string expression cannot be parsed into a valid <CODE>CronExpression</CODE>
     */
    public CronExpression(String cronExpression, ClockReader clockReader) throws ParseException {
        if (cronExpression == null) {
            throw new IllegalArgumentException("cronExpression cannot be null");
        }
        this.clockReader = clockReader;
        this.cronExpression = cronExpression.toUpperCase(Locale.US);
        buildExpression(this.cronExpression);
    }

    public TimeZone getTimeZone() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setTimeZone(TimeZone timeZone) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // //////////////////////////////////////////////////////////////////////////
    //
    // Expression Parsing Functions
    //
    // //////////////////////////////////////////////////////////////////////////
    protected void buildExpression(String expression) throws ParseException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected int storeExpressionVals(int pos, String s, int type) throws ParseException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected int checkNext(int pos, String s, int val, int type) throws ParseException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected int skipWhiteSpace(int i, String s) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected int findNextWhiteSpace(int i, String s) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void addToSet(int val, int end, int incr, int type) throws ParseException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected TreeSet<Integer> getSet(int type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected ValueSet getValue(int v, String s, int i) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected int getNumericValue(String s, int i) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected int getMonthNumber(String s) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected int getDayOfWeekNumber(String s) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // //////////////////////////////////////////////////////////////////////////
    //
    // Computation Functions
    //
    // //////////////////////////////////////////////////////////////////////////
    public Date getTimeAfter(Date afterTime) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Calendar getTimeAfter(Calendar afterTime) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void setCalendarHour(Calendar cal, int hour) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected boolean isLeapYear(int year) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected int getLastDayOfMonth(int monthNum, int year) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}

class ValueSet {

    public int value;

    public int pos;
}
