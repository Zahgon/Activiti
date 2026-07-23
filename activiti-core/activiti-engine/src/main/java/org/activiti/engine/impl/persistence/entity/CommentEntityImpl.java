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
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.regex.Pattern;
import org.activiti.engine.api.internal.Internal;

/**
 */
@Internal
@Deprecated
public class CommentEntityImpl extends AbstractEntityNoRevision implements CommentEntity, Serializable {

    private static final long serialVersionUID = 1L;

    // If comments would be removable, revision needs to be added!
    protected String type;

    protected String userId;

    protected Date time;

    protected String taskId;

    protected String processInstanceId;

    protected String action;

    protected String message;

    protected String fullMessage;

    public CommentEntityImpl() {
    }

    public Object getPersistentState() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public byte[] getFullMessageBytes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setFullMessageBytes(byte[] fullMessageBytes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String MESSAGE_PARTS_MARKER = "_|_";

    public static Pattern MESSAGE_PARTS_MARKER_REGEX = Pattern.compile("_\\|_");

    public void setMessage(String[] messageParts) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<String> getMessageParts() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // getters and setters
    // //////////////////////////////////////////////////////
    public String getUserId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setUserId(String userId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getTaskId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setTaskId(String taskId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getMessage() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setMessage(String message) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Date getTime() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setTime(Date time) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getProcessInstanceId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setProcessInstanceId(String processInstanceId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setType(String type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getFullMessage() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setFullMessage(String fullMessage) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getAction() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setAction(String action) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
