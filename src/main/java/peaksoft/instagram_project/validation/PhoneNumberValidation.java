package peaksoft.instagram_project.validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import peaksoft.instagram_project.validation.validator.PhoneNumberAnnValid;

public class PhoneNumberValidation implements ConstraintValidator<PhoneNumberAnnValid, String> {

    @Override
    public void initialize(PhoneNumberAnnValid constraintAnnotation) {
    }

    @Override
    public boolean isValid(String number, ConstraintValidatorContext constraintValidatorContext) {
        if(number==null){ return true;}
        return number.matches("^\\+996\\d{9}$");
    }
}
