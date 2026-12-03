package hexlet.code.mapper;

import hexlet.code.dto.UserCreateDTO;
import hexlet.code.dto.UserDTO;
import hexlet.code.dto.UserUpdateDTO;
import hexlet.code.model.User;
import org.springframework.stereotype.Component;

/** Преобразование между сущностью {@link User} и DTO. */
@Component
public class UserMapper {

    /**
     * Преобразует сущность в DTO для ответа.
     *
     * @param user сущность пользователя
     * @return DTO без приватных данных
     */
    public UserDTO toDTO(User user) {
        var dto = new UserDTO();
        dto.setId(user.getId());
        dto.setFirstName(user.getFirstName());
        dto.setLastName(user.getLastName());
        dto.setEmail(user.getEmail());
        dto.setCreatedAt(user.getCreatedAt());
        return dto;
    }

    /**
     * Создаёт сущность из данных запроса. Пароль не хешируется здесь.
     *
     * @param data данные для создания
     * @return новая сущность
     */
    public User toEntity(UserCreateDTO data) {
        var user = new User();
        user.setFirstName(data.getFirstName());
        user.setLastName(data.getLastName());
        user.setEmail(data.getEmail());
        return user;
    }

    /**
     * Частично обновляет сущность: изменяются только переданные поля.
     *
     * @param data данные для обновления
     * @param user сущность, которую нужно обновить
     */
    public void update(UserUpdateDTO data, User user) {
        if (data.getFirstName() != null) {
            user.setFirstName(data.getFirstName());
        }
        if (data.getLastName() != null) {
            user.setLastName(data.getLastName());
        }
        if (data.getEmail() != null) {
            user.setEmail(data.getEmail());
        }
    }
}
