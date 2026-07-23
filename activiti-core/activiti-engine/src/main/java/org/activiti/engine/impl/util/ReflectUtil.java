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
package org.activiti.engine.impl.util;

import static java.util.Arrays.asList;
import java.io.InputStream;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.net.URL;
import java.util.Locale;
import java.util.regex.Pattern;
import org.activiti.engine.ActivitiClassLoadingException;
import org.activiti.engine.ActivitiException;
import org.activiti.engine.impl.cfg.ProcessEngineConfigurationImpl;
import org.activiti.engine.impl.context.Context;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 */
public abstract class ReflectUtil {

    private static final Logger LOG = LoggerFactory.getLogger(ReflectUtil.class);

    private static final Pattern GETTER_PATTERN = Pattern.compile("(get|is)[A-Z].*");

    private static final Pattern SETTER_PATTERN = Pattern.compile("set[A-Z].*");

    public static ClassLoader getClassLoader() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Class<?> loadClass(String className) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static InputStream getResourceAsStream(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static URL getResource(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Object instantiate(String className) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Object invoke(Object target, String methodName, Object[] args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Field getField(String fieldName, Object object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Field getField(String fieldName, Class<?> clazz) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void setField(Field field, Object object, Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Method getSetter(String fieldName, Class<?> clazz, Class<?> fieldType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static Method findMethod(Class<? extends Object> clazz, String methodName, Object[] args) {
        for (Method method : clazz.getDeclaredMethods()) {
            // TODO add parameter matching
            if (method.getName().equals(methodName) && matches(method.getParameterTypes(), args)) {
                return method;
            }
        }
        Class<?> superClass = clazz.getSuperclass();
        if (superClass != null) {
            return findMethod(superClass, methodName, args);
        }
        return null;
    }

    public static Object instantiate(String className, Object[] args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings({ "unchecked", "rawtypes" })
    private static <T> Constructor<T> findMatchingConstructor(Class<T> clazz, Object[] args) {
        for (Constructor constructor : clazz.getDeclaredConstructors()) {
            // cannot use <?> or <T> due to JDK 5/6 incompatibility
            if (matches(constructor.getParameterTypes(), args)) {
                return constructor;
            }
        }
        return null;
    }

    private static boolean matches(Class<?>[] parameterTypes, Object[] args) {
        if ((parameterTypes == null) || (parameterTypes.length == 0)) {
            return ((args == null) || (args.length == 0));
        }
        if ((args == null) || (parameterTypes.length != args.length)) {
            return false;
        }
        for (int i = 0; i < parameterTypes.length; i++) {
            if ((args[i] != null) && (!parameterTypes[i].isAssignableFrom(args[i].getClass()))) {
                return false;
            }
        }
        return true;
    }

    private static ClassLoader getCustomClassLoader() {
        ProcessEngineConfigurationImpl processEngineConfiguration = Context.getProcessEngineConfiguration();
        if (processEngineConfiguration != null) {
            final ClassLoader classLoader = processEngineConfiguration.getClassLoader();
            if (classLoader != null) {
                return classLoader;
            }
        }
        return null;
    }

    private static Class loadClass(ClassLoader classLoader, String className) throws ClassNotFoundException {
        ProcessEngineConfigurationImpl processEngineConfiguration = Context.getProcessEngineConfiguration();
        boolean useClassForName = processEngineConfiguration == null || processEngineConfiguration.isUseClassForNameClassLoading();
        return useClassForName ? Class.forName(className, true, classLoader) : classLoader.loadClass(className);
    }

    public static boolean isGetter(Method method) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isSetter(Method method, boolean allowBuilderPattern) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isSetter(Method method) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String getGetterShorthandName(Method method) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String getSetterShorthandName(Method method) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
