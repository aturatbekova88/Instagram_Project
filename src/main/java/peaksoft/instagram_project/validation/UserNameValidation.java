package peaksoft.instagram_project.validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import peaksoft.instagram_project.validation.validator.UserNameAnnValid;

public class UserNameValidation implements ConstraintValidator<UserNameAnnValid, String> {

    @Override
    public void initialize(UserNameAnnValid constraintAnnotation) {
        ConstraintValidator.super.initialize(constraintAnnotation);
    }

    @Override
    public boolean isValid(String username, ConstraintValidatorContext constraintValidatorContext) {
        if(username == null) return true;
        return !username.trim().isEmpty();
    }
}
