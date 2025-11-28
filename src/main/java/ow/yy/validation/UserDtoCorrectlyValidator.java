package ow.yy.validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import ow.yy.UserDto;

public class UserDtoCorrectlyValidator implements ConstraintValidator<UserDtoConstraint, UserDto> {

    @Override
    public boolean isValid(UserDto userDto, ConstraintValidatorContext constraintValidatorContext) {
        if (userDto.name().equals("test-user"))
            throw new IllegalArgumentException("user name not valid");

        return true;
    }
}
