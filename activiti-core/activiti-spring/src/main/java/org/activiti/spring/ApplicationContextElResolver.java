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
package org.activiti.spring;

import jakarta.el.ELContext;
import jakarta.el.ELResolver;
import java.beans.FeatureDescriptor;
import java.util.Iterator;
import org.activiti.engine.ActivitiException;
import org.springframework.context.ApplicationContext;

/**
 */
public class ApplicationContextElResolver extends ELResolver {

    protected ApplicationContext applicationContext;

    public ApplicationContextElResolver(ApplicationContext applicationContext) {
        this.applicationContext = applicationContext;
    }

    public Object getValue(ELContext context, Object base, Object property) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isReadOnly(ELContext context, Object base, Object property) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setValue(ELContext context, Object base, Object property, Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Class<?> getCommonPropertyType(ELContext context, Object arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Iterator<FeatureDescriptor> getFeatureDescriptors(ELContext context, Object arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Class<?> getType(ELContext context, Object arg1, Object arg2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
