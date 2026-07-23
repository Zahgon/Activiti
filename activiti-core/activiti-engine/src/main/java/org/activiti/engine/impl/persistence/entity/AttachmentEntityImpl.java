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
package org.activiti.engine.impl.persistence.entity;

import java.io.Serializable;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import org.activiti.engine.api.internal.Internal;

/**
 */
@Internal
@Deprecated
public class AttachmentEntityImpl extends AbstractEntity implements AttachmentEntity, Serializable {

    private static final long serialVersionUID = 1L;

    protected String name;

    protected String description;

    protected String type;

    protected String taskId;

    protected String processInstanceId;

    protected String url;

    protected String contentId;

    protected ByteArrayEntity content;

    protected String userId;

    protected Date time;

    public AttachmentEntityImpl() {
    }

    public Object getPersistentState() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setName(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getDescription() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setDescription(String description) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setType(String type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getTaskId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setTaskId(String taskId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getProcessInstanceId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setProcessInstanceId(String processInstanceId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getUrl() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setUrl(String url) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getContentId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setContentId(String contentId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ByteArrayEntity getContent() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setContent(ByteArrayEntity content) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setUserId(String userId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getUserId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Date getTime() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setTime(Date time) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
