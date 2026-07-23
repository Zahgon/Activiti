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
package org.activiti.engine.management;

import java.util.List;
import java.util.Map;

/**
 * Data structure used for retrieving database table content.
 */
public class TablePage {

    protected String tableName;

    /**
     * The total number of rows in the table.
     */
    protected long total = -1;

    /**
     * Identifies the index of the first result stored in this TablePage. For example in a paginated database table, this value identifies the record number of the result on the first row.
     */
    protected long firstResult;

    /**
     * The actual content of the database table, stored as a list of mappings of the form {column name, value}.
     *
     * This means that every map object in the list corresponds with one row in the database table.
     */
    protected List<Map<String, Object>> rowData;

    public TablePage() {
    }

    public String getTableName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setTableName(String tableName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getFirstResult() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setFirstResult(long firstResult) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setRows(List<Map<String, Object>> rowData) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<Map<String, Object>> getRows() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setTotal(long total) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getTotal() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
