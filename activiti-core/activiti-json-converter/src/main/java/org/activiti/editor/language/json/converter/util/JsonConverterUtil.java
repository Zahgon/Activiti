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
package org.activiti.editor.language.json.converter.util;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.node.ArrayNode;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.activiti.editor.constants.EditorJsonConstants;
import org.activiti.editor.constants.StencilConstants;
import org.activiti.editor.language.json.converter.BpmnJsonConverterUtil;

public class JsonConverterUtil implements EditorJsonConstants, StencilConstants {

    public static String getPropertyValueAsString(String name, JsonNode objectNode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean getPropertyValueAsBoolean(String name, JsonNode objectNode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean getPropertyValueAsBoolean(String name, JsonNode objectNode, boolean defaultValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static List<String> getPropertyValueAsList(String name, JsonNode objectNode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static JsonNode getProperty(String name, JsonNode objectNode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Usable for BPMN 2.0 editor json: traverses all child shapes (also nested), goes into
     * the properties and sees if there is a matching property in the
     * 'properties' of the childshape and returns those in a list.
     *
     * Returns a map with said json nodes, with the key the name of the childshape.
     */
    protected static List<JsonLookupResult> getBpmnProcessModelChildShapesPropertyValues(JsonNode editorJsonNode, String propertyName, List<String> allowedStencilTypes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected static void internalGetBpmnProcessChildShapePropertyValues(JsonNode editorJsonNode, String propertyName, List<String> allowedStencilTypes, List<JsonLookupResult> result) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static List<JsonLookupResult> getBpmnProcessModelFormReferences(JsonNode editorJsonNode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static List<JsonLookupResult> getBpmnProcessModelDecisionTableReferences(JsonNode editorJsonNode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // APP MODEL
    public static List<JsonNode> getAppModelReferencedProcessModels(JsonNode appModelJson) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Set<String> getAppModelReferencedModelIds(JsonNode appModelJson) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // GENERIC
    public static Set<Long> gatherLongPropertyFromJsonNodes(Iterable<JsonNode> jsonNodes, String propertyName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Set<String> gatherStringPropertyFromJsonNodes(Iterable<JsonNode> jsonNodes, String propertyName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static List<JsonNode> filterOutJsonNodes(List<JsonLookupResult> lookupResults) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // Helper classes
    public static class JsonLookupResult {

        private String id;

        private String name;

        private JsonNode jsonNode;

        public JsonLookupResult(String id, String name, JsonNode jsonNode) {
            this(name, jsonNode);
            this.id = id;
        }

        public JsonLookupResult(String name, JsonNode jsonNode) {
            this.name = name;
            this.jsonNode = jsonNode;
        }

        public String getId() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void setId(String id) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public String getName() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void setName(String name) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public JsonNode getJsonNode() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void setJsonNode(JsonNode jsonNode) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
