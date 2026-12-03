package hexlet.code.controller;

import hexlet.code.dto.UserCreateDTO;
import hexlet.code.dto.UserDTO;
import hexlet.code.dto.UserUpdateDTO;
import hexlet.code.mapper.UserMapper;
import hexlet.code.service.UserService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

/** REST-контроллер для работы с пользователями. */
@RestController
@RequestMapping("/api/users")
public class UsersController {

    private final UserService userService;
    private final UserMapper userMapper;

    /**
     * Создаёт контроллер.
     *
     * @param service сервис пользователей
     * @param mapper преобразователь DTO
     */
    public UsersController(UserService service, UserMapper mapper) {
        this.userService = service;
        this.userMapper = mapper;
    }

    /**
     * Возвращает список пользователей.
     *
     * @return список DTO
     */
    @GetMapping
    public List<UserDTO> index() {
        return userService.findAll().stream().map(userMapper::toDTO).toList();
    }

    /**
     * Возвращает пользователя по идентификатору.
     *
     * @param id идентификатор
     * @return DTO пользователя
     */
    @GetMapping("/{id}")
    public UserDTO show(@PathVariable Long id) {
        return userMapper.toDTO(userService.findById(id));
    }

    /**
     * Создаёт пользователя.
     *
     * @param data данные для создания
     * @return DTO созданного пользователя
     */
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public UserDTO create(@Valid @RequestBody UserCreateDTO data) {
        return userMapper.toDTO(userService.create(data));
    }

    /**
     * Частично обновляет пользователя.
     *
     * @param id идентификатор
     * @param data данные для обновления
     * @return DTO обновлённого пользователя
     */
    @PutMapping("/{id}")
    public UserDTO update(@PathVariable Long id, @Valid @RequestBody UserUpdateDTO data) {
        return userMapper.toDTO(userService.update(id, data));
    }

    /**
     * Удаляет пользователя.
     *
     * @param id идентификатор
     */
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        userService.delete(id);
    }
}
