package com.example.demo.validators;

import javax.validation.Payload;
import javax.validation.Constraint;
import java.lang.annotation.Target;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Constraint(validatedBy = {InventoryPartValidator.class})
@Target({ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
public @interface ValidInventoryParts {
    String message() default "Inventory is outside of accepted range";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}
