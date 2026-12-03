package hexlet.code.exception;

/** Исключение, когда запрошенный ресурс не найден. */
public class ResourceNotFoundException extends RuntimeException {

    /**
     * Создаёт исключение с сообщением.
     *
     * @param message описание ошибки
     */
    public ResourceNotFoundException(String message) {
        super(message);
    }
}
