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
package org.activiti.engine.impl.bpmn.helper;

import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.List;
import org.activiti.engine.ActivitiException;
import org.activiti.engine.ActivitiIllegalArgumentException;
import org.activiti.engine.impl.bpmn.parser.FieldDeclaration;
import org.activiti.engine.impl.util.ReflectUtil;

/**
 */
public class ClassDelegateUtil {

    public static Object instantiateDelegate(Class<?> clazz, List<FieldDeclaration> fieldDeclarations) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Object instantiateDelegate(String className, List<FieldDeclaration> fieldDeclarations) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void applyFieldDeclaration(List<FieldDeclaration> fieldDeclarations, Object target) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void applyFieldDeclaration(FieldDeclaration declaration, Object target) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean fieldTypeCompatible(FieldDeclaration declaration, Field field) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
