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
import java.util.Iterator;

/**
 * This provides static methods to convert an XML text into a JSONObject, and to covert a JSONObject into an XML text.
 *
 * @version 2009-12-12
 */
public class XML {

    /**
     * The Character '&'.
     */
    public static final Character AMP = Character.valueOf('&');

    /**
     * The Character '''.
     */
    public static final Character APOS = Character.valueOf('\'');

    /**
     * The Character '!'.
     */
    public static final Character BANG = Character.valueOf('!');

    /**
     * The Character '='.
     */
    public static final Character EQ = Character.valueOf('=');

    /**
     * The Character '>'.
     */
    public static final Character GT = Character.valueOf('>');

    /**
     * The Character '<'.
     */
    public static final Character LT = Character.valueOf('<');

    /**
     * The Character '?'.
     */
    public static final Character QUEST = Character.valueOf('?');

    /**
     * The Character '"'.
     */
    public static final Character QUOT = Character.valueOf('"');

    /**
     * The Character '/'.
     */
    public static final Character SLASH = Character.valueOf('/');

    public static String escape(String string) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void noSpace(String string) throws JSONException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Scan the content following the named tag, attaching it to the context.
     *
     * @param x
     *          The XMLTokener containing the source string.
     * @param context
     *          The JSONObject that will include the new material.
     * @param name
     *          The tag name.
     * @return true if the close tag is processed.
     * @throws JSONException
     */
    private static boolean parse(XMLTokener x, JSONObject context, String name) throws JSONException {
        char c;
        int i;
        String n;
        JSONObject o = null;
        String s;
        Object t;
        // Test for and skip past these forms:
        // <!-- ... -->
        // <! ... >
        // <![ ... ]]>
        // <? ... ?>
        // Report errors for these forms:
        // <>
        // <=
        // <<
        t = x.nextToken();
        // <!
        if (t == BANG) {
            c = x.next();
            if (c == '-') {
                if (x.next() == '-') {
                    x.skipPast("-->");
                    return false;
                }
                x.back();
            } else if (c == '[') {
                t = x.nextToken();
                if (t.equals("CDATA")) {
                    if (x.next() == '[') {
                        s = x.nextCDATA();
                        if (s.length() > 0) {
                            context.accumulate("content", s);
                        }
                        return false;
                    }
                }
                throw x.syntaxError("Expected 'CDATA['");
            }
            i = 1;
            do {
                t = x.nextMeta();
                if (t == null) {
                    throw x.syntaxError("Missing '>' after '<!'.");
                } else if (t == LT) {
                    i += 1;
                } else if (t == GT) {
                    i -= 1;
                }
            } while (i > 0);
            return false;
        } else if (t == QUEST) {
            // <?
            x.skipPast("?>");
            return false;
        } else if (t == SLASH) {
            // Close tag </
            t = x.nextToken();
            if (name == null) {
                throw x.syntaxError("Mismatched close tag" + t);
            }
            if (!t.equals(name)) {
                throw x.syntaxError("Mismatched " + name + " and " + t);
            }
            if (x.nextToken() != GT) {
                throw x.syntaxError("Misshaped close tag");
            }
            return true;
        } else if (t instanceof Character) {
            throw x.syntaxError("Misshaped tag");
            // Open tag <
        } else {
            n = (String) t;
            t = null;
            o = new JSONObject();
            for (; ; ) {
                if (t == null) {
                    t = x.nextToken();
                }
                // attribute = value
                if (t instanceof String) {
                    s = (String) t;
                    t = x.nextToken();
                    if (t == EQ) {
                        t = x.nextToken();
                        if (!(t instanceof String)) {
                            throw x.syntaxError("Missing value");
                        }
                        o.accumulate(s, JSONObject.stringToValue((String) t));
                        t = null;
                    } else {
                        o.accumulate(s, "");
                    }
                    // Empty tag <.../>
                } else if (t == SLASH) {
                    if (x.nextToken() != GT) {
                        throw x.syntaxError("Misshaped tag");
                    }
                    context.accumulate(n, "");
                    return false;
                    // Content, between <...> and </...>
                } else if (t == GT) {
                    for (; ; ) {
                        t = x.nextContent();
                        if (t == null) {
                            if (n != null) {
                                throw x.syntaxError("Unclosed tag " + n);
                            }
                            return false;
                        } else if (t instanceof String) {
                            s = (String) t;
                            if (s.length() > 0) {
                                o.accumulate("content", JSONObject.stringToValue(s));
                            }
                            // Nested element
                        } else if (t == LT) {
                            if (parse(x, o, n)) {
                                if (o.length() == 0) {
                                    context.accumulate(n, "");
                                } else if (o.length() == 1 && o.opt("content") != null) {
                                    context.accumulate(n, o.opt("content"));
                                } else {
                                    context.accumulate(n, o);
                                }
                                return false;
                            }
                        }
                    }
                } else {
                    throw x.syntaxError("Misshaped tag");
                }
            }
        }
    }

    public static JSONObject toJSONObject(String string) throws JSONException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String toString(Object o) throws JSONException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String toString(Object o, String tagName) throws JSONException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
