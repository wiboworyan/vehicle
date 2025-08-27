package org.infomedia.validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import org.infomedia.dto.OperationRequest;

public class ValidYearRangeValidator implements ConstraintValidator<ValidYearRange, OperationRequest> {
    @Override
    public boolean isValid(OperationRequest request, ConstraintValidatorContext context) {
        if (request == null) return true;
        if (request.getYearStart() == null || request.getYearEnd() == null) return true;
        return request.getYearStart() <= request.getYearEnd();
    }
}

