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
package org.activiti.engine.impl.util.json;

/*
 Copyright (c) 2002 JSON.org

 Permission is hereby granted, free of charge, to any person obtaining a copy
 of this software and associated documentation files (the "Software"), to deal
 in the Software without restriction, including without limitation the rights
 to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
 copies of the Software, and to permit persons to whom the Software is
 furnished to do so, subject to the following conditions:

 The above copyright notice and this permission notice shall be included in all
 copies or substantial portions of the Software.

 The Software shall be used for Good, not Evil.

 THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
 IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
 FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE
 AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER
 LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
 OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE
 SOFTWARE.
 */
import java.io.IOException;
import java.io.Writer;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeSet;

/**
 * A JSONObject is an unordered collection of name/value pairs. Its external form is a string wrapped in curly braces with colons between the names and values, and commas between the values and names.
 * The internal form is an object having <code>get</code> and <code>opt</code> methods for accessing the values by name, and <code>put</code> methods for adding or replacing values by name. The values
 * can be any of these types: <code>Boolean</code>, <code>JSONArray</code>, <code>JSONObject</code>, <code>Number</code>, <code>String</code>, or the <code>JSONObject.NULL</code> object. A JSONObject
 * constructor can be used to convert an external form JSON text into an internal form whose values can be retrieved with the <code>get</code> and <code>opt</code> methods, or to convert values into a
 * JSON text using the <code>put</code> and <code>toString</code> methods. A <code>get</code> method returns a value if one can be found, and throws an exception if one cannot be found. An
 * <code>opt</code> method returns a default value instead of throwing an exception, and so is useful for obtaining optional values.
 * <p>
 * The generic <code>get()</code> and <code>opt()</code> methods return an object, which you can cast or query for type. There are also typed <code>get</code> and <code>opt</code> methods that do type
 * checking and type coercion for you.
 * <p>
 * The <code>put</code> methods adds values to an object. For example,
 *
 * <pre>
 * myString = new JSONObject().put(&quot;JSON&quot;, &quot;Hello, World!&quot;).toString();
 * </pre>
 *
 * produces the string <code>{"JSON": "Hello, World"}</code>.
 * <p>
 * The texts produced by the <code>toString</code> methods strictly conform to the JSON syntax rules. The constructors are more forgiving in the texts they will accept:
 * <ul>
 * <li>An extra <code>,</code>&nbsp;<small>(comma)</small> may appear just before the closing brace.</li>
 * <li>Strings may be quoted with <code>'</code>&nbsp;<small>(single quote)</small>.</li>
 * <li>Strings do not need to be quoted at all if they do not begin with a quote or single quote, and if they do not contain leading or trailing spaces, and if they do not contain any of these
 * characters: <code>{ } [ ] / \ : , = ; #</code> and if they do not look like numbers and if they are not the reserved words <code>true</code>, <code>false</code>, or <code>null</code>.</li>
 * <li>Keys can be followed by <code>=</code> or <code>=></code> as well as by <code>:</code>.</li>
 * <li>Values can be followed by <code>;</code> <small>(semicolon)</small> as well as by <code>,</code> <small>(comma)</small>.</li>
 * <li>Numbers may have the <code>0-</code> <small>(octal)</small> or <code>0x-</code> <small>(hex)</small> prefix.</li>
 * </ul>
 *
 * @version 2010-01-05
 */
public class JSONObject {

    /**
     * JSONObject.NULL is equivalent to the value that JavaScript calls null, whilst Java's null is equivalent to the value that JavaScript calls undefined.
     */
    private static final class Null {

        protected final Object clone() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public boolean equals(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public String toString() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * The map where the JSONObject's properties are kept.
     */
    private Map map;

    /**
     * It is sometimes more convenient and less ambiguous to have a <code>NULL</code> object than to use Java's <code>null</code> value. <code>JSONObject.NULL.equals(null)</code> returns
     * <code>true</code>. <code>JSONObject.NULL.toString()</code> returns <code>"null"</code>.
     */
    public static final Object NULL = new Null();

    /**
     * Construct an empty JSONObject.
     */
    public JSONObject() {
        this.map = new HashMap();
    }

    /**
     * Construct a JSONObject from a subset of another JSONObject. An array of strings is used to identify the keys that should be copied. Missing keys are ignored.
     *
     * @param jo
     *          A JSONObject.
     * @param names
     *          An array of strings.
     * @throws JSONException
     * @exception JSONException
     *              If a value is a non-finite number or if a name is duplicated.
     */
    public JSONObject(JSONObject jo, String[] names) {
        this();
        for (int i = 0; i < names.length; i += 1) {
            try {
                putOnce(names[i], jo.opt(names[i]));
            } catch (Exception ignore) {
            }
        }
    }

    /**
     * Construct a JSONObject from a JSONTokener.
     *
     * @param x
     *          A JSONTokener object containing the source string.
     * @throws JSONException
     *           If there is a syntax error in the source string or a duplicated key.
     */
    public JSONObject(JSONTokener x) throws JSONException {
        this();
        char c;
        String key;
        if (x.nextClean() != '{') {
            throw x.syntaxError("A JSONObject text must begin with '{'");
        }
        for (; ; ) {
            c = x.nextClean();
            switch(c) {
                case 0:
                    throw x.syntaxError("A JSONObject text must end with '}'");
                case '}':
                    return;
                default:
                    x.back();
                    key = x.nextValue().toString();
            }
            /*
             * The key is followed by ':'. We will also tolerate '=' or '=>'.
             */
            c = x.nextClean();
            if (c == '=') {
                if (x.next() != '>') {
                    x.back();
                }
            } else if (c != ':') {
                throw x.syntaxError("Expected a ':' after a key");
            }
            putOnce(key, x.nextValue());
            /*
             * Pairs are separated by ','. We will also tolerate ';'.
             */
            switch(x.nextClean()) {
                case ';':
                case ',':
                    if (x.nextClean() == '}') {
                        return;
                    }
                    x.back();
                    break;
                case '}':
                    return;
                default:
                    throw x.syntaxError("Expected a ',' or '}'");
            }
        }
    }

    /**
     * Construct a JSONObject from a Map.
     *
     * @param map
     *          A map object that can be used to initialize the contents of the JSONObject.
     * @throws JSONException
     */
    public JSONObject(Map map) {
        this.map = new HashMap();
        if (map != null) {
            Iterator i = map.entrySet().iterator();
            while (i.hasNext()) {
                Map.Entry e = (Map.Entry) i.next();
                this.map.put(e.getKey(), wrap(e.getValue()));
            }
        }
    }

    /**
     * Construct a JSONObject from an Object using bean getters. It reflects on all of the public methods of the object. For each of the methods with no parameters and a name starting with
     * <code>"get"</code> or <code>"is"</code> followed by an uppercase letter, the method is invoked, and a key and the value returned from the getter method are put into the new JSONObject.
     *
     * The key is formed by removing the <code>"get"</code> or <code>"is"</code> prefix. If the second remaining character is not upper case, then the first character is converted to lower case.
     *
     * For example, if an object has a method named <code>"getName"</code>, and if the result of calling <code>object.getName()</code> is <code>"Larry Fine"</code>, then the JSONObject will contain
     * <code>"name": "Larry Fine"</code>.
     *
     * @param bean
     *          An object that has getter methods that should be used to make a JSONObject.
     */
    public JSONObject(Object bean) {
        this();
        populateMap(bean);
    }

    /**
     * Construct a JSONObject from an Object, using reflection to find the public members. The resulting JSONObject's keys will be the strings from the names array, and the values will be the field
     * values associated with those keys in the object. If a key is not found or not visible, then it will not be copied into the new JSONObject.
     *
     * @param object
     *          An object that has fields that should be used to make a JSONObject.
     * @param names
     *          An array of strings, the names of the fields to be obtained from the object.
     */
    public JSONObject(Object object, String[] names) {
        this();
        Class c = object.getClass();
        for (int i = 0; i < names.length; i += 1) {
            String name = names[i];
            try {
                putOpt(name, c.getField(name).get(object));
            } catch (Exception ignore) {
            }
        }
    }

    /**
     * Construct a JSONObject from a source JSON text string. This is the most commonly used JSONObject constructor.
     *
     * @param source
     *          A string beginning with <code>{</code>&nbsp;<small>(left brace)</small> and ending with <code>}</code> &nbsp;<small>(right brace)</small>.
     * @exception JSONException
     *              If there is a syntax error in the source string or a duplicated key.
     */
    public JSONObject(String source) throws JSONException {
        this(new JSONTokener(source));
    }

    public JSONObject accumulate(String key, Object value) throws JSONException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public JSONObject append(String key, Object value) throws JSONException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String doubleToString(double d) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Object get(String key) throws JSONException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean getBoolean(String key) throws JSONException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double getDouble(String key) throws JSONException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getInt(String key) throws JSONException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public JSONArray getJSONArray(String key) throws JSONException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public JSONObject getJSONObject(String key) throws JSONException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getLong(String key) throws JSONException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String[] getNames(JSONObject jo) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String[] getNames(Object object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getString(String key) throws JSONException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean has(String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public JSONObject increment(String key) throws JSONException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isNull(String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Iterator keys() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int length() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public JSONArray names() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String numberToString(Number n) throws JSONException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Object opt(String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean optBoolean(String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean optBoolean(String key, boolean defaultValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double optDouble(String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double optDouble(String key, double defaultValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int optInt(String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int optInt(String key, int defaultValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public JSONArray optJSONArray(String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public JSONObject optJSONObject(String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long optLong(String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long optLong(String key, long defaultValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String optString(String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String optString(String key, String defaultValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void populateMap(Object bean) {
        Class klass = bean.getClass();
        // If klass is a System class then set includeSuperClass to false.
        boolean includeSuperClass = klass.getClassLoader() != null;
        Method[] methods = (includeSuperClass) ? klass.getMethods() : klass.getDeclaredMethods();
        for (int i = 0; i < methods.length; i += 1) {
            try {
                Method method = methods[i];
                if (Modifier.isPublic(method.getModifiers())) {
                    String name = method.getName();
                    String key = "";
                    if (name.startsWith("get")) {
                        if (name.equals("getClass") || name.equals("getDeclaringClass")) {
                            key = "";
                        } else {
                            key = name.substring(3);
                        }
                    } else if (name.startsWith("is")) {
                        key = name.substring(2);
                    }
                    if (!key.isEmpty() && Character.isUpperCase(key.charAt(0)) && method.getParameterTypes().length == 0) {
                        if (key.length() == 1) {
                            key = key.toLowerCase();
                        } else if (!Character.isUpperCase(key.charAt(1))) {
                            key = key.substring(0, 1).toLowerCase() + key.substring(1);
                        }
                        Object result = method.invoke(bean, (Object[]) null);
                        map.put(key, wrap(result));
                    }
                }
            } catch (Exception ignore) {
            }
        }
    }

    public JSONObject put(String key, boolean value) throws JSONException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public JSONObject put(String key, Collection value) throws JSONException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public JSONObject put(String key, double value) throws JSONException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public JSONObject put(String key, int value) throws JSONException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public JSONObject put(String key, long value) throws JSONException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public JSONObject put(String key, Map value) throws JSONException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public JSONObject put(String key, Object value) throws JSONException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public JSONObject putOnce(String key, Object value) throws JSONException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public JSONObject putOpt(String key, Object value) throws JSONException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String quote(String string) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Object remove(String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Iterator sortedKeys() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Object stringToValue(String s) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static void testValidity(Object o) throws JSONException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public JSONArray toJSONArray(JSONArray names) throws JSONException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String toString(int indentFactor) throws JSONException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    String toString(int indentFactor, int indent) throws JSONException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static String valueToString(Object value) throws JSONException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static String valueToString(Object value, int indentFactor, int indent) throws JSONException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static Object wrap(Object object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Writer write(Writer writer) throws JSONException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
