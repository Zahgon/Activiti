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
package org.activiti.core.el.juel.tree.impl;

import java.util.HashMap;
import org.activiti.core.el.juel.misc.LocalMessages;

/**
 * Handcrafted scanner.
 *
 * @author Christoph Beck
 */
public class Scanner {

    /**
     * Scan exception type
     */
    @SuppressWarnings("serial")
    public static class ScanException extends Exception {

        final int position;

        final String encountered;

        final String expected;

        public ScanException(int position, String encountered, String expected) {
            super(LocalMessages.get("error.scan", position, encountered, expected));
            this.position = position;
            this.encountered = encountered;
            this.expected = expected;
        }
    }

    public static class Token {

        private final Symbol symbol;

        private final String image;

        private final int length;

        public Token(Symbol symbol, String image) {
            this(symbol, image, image.length());
        }

        public Token(Symbol symbol, String image, int length) {
            this.symbol = symbol;
            this.image = image;
            this.length = length;
        }

        public Symbol getSymbol() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public String getImage() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public int getSize() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public String toString() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static class ExtensionToken extends Token {

        public ExtensionToken(String image) {
            super(Symbol.EXTENSION, image);
        }
    }

    /**
     * Symbol type
     */
    public enum Symbol {

        EOF,
        PLUS("'+'"),
        MINUS("'-'"),
        MUL("'*'"),
        DIV("'/'|'div'"),
        MOD("'%'|'mod'"),
        LPAREN("'('"),
        RPAREN("')'"),
        IDENTIFIER,
        NOT("'!'|'not'"),
        AND("'&&'|'and'"),
        OR("'||'|'or'"),
        EMPTY("'empty'"),
        INSTANCEOF("'instanceof'"),
        INTEGER,
        FLOAT,
        TRUE("'true'"),
        FALSE("'false'"),
        STRING,
        NULL("'null'"),
        LE("'<='|'le'"),
        LT("'<'|'lt'"),
        GE("'>='|'ge'"),
        GT("'>'|'gt'"),
        EQ("'=='|'eq'"),
        NE("'!='|'ne'"),
        QUESTION("'?'"),
        COLON("':'"),
        TEXT,
        DOT("'.'"),
        LBRACK("'['"),
        RBRACK("']'"),
        COMMA("','"),
        START_EVAL_DEFERRED("'#{'"),
        START_EVAL_DYNAMIC("'${'"),
        END_EVAL("'}'"),
        // used in syntax extensions
        EXTENSION;

        private final String string;

        private Symbol() {
            this(null);
        }

        private Symbol(String string) {
            this.string = string;
        }

        @Override
        public String toString() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private static final HashMap<String, Token> KEYMAP = new HashMap<String, Token>();

    private static final HashMap<Symbol, Token> FIXMAP = new HashMap<Symbol, Token>();

    private static void addFixToken(Token token) {
        FIXMAP.put(token.getSymbol(), token);
    }

    private static void addKeyToken(Token token) {
        KEYMAP.put(token.getImage(), token);
    }

    static {
        addFixToken(new Token(Symbol.PLUS, "+"));
        addFixToken(new Token(Symbol.MINUS, "-"));
        addFixToken(new Token(Symbol.MUL, "*"));
        addFixToken(new Token(Symbol.DIV, "/"));
        addFixToken(new Token(Symbol.MOD, "%"));
        addFixToken(new Token(Symbol.LPAREN, "("));
        addFixToken(new Token(Symbol.RPAREN, ")"));
        addFixToken(new Token(Symbol.NOT, "!"));
        addFixToken(new Token(Symbol.AND, "&&"));
        addFixToken(new Token(Symbol.OR, "||"));
        addFixToken(new Token(Symbol.EQ, "=="));
        addFixToken(new Token(Symbol.NE, "!="));
        addFixToken(new Token(Symbol.LT, "<"));
        addFixToken(new Token(Symbol.LE, "<="));
        addFixToken(new Token(Symbol.GT, ">"));
        addFixToken(new Token(Symbol.GE, ">="));
        addFixToken(new Token(Symbol.QUESTION, "?"));
        addFixToken(new Token(Symbol.COLON, ":"));
        addFixToken(new Token(Symbol.COMMA, ","));
        addFixToken(new Token(Symbol.DOT, "."));
        addFixToken(new Token(Symbol.LBRACK, "["));
        addFixToken(new Token(Symbol.RBRACK, "]"));
        addFixToken(new Token(Symbol.START_EVAL_DEFERRED, "#{"));
        addFixToken(new Token(Symbol.START_EVAL_DYNAMIC, "${"));
        addFixToken(new Token(Symbol.END_EVAL, "}"));
        addFixToken(new Token(Symbol.EOF, null, 0));
        addKeyToken(new Token(Symbol.NULL, "null"));
        addKeyToken(new Token(Symbol.TRUE, "true"));
        addKeyToken(new Token(Symbol.FALSE, "false"));
        addKeyToken(new Token(Symbol.EMPTY, "empty"));
        addKeyToken(new Token(Symbol.DIV, "div"));
        addKeyToken(new Token(Symbol.MOD, "mod"));
        addKeyToken(new Token(Symbol.NOT, "not"));
        addKeyToken(new Token(Symbol.AND, "and"));
        addKeyToken(new Token(Symbol.OR, "or"));
        addKeyToken(new Token(Symbol.LE, "le"));
        addKeyToken(new Token(Symbol.LT, "lt"));
        addKeyToken(new Token(Symbol.EQ, "eq"));
        addKeyToken(new Token(Symbol.NE, "ne"));
        addKeyToken(new Token(Symbol.GE, "ge"));
        addKeyToken(new Token(Symbol.GT, "gt"));
        addKeyToken(new Token(Symbol.INSTANCEOF, "instanceof"));
    }

    // current token
    private Token token;

    // start position of current token
    private int position;

    private final String input;

    protected final StringBuilder builder = new StringBuilder();

    /**
     * Constructor.
     * @param input expression string
     */
    protected Scanner(String input) {
        this.input = input;
    }

    public String getInput() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Token getToken() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getPosition() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected boolean isDigit(char c) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected Token keyword(String s) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected Token fixed(Symbol symbol) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected Token token(Symbol symbol, String value, int length) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected boolean isEval() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected Token nextText() throws ScanException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected Token nextString() throws ScanException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected Token nextNumber() throws ScanException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected Token nextEval() throws ScanException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected Token nextToken() throws ScanException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Token next() throws ScanException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
