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
package org.activiti.validation.validator;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

/**
 */
public class ValidatorSet {

    protected String name;

    protected Map<Class<? extends Validator>, Validator> validators;

    public ValidatorSet(String name) {
        this.name = name;
    }

    public String getName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setName(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Collection<Validator> getValidators() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setValidators(Collection<? extends Validator> validators) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void removeValidator(Class<? extends Validator> validatorClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addValidator(Validator validator) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
