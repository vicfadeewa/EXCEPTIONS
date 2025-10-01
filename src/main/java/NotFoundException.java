public class NotFoundException extends RuntimeException {
    public NotFoundException(int id) {
        super("Товар с id = " + id + " не найден"); // Добавлен пробел перед "не найден"
    }
}

