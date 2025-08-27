package org.infomedia.validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import java.time.Year;

public class YearValidator implements ConstraintValidator<ValidYear, Integer> {

    @Override
    public boolean isValid(Integer makeYear, ConstraintValidatorContext context) {
        if (makeYear == null) {
            return true;
        }
        int currentYear = Year.now().getValue();
        return makeYear <= currentYear;
    }
}
