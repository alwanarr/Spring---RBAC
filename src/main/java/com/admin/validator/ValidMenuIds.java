package com.admin.validator;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.*;

@Target(ElementType.FIELD)
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = MenuIdsValidator.class)
@Documented
public @interface ValidMenuIds {
    String message() default "Invalid Menu Ids";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};
}
