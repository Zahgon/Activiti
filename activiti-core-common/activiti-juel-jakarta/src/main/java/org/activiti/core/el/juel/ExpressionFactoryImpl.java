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
package org.activiti.core.el.juel;

import jakarta.el.ELContext;
import jakarta.el.ELException;
import jakarta.el.ExpressionFactory;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Constructor;
import java.util.EnumSet;
import java.util.Properties;
import org.activiti.core.el.juel.misc.TypeConverter;
import org.activiti.core.el.juel.tree.TreeBuilder;
import org.activiti.core.el.juel.tree.TreeStore;
import org.activiti.core.el.juel.tree.impl.Builder;
import org.activiti.core.el.juel.tree.impl.Cache;

/**
 * Expression factory implementation.
 *
 * This class is also used as an EL "service provider". The <em>juel-spi</em> jar file specifies this
 * class as el expression factory implementation in
 * <code>META-INF/services/jakarta.el.ExpressionFactory</code>. Calling
 * {@link ExpressionFactory#newInstance()} will then return an instance of this class, configured as
 * described below.
 *
 * If no properties are specified at construction time, properties are read from
 * <ol>
 * <li>
 * If the file <code>JAVA_HOME/lib/el.properties</code> exists and if it contains property
 * <code>jakarta.el.ExpressionFactory</code> whose value is the name of this class, these properties
 * are taken as default properties.</li>
 * <li>Otherwise, if system property <code>jakarta.el.ExpressionFactory</code> is set to the name of
 * this class, the system properties {@link System#getProperties()} are taken as default properties.
 * </li>
 * <li>
 * <code>el.properties</code> on your classpath. These properties override the properties from
 * <code>JAVA_HOME/lib/el.properties</code> or {@link System#getProperties()}.</li>
 * </ol>
 * There are also constructors to explicitly pass in an instance of {@link Properties}.
 *
 * Having this, the following properties are read:
 * <ul>
 * <li>
 * <code>jakarta.el.cacheSize</code> - cache size (int, default is 1000)</li>
 * <li>
 * <code>activiti.juel.methodInvocations</code> - allow method invocations as in
 * <code>${foo.bar(baz)}</code> (boolean, default is <code>false</code>).</li>
 * <li>
 * <code>activiti.juel.nullProperties</code> - resolve <code>null</code> properties as in
 * <code>${foo[null]}</code> (boolean, default is <code>false</code>).</li>
 * <li>
 * <code>activiti.juel.varArgs</code> - support function/method calls using varargs (boolean, default is
 * <code>false</code>).</li>
 * </ul>
 *
 * @author Christoph Beck
 */
public class ExpressionFactoryImpl extends ExpressionFactory {

    /**
     * A profile provides a default set of language features that will define the builder's
     * behavior. A profile can be adjusted using the <code>activiti.juel.methodInvocations</code>,
     * <code>activiti.juel.varArgs</code> and <code>activiti.juel.nullProperties</code> properties.
     *
     * @since 2.2
     */
    public static enum Profile {

        /**
         * JEE5: none
         */
        JEE5(EnumSet.noneOf(Builder.Feature.class)),
        /**
         * JEE6: <code>activiti.juel.methodInvocations</code>, <code>activiti.juel.varArgs</code>. This is the
         * default profile.
         */
        JEE6(EnumSet.of(Builder.Feature.METHOD_INVOCATIONS, Builder.Feature.VARARGS));

        private final EnumSet<Builder.Feature> features;

        private Profile(EnumSet<Builder.Feature> features) {
            this.features = features;
        }

        Builder.Feature[] features() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        boolean contains(Builder.Feature feature) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * <code>activiti.juel.methodInvocations</code>
     */
    public static final String PROP_METHOD_INVOCATIONS = "activiti.juel.methodInvocations";

    /**
     * <code>activiti.juel.varArgs</code>
     */
    public static final String PROP_VAR_ARGS = "activiti.juel.varArgs";

    /**
     * <code>activiti.juel.nullProperties</code>
     */
    public static final String PROP_NULL_PROPERTIES = "activiti.juel.nullProperties";

    /**
     * <code>jakarta.el.ignoreReturnType</code>
     */
    public static final String PROP_IGNORE_RETURN_TYPE = "jakarta.el.ignoreReturnType";

    /**
     * <code>jakarta.el.cacheSize</code>
     */
    public static final String PROP_CACHE_SIZE = "jakarta.el.cacheSize";

    private final TreeStore store;

    private final TypeConverter converter;

    /**
     * Create a new expression factory using the default builder and cache implementations. The
     * builder and cache are configured from <code>el.properties</code> (see above). The maximum
     * cache size will be 1000 unless overridden in <code>el.properties</code>. The builder profile
     * is {@link Profile#JEE6} (features may be overridden in <code>el.properties</code>).
     */
    public ExpressionFactoryImpl() {
        this(Profile.JEE6, System.getProperties());
    }

    /**
     * Create a new expression factory using the default builder and cache implementations. The
     * builder and cache are configured from the specified profile and <code>el.properties</code>
     * (see above). The maximum cache size will be 1000 unless overridden in
     * <code>el.properties</code>.
     *
     * @param profile
     *            builder profile (features may be overridden in <code>el.properties</code>)
     *
     * @since 2.2
     */
    public ExpressionFactoryImpl(Profile profile) {
        Properties properties = loadProperties("el.properties");
        this.store = createTreeStore(1000, profile, properties);
        this.converter = createTypeConverter(properties);
    }

    /**
     * Create a new expression factory using the default builder and cache implementations. The
     * builder and cache are configured using the specified properties. The maximum cache size will
     * be 1000 unless overridden by property <code>jakarta.el.cacheSize</code>. The builder profile is
     * {@link Profile#JEE6} (features may be overridden in <code>properties</code>).
     *
     * @param properties
     *            used to initialize this factory (may be <code>null</code>)
     */
    public ExpressionFactoryImpl(Properties properties) {
        this(Profile.JEE6, properties);
    }

    /**
     * Create a new expression factory using the default builder and cache implementations. The
     * builder and cache are configured using the specified profile and properties. The maximum
     * cache size will be 1000 unless overridden by property <code>jakarta.el.cacheSize</code>.
     *
     * @param profile
     *            builder profile (individual features may be overridden in properties)
     * @param properties
     *            used to initialize this factory (may be <code>null</code>)
     *
     * @since 2.2
     */
    public ExpressionFactoryImpl(Profile profile, Properties properties) {
        this.store = createTreeStore(1000, profile, properties);
        this.converter = createTypeConverter(properties);
    }

    /**
     * Create a new expression factory using the default builder and cache implementations. The
     * builder and cache are configured using the specified properties. The maximum cache size will
     * be 1000 unless overridden by property <code>jakarta.el.cacheSize</code>. The builder profile is
     * {@link Profile#JEE6} (individual features may be overridden in <code>properties</code>).
     *
     * @param properties
     *            used to initialize this factory (may be <code>null</code>)
     * @param converter
     *            custom type converter
     */
    public ExpressionFactoryImpl(Properties properties, TypeConverter converter) {
        this(Profile.JEE6, properties, converter);
    }

    /**
     * Create a new expression factory using the default builder and cache implementations. The
     * builder and cache are configured using the specified profile and properties. The maximum
     * cache size will be 1000 unless overridden by property <code>jakarta.el.cacheSize</code>.
     *
     * @param profile
     *            builder profile (individual features may be overridden in properties)
     * @param properties
     *            used to initialize this factory (may be <code>null</code>)
     * @param converter
     *            custom type converter
     *
     * @since 2.2
     */
    public ExpressionFactoryImpl(Profile profile, Properties properties, TypeConverter converter) {
        this.store = createTreeStore(1000, profile, properties);
        this.converter = converter;
    }

    /**
     * Create a new expression factory.
     *
     * @param store
     *            the tree store used to parse and cache parse trees.
     */
    public ExpressionFactoryImpl(TreeStore store) {
        this(store, TypeConverter.DEFAULT);
    }

    /**
     * Create a new expression factory.
     *
     * @param store
     *            the tree store used to parse and cache parse trees.
     * @param converter
     *            custom type converter
     */
    public ExpressionFactoryImpl(TreeStore store, TypeConverter converter) {
        this.store = store;
        this.converter = converter;
    }

    private Properties loadDefaultProperties() {
        String home = System.getProperty("java.home");
        String path = home + File.separator + "lib" + File.separator + "el.properties";
        File file = new File(path);
        try {
            if (file.exists()) {
                Properties properties = new Properties();
                InputStream input = null;
                try {
                    properties.load(input = new FileInputStream(file));
                } catch (IOException e) {
                    throw new ELException("Cannot read default EL properties", e);
                } finally {
                    try {
                        input.close();
                    } catch (IOException e) {
                        // ignore...
                    }
                }
                if (getClass().getName().equals(properties.getProperty("jakarta.el.ExpressionFactory"))) {
                    return properties;
                }
            }
        } catch (SecurityException e) {
            // ignore...
        }
        if (getClass().getName().equals(System.getProperty("jakarta.el.ExpressionFactory"))) {
            return System.getProperties();
        }
        return null;
    }

    private Properties loadProperties(String path) {
        Properties properties = new Properties(loadDefaultProperties());
        // try to find and load properties
        InputStream input = null;
        try {
            input = Thread.currentThread().getContextClassLoader().getResourceAsStream(path);
        } catch (SecurityException e) {
            input = ClassLoader.getSystemResourceAsStream(path);
        }
        if (input != null) {
            try {
                properties.load(input);
            } catch (IOException e) {
                throw new ELException("Cannot read EL properties", e);
            } finally {
                try {
                    input.close();
                } catch (IOException e) {
                    // ignore...
                }
            }
        }
        return properties;
    }

    private boolean getFeatureProperty(Profile profile, Properties properties, Builder.Feature feature, String property) {
        return Boolean.valueOf(properties.getProperty(property, String.valueOf(profile.contains(feature))));
    }

    protected TreeStore createTreeStore(int defaultCacheSize, Profile profile, Properties properties) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected TypeConverter createTypeConverter(Properties properties) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected TreeBuilder createTreeBuilder(Properties properties, Builder.Feature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Class<?> load(Class<?> clazz, Properties properties) {
        if (properties != null) {
            String className = properties.getProperty(clazz.getName());
            if (className != null) {
                ClassLoader loader;
                try {
                    loader = Thread.currentThread().getContextClassLoader();
                } catch (Exception e) {
                    throw new ELException("Could not get context class loader", e);
                }
                try {
                    return loader == null ? Class.forName(className) : loader.loadClass(className);
                } catch (ClassNotFoundException e) {
                    throw new ELException("Class " + className + " not found", e);
                } catch (Exception e) {
                    throw new ELException("Class " + className + " could not be instantiated", e);
                }
            }
        }
        return null;
    }

    @Override
    public final <T> T coerceToType(Object obj, Class<T> targetType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final ObjectValueExpression createValueExpression(Object instance, Class<?> expectedType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final TreeValueExpression createValueExpression(ELContext context, String expression, Class<?> expectedType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final TreeMethodExpression createMethodExpression(ELContext context, String expression, Class<?> expectedReturnType, Class<?>[] expectedParamTypes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
