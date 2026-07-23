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

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.URL;
import org.activiti.engine.ActivitiException;

/**
 */
public class IoUtil {

    public static byte[] readInputStream(InputStream inputStream, String inputStreamName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String readFileAsString(String filePath) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static File getFile(String filePath) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void writeStringToFile(String content, String filePath) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void closeSilently(InputStream inputStream) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void closeSilently(OutputStream outputStream) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
