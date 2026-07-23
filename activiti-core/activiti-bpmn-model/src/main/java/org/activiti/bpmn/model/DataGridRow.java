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
package org.activiti.bpmn.model;

import java.util.ArrayList;
import java.util.List;

public class DataGridRow {

    protected int index;

    protected List<DataGridField> fields = new ArrayList<DataGridField>();

    public int getIndex() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setIndex(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<DataGridField> getFields() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setFields(List<DataGridField> fields) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public DataGridRow clone() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setValues(DataGridRow otherRow) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
