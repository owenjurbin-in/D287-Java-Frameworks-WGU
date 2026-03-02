package com.example.demo.validators;

import com.example.demo.domain.Part;
import javax.validation.ConstraintValidator;
import javax .validation.ConstraintValidatorContext;

public class InventoryPartValidator implements ConstraintValidator<ValidInventoryParts, Part> {
    @Override
    public void initialize(ValidInventoryParts constraintAnnotation) {
        ConstraintValidator.super.initialize(constraintAnnotation);
    }
    @Override
    public boolean isValid(Part part, ConstraintValidatorContext context) {
        if (part.getMinInv() == 0 && part.getMaxInv() == 0) {
            return true;
        }
        if (part.getInv() < part.getMinInv()) {
            context.disableDefaultConstraintViolation();
            context.buildConstraintViolationWithTemplate(
                    "Inventory can't below " + part.getMinInv()
            ).addConstraintViolation();
            return false;
        }

        if (part.getInv() > part.getMaxInv()) {
            context.disableDefaultConstraintViolation();
            context.buildConstraintViolationWithTemplate(
                    "Inventory can't be above of " + part.getMaxInv()
            ).addConstraintViolation();
            return false;
        }
        return true;
    }
}

