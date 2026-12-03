package hexlet.code.component;

import hexlet.code.dto.UserCreateDTO;
import hexlet.code.repository.UserRepository;
import hexlet.code.service.UserService;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

/** Инициализация данных при старте приложения. */
@Component
public final class DataInitializer implements ApplicationRunner {

    private static final String ADMIN_EMAIL = "hexlet@example.com";
    private static final String ADMIN_PASSWORD = "qwerty";

    private final UserRepository userRepository;
    private final UserService userService;

    /**
     * Создаёт инициализатор.
     *
     * @param repository репозиторий пользователей
     * @param service сервис пользователей
     */
    public DataInitializer(UserRepository repository, UserService service) {
        this.userRepository = repository;
        this.userService = service;
    }

    @Override
    public void run(ApplicationArguments args) {
        if (userRepository.findByEmail(ADMIN_EMAIL).isPresent()) {
            return;
        }
        var admin = new UserCreateDTO();
        admin.setEmail(ADMIN_EMAIL);
        admin.setPassword(ADMIN_PASSWORD);
        userService.create(admin);
    }
}
