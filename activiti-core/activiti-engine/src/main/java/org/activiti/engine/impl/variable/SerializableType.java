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
package org.activiti.engine.impl.variable;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.ObjectStreamClass;
import java.io.OutputStream;
import java.io.Serializable;
import org.activiti.engine.ActivitiException;
import org.activiti.engine.impl.context.Context;
import org.activiti.engine.impl.persistence.entity.VariableInstanceEntity;
import org.activiti.engine.impl.util.IoUtil;
import org.activiti.engine.impl.util.ReflectUtil;

/**
 */
public class SerializableType extends ByteArrayType {

    public static final String TYPE_NAME = "serializable";

    protected boolean trackDeserializedObjects;

    public String getTypeName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SerializableType() {
    }

    public SerializableType(boolean trackDeserializedObjects) {
        this.trackDeserializedObjects = trackDeserializedObjects;
    }

    public Object getValue(ValueFields valueFields) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setValue(Object value, ValueFields valueFields) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public byte[] serialize(Object value, ValueFields valueFields) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Object deserialize(byte[] bytes, ValueFields valueFields) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isAbleToStore(Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected ObjectInputStream createObjectInputStream(InputStream is) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected ObjectOutputStream createObjectOutputStream(OutputStream os) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
