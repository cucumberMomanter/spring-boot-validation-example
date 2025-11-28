package ow.yy;

import jakarta.validation.Valid;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

@Validated
@Service
public class UserService {

    /**
     * Валидирование UserDto в кастомной группе ValidationOrder
     */
    @Validated(ValidationOrder.class)
    public String createUser(@Valid UserDto userDto) {
        return "User with id `%s` created".formatted(userDto.id());
    }

    /**
     * Валидирование UserDto в группе Default
     */
    public String updateUser(@Valid UserDto userDto) {
        return "User with id `%s` updated".formatted(userDto.id());
    }
}
