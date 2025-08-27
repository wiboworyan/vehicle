package org.infomedia.validation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import java.lang.annotation.*;

@Documented
@Constraint(validatedBy = ValidYearRangeValidator.class) // link to the validator
@Target({ElementType.TYPE})  // class-level annotation
@Retention(RetentionPolicy.RUNTIME)
public @interface ValidYearRange {
    String message() default "YearStart must be less than or equal to YearEnd";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}
