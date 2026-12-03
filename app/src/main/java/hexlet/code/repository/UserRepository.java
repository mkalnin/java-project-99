package hexlet.code.repository;

import hexlet.code.model.User;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/** Репозиторий пользователей. */
@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    /**
     * Ищет пользователя по адресу электронной почты.
     *
     * @param email адрес электронной почты
     * @return пользователь, если найден
     */
    Optional<User> findByEmail(String email);
}
