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
package org.activiti.engine.impl.bpmn.behavior;

import java.io.File;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import jakarta.activation.DataSource;
import javax.naming.NamingException;
import org.activiti.engine.ActivitiException;
import org.activiti.engine.ActivitiIllegalArgumentException;
import org.activiti.engine.cfg.MailServerInfo;
import org.activiti.engine.delegate.DelegateExecution;
import org.activiti.engine.delegate.Expression;
import org.activiti.engine.impl.cfg.ProcessEngineConfigurationImpl;
import org.activiti.engine.impl.context.Context;
import org.apache.commons.mail2.jakarta.Email;
import org.apache.commons.mail2.core.EmailException;
import org.apache.commons.mail2.jakarta.HtmlEmail;
import org.apache.commons.mail2.jakarta.MultiPartEmail;
import org.apache.commons.mail2.jakarta.SimpleEmail;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class MailActivityBehavior extends AbstractBpmnActivityBehavior {

    private static final long serialVersionUID = 1L;

    private static final Logger LOG = LoggerFactory.getLogger(MailActivityBehavior.class);

    private static final Class<?>[] ALLOWED_ATT_TYPES = new Class<?>[] { File.class, File[].class, String.class, String[].class, DataSource.class, DataSource[].class };

    protected Expression to;

    protected Expression from;

    protected Expression cc;

    protected Expression bcc;

    protected Expression subject;

    protected Expression text;

    protected Expression textVar;

    protected Expression html;

    protected Expression htmlVar;

    protected Expression charset;

    protected Expression ignoreException;

    protected Expression exceptionVariableName;

    protected Expression attachments;

    @Override
    public void execute(DelegateExecution execution) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private boolean attachmentsExist(List<File> files, List<DataSource> dataSources) {
        return !((files == null || files.isEmpty()) && (dataSources == null || dataSources.isEmpty()));
    }

    protected Email createEmail(String text, String html, boolean attachmentsExist) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected HtmlEmail createHtmlEmail(String text, String html) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected SimpleEmail createTextOnlyEmail(String text) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected MultiPartEmail createMultiPartEmail(String text) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void addTo(Email email, String to) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void setFrom(Email email, String from, String tenantId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void addCc(Email email, String cc) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void addBcc(Email email, String bcc) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void attach(Email email, List<File> files, List<DataSource> dataSources) throws EmailException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void setSubject(Email email, String subject) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void setMailServerProperties(Email email, String tenantId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void setEmailSession(Email email, String mailSessionJndi) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void setCharset(Email email, String charSetStr) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected String[] splitAndTrim(String str) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected String getStringFromField(Expression expression, DelegateExecution execution) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void getFilesFromFields(Expression expression, DelegateExecution execution, List<File> files, List<DataSource> dataSources) {
        Object value = checkAllowedTypes(expression, execution);
        if (value != null) {
            if (value instanceof File) {
                files.add((File) value);
            } else if (value instanceof String) {
                files.add(new File((String) value));
            } else if (value instanceof File[]) {
                Collections.addAll(files, (File[]) value);
            } else if (value instanceof String[]) {
                String[] paths = (String[]) value;
                for (String path : paths) {
                    files.add(new File(path));
                }
            } else if (value instanceof DataSource) {
                dataSources.add((DataSource) value);
            } else if (value instanceof DataSource[]) {
                for (DataSource ds : (DataSource[]) value) {
                    if (ds != null) {
                        dataSources.add(ds);
                    }
                }
            }
        }
        for (Iterator<File> it = files.iterator(); it.hasNext(); ) {
            File file = it.next();
            if (!fileExists(file)) {
                it.remove();
            }
        }
    }

    private Object checkAllowedTypes(Expression expression, DelegateExecution execution) {
        if (expression == null) {
            return null;
        }
        Object value = expression.getValue(execution);
        if (value == null) {
            return null;
        }
        for (Class<?> allowedType : ALLOWED_ATT_TYPES) {
            if (allowedType.isInstance(value)) {
                return value;
            }
        }
        throw new ActivitiException("Invalid attachment type: " + value.getClass());
    }

    protected boolean fileExists(File file) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected Expression getExpression(DelegateExecution execution, Expression var) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void handleException(DelegateExecution execution, String msg, Exception e, boolean doIgnoreException, String exceptionVariable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
