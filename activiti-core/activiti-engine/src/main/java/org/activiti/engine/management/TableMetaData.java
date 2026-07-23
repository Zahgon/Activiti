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

import java.util.ArrayList;
import java.util.List;

/**
 * Structure containing meta data (column names, column types, etc.) about a certain database table.
 */
public class TableMetaData {

    protected String tableName;

    protected List<String> columnNames = new ArrayList<String>();

    protected List<String> columnTypes = new ArrayList<String>();

    public TableMetaData() {
    }

    public TableMetaData(String tableName) {
        this.tableName = tableName;
    }

    public void addColumnMetaData(String columnName, String columnType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getTableName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setTableName(String tableName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<String> getColumnNames() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setColumnNames(List<String> columnNames) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<String> getColumnTypes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setColumnTypes(List<String> columnTypes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
