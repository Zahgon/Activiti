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
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/**
 * A JSONArray is an ordered sequence of values. Its external text form is a string wrapped in square brackets with commas separating the values. The internal form is an object having <code>get</code>
 * and <code>opt</code> methods for accessing the values by index, and <code>put</code> methods for adding or replacing values. The values can be any of these types: <code>Boolean</code>,
 * <code>JSONArray</code>, <code>JSONObject</code>, <code>Number</code>, <code>String</code>, or the <code>JSONObject.NULL object</code>.
 * <p>
 * The constructor can convert a JSON text into a Java object. The <code>toString</code> method converts to JSON text.
 * <p>
 * A <code>get</code> method returns a value if one can be found, and throws an exception if one cannot be found. An <code>opt</code> method returns a default value instead of throwing an exception,
 * and so is useful for obtaining optional values.
 * <p>
 * The generic <code>get()</code> and <code>opt()</code> methods return an object which you can cast or query for type. There are also typed <code>get</code> and <code>opt</code> methods that do type
 * checking and type coercion for you.
 * <p>
 * The texts produced by the <code>toString</code> methods strictly conform to JSON syntax rules. The constructors are more forgiving in the texts they will accept:
 * <ul>
 * <li>An extra <code>,</code>&nbsp;<small>(comma)</small> may appear just before the closing bracket.</li>
 * <li>The <code>null</code> value will be inserted when there is <code>,</code> &nbsp;<small>(comma)</small> elision.</li>
 * <li>Strings may be quoted with <code>'</code>&nbsp;<small>(single quote)</small>.</li>
 * <li>Strings do not need to be quoted at all if they do not begin with a quote or single quote, and if they do not contain leading or trailing spaces, and if they do not contain any of these
 * characters: <code>{ } [ ] / \ : , = ; #</code> and if they do not look like numbers and if they are not the reserved words <code>true</code>, <code>false</code>, or <code>null</code>.</li>
 * <li>Values can be separated by <code>;</code> <small>(semicolon)</small> as well as by <code>,</code> <small>(comma)</small>.</li>
 * <li>Numbers may have the <code>0x-</code> <small>(hex)</small> prefix.</li>
 * </ul>
 *
 * @version 2009-04-14
 */
public class JSONArray {

    /**
     * The arrayList where the JSONArray's properties are kept.
     */
    @SuppressWarnings("unchecked")
    private ArrayList myArrayList;

    /**
     * Construct an empty JSONArray.
     */
    @SuppressWarnings("unchecked")
    public JSONArray() {
        this.myArrayList = new ArrayList();
    }

    /**
     * Construct a JSONArray from a JSONTokener.
     *
     * @param x
     *          A JSONTokener
     * @throws JSONException
     *           If there is a syntax error.
     */
    @SuppressWarnings("unchecked")
    public JSONArray(JSONTokener x) throws JSONException {
        this();
        char c = x.nextClean();
        char q;
        if (c == '[') {
            q = ']';
        } else if (c == '(') {
            q = ')';
        } else {
            throw x.syntaxError("A JSONArray text must start with '['");
        }
        if (x.nextClean() == ']') {
            return;
        }
        x.back();
        for (; ; ) {
            if (x.nextClean() == ',') {
                x.back();
                this.myArrayList.add(null);
            } else {
                x.back();
                this.myArrayList.add(x.nextValue());
            }
            c = x.nextClean();
            switch(c) {
                case ';':
                case ',':
                    if (x.nextClean() == ']') {
                        return;
                    }
                    x.back();
                    break;
                case ']':
                case ')':
                    if (q != c) {
                        throw x.syntaxError("Expected a '" + Character.valueOf(q) + "'");
                    }
                    return;
                default:
                    throw x.syntaxError("Expected a ',' or ']'");
            }
        }
    }

    /**
     * Construct a JSONArray from a source JSON text.
     *
     * @param source
     *          A string that begins with <code>[</code>&nbsp;<small>(left bracket)</small> and ends with <code>]</code> &nbsp;<small>(right bracket)</small>.
     * @throws JSONException
     *           If there is a syntax error.
     */
    public JSONArray(String source) throws JSONException {
        this(new JSONTokener(source));
    }

    /**
     * Construct a JSONArray from a Collection.
     *
     * @param collection
     *          A Collection.
     */
    @SuppressWarnings("unchecked")
    public JSONArray(Collection collection) {
        this.myArrayList = new ArrayList();
        if (collection != null) {
            Iterator iter = collection.iterator();
            while (iter.hasNext()) {
                Object o = iter.next();
                this.myArrayList.add(JSONObject.wrap(o));
            }
        }
    }

    /**
     * Construct a JSONArray from an array
     *
     * @throws JSONException
     *           If not an array.
     */
    public JSONArray(Object array) throws JSONException {
        this();
        if (array.getClass().isArray()) {
            int length = Array.getLength(array);
            for (int i = 0; i < length; i += 1) {
                this.put(JSONObject.wrap(Array.get(array, i)));
            }
        } else {
            throw new JSONException("JSONArray initial value should be a string or collection or array.");
        }
    }

    public Object get(int index) throws JSONException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean getBoolean(int index) throws JSONException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double getDouble(int index) throws JSONException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getInt(int index) throws JSONException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public JSONArray getJSONArray(int index) throws JSONException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public JSONObject getJSONObject(int index) throws JSONException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getLong(int index) throws JSONException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getString(int index) throws JSONException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isNull(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String join(String separator) throws JSONException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int length() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Object opt(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean optBoolean(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean optBoolean(int index, boolean defaultValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double optDouble(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double optDouble(int index, double defaultValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int optInt(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int optInt(int index, int defaultValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public JSONArray optJSONArray(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public JSONObject optJSONObject(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long optLong(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long optLong(int index, long defaultValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String optString(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String optString(int index, String defaultValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public JSONArray put(boolean value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public JSONArray put(Collection value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public JSONArray put(double value) throws JSONException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public JSONArray put(int value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public JSONArray put(long value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public JSONArray put(Map value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public JSONArray put(Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public JSONArray put(int index, boolean value) throws JSONException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public JSONArray put(int index, Collection value) throws JSONException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public JSONArray put(int index, double value) throws JSONException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public JSONArray put(int index, int value) throws JSONException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public JSONArray put(int index, long value) throws JSONException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public JSONArray put(int index, Map value) throws JSONException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public JSONArray put(int index, Object value) throws JSONException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Object remove(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public JSONObject toJSONObject(JSONArray names) throws JSONException {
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

    public Writer write(Writer writer) throws JSONException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
