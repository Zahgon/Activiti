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
package org.activiti.validation;

import java.util.ArrayList;
import java.util.List;
import org.activiti.bpmn.model.BpmnModel;
import org.activiti.validation.validator.ValidationErrorDecorator;
import org.activiti.validation.validator.Validator;
import org.activiti.validation.validator.ValidatorSet;

public class ProcessValidatorImpl implements ProcessValidator {

    protected List<ValidatorSet> validatorSets;

    protected ValidationErrorDecorator validationErrorDecorator;

    public ProcessValidatorImpl() {
        this.validationErrorDecorator = new ValidationErrorDecorator();
    }

    @Override
    public List<ValidationError> validate(BpmnModel bpmnModel) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<ValidatorSet> getValidatorSets() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setValidatorSets(List<ValidatorSet> validatorSets) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addValidatorSet(ValidatorSet validatorSet) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
