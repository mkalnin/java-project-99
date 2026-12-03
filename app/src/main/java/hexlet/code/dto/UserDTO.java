package hexlet.code.dto;

import java.time.LocalDate;
import lombok.Getter;
import lombok.Setter;

/** Данные пользователя для ответа API. */
@Getter
@Setter
public class UserDTO {

    private Long id;

    private String firstName;

    private String lastName;

    private String email;

    private LocalDate createdAt;
}
