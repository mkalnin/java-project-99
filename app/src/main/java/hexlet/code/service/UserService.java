package hexlet.code.service;

import hexlet.code.dto.UserCreateDTO;
import hexlet.code.dto.UserUpdateDTO;
import hexlet.code.exception.ResourceNotFoundException;
import hexlet.code.mapper.UserMapper;
import hexlet.code.model.User;
import hexlet.code.repository.UserRepository;
import java.util.List;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/** Сервис для работы с пользователями. */
@Service
public class UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;
    private final PasswordEncoder passwordEncoder;

    /**
     * Создаёт сервис.
     *
     * @param repository репозиторий пользователей
     * @param mapper преобразователь DTO
     * @param encoder кодировщик паролей
     */
    public UserService(UserRepository repository, UserMapper mapper, PasswordEncoder encoder) {
        this.userRepository = repository;
        this.userMapper = mapper;
        this.passwordEncoder = encoder;
    }

    /**
     * Возвращает всех пользователей.
     *
     * @return список пользователей
     */
    @Transactional(readOnly = true)
    public List<User> findAll() {
        return userRepository.findAll();
    }

    /**
     * Возвращает пользователя по идентификатору.
     *
     * @param id идентификатор
     * @return пользователь
     * @throws ResourceNotFoundException если пользователь не найден
     */
    @Transactional(readOnly = true)
    public User findById(Long id) {
        return userRepository
                .findById(id)
                .orElseThrow(
                        () -> new ResourceNotFoundException("User with id " + id + " not found"));
    }

    /**
     * Создаёт пользователя, хешируя пароль.
     *
     * @param data данные для создания
     * @return созданный пользователь
     */
    @Transactional
    public User create(UserCreateDTO data) {
        var user = userMapper.toEntity(data);
        user.setPasswordDigest(passwordEncoder.encode(data.getPassword()));
        return userRepository.save(user);
    }

    /**
     * Частично обновляет пользователя.
     *
     * @param id идентификатор
     * @param data данные для обновления
     * @return обновлённый пользователь
     */
    @Transactional
    public User update(Long id, UserUpdateDTO data) {
        var user = findById(id);
        userMapper.update(data, user);
        if (data.getPassword() != null) {
            user.setPasswordDigest(passwordEncoder.encode(data.getPassword()));
        }
        return userRepository.save(user);
    }

    /**
     * Удаляет пользователя по идентификатору.
     *
     * @param id идентификатор
     */
    @Transactional
    public void delete(Long id) {
        var user = findById(id);
        userRepository.delete(user);
    }
}
