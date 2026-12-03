package hexlet.code.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

/** Данные для частичного обновления пользователя. */
@Getter
@Setter
public class UserUpdateDTO {

    private static final int MIN_PASSWORD_LENGTH = 3;

    private String firstName;

    private String lastName;

    @Email private String email;

    @Size(min = MIN_PASSWORD_LENGTH) private String password;
}
