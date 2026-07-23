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

import java.io.BufferedReader;
import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;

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
/**
 * A JSONTokener takes a source string and extracts characters and tokens from it. It is used by the JSONObject and JSONArray constructors to parse JSON source strings.
 *
 * @version 2010-02-02
 */
public class JSONTokener {

    private int character;

    private boolean eof;

    private int index;

    private int line;

    private char previous;

    private Reader reader;

    private boolean usePrevious;

    /**
     * Construct a JSONTokener from a reader.
     *
     * @param reader
     *          A reader.
     */
    public JSONTokener(Reader reader) {
        this.reader = reader.markSupported() ? reader : new BufferedReader(reader);
        this.eof = false;
        this.usePrevious = false;
        this.previous = 0;
        this.index = 0;
        this.character = 1;
        this.line = 1;
    }

    /**
     * Construct a JSONTokener from a string.
     *
     * @param s
     *          A source string.
     */
    public JSONTokener(String s) {
        this(new StringReader(s));
    }

    public void back() throws JSONException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int dehexchar(char c) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean end() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean more() throws JSONException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public char next() throws JSONException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public char next(char c) throws JSONException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String next(int n) throws JSONException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public char nextClean() throws JSONException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String nextString(char quote) throws JSONException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String nextTo(char d) throws JSONException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String nextTo(String delimiters) throws JSONException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Object nextValue() throws JSONException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public char skipTo(char to) throws JSONException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public JSONException syntaxError(String message) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
