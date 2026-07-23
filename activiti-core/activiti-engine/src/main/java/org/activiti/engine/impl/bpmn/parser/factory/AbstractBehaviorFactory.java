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
package org.activiti.engine.impl.bpmn.parser.factory;

import java.util.ArrayList;
import java.util.List;
import org.activiti.bpmn.model.FieldExtension;
import org.activiti.engine.delegate.Expression;
import org.activiti.engine.impl.bpmn.parser.FieldDeclaration;
import org.activiti.engine.impl.delegate.BpmnMessagePayloadMappingProviderFactory;
import org.activiti.engine.impl.delegate.MessagePayloadMappingProviderFactory;
import org.activiti.engine.impl.delegate.ThrowMessageDelegateFactory;
import org.activiti.engine.impl.el.ExpressionManager;
import org.activiti.engine.impl.el.FixedValue;
import org.apache.commons.lang3.StringUtils;

/**
 */
public abstract class AbstractBehaviorFactory {

    protected ExpressionManager expressionManager;

    private ThrowMessageDelegateFactory throwMessageDelegateFactory = new ThrowMessageDelegateFactory() {
    };

    private MessagePayloadMappingProviderFactory messagePayloadMappingProviderFactory = new BpmnMessagePayloadMappingProviderFactory();

    private MessageExecutionContextFactory messageExecutionContextFactory = new DefaultMessageExecutionContextFactory();

    public List<FieldDeclaration> createFieldDeclarations(List<FieldExtension> fieldList) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ExpressionManager getExpressionManager() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setExpressionManager(ExpressionManager expressionManager) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ThrowMessageDelegateFactory getThrowMessageDelegateFactory() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setThrowMessageDelegateFactory(ThrowMessageDelegateFactory throwMessageDelegateFactory) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public MessagePayloadMappingProviderFactory getMessagePayloadMappingProviderFactory() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setMessagePayloadMappingProviderFactory(MessagePayloadMappingProviderFactory messagePayloadMappingProviderFactory) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public MessageExecutionContextFactory getMessageExecutionContextFactory() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setMessageExecutionContextFactory(MessageExecutionContextFactory messageExecutionContextFactory) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
