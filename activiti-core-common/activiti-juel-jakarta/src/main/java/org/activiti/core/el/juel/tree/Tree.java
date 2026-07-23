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
package org.activiti.core.el.juel.tree;

import jakarta.el.ELException;
import jakarta.el.FunctionMapper;
import jakarta.el.ValueExpression;
import jakarta.el.VariableMapper;
import java.lang.reflect.Method;
import java.util.List;
import org.activiti.core.el.juel.misc.LocalMessages;
import org.activiti.core.el.juel.misc.TypeConverter;

/**
 * Parsed expression, usually created by a {@link TreeBuilder}.
 * The {@link #bind(FunctionMapper, VariableMapper)} method is used to create
 * {@link Bindings}, which are needed at evaluation time to
 * lookup functions and variables. The tree itself does not contain such information,
 * because it would make the tree depend on the function/variable mapper supplied at
 * parse time.
 *
 * @author Christoph Beck
 */
public class Tree {

    private final ExpressionNode root;

    private final List<FunctionNode> functions;

    private final List<IdentifierNode> identifiers;

    private final boolean deferred;

    /**
     * Constructor.
     * @param root root node
     * @param functions collection of function nodes
     * @param identifiers collection of identifier nodes
     */
    public Tree(ExpressionNode root, List<FunctionNode> functions, List<IdentifierNode> identifiers, boolean deferred) {
        super();
        this.root = root;
        this.functions = functions;
        this.identifiers = identifiers;
        this.deferred = deferred;
    }

    public Iterable<FunctionNode> getFunctionNodes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Iterable<IdentifierNode> getIdentifierNodes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ExpressionNode getRoot() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isDeferred() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Bindings bind(FunctionMapper fnMapper, VariableMapper varMapper) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Bindings bind(FunctionMapper fnMapper, VariableMapper varMapper, TypeConverter converter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
