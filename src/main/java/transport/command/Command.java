package transport.command;

/**
 * Інтерфейс команди для патерну "Команда".
 * Кожна команда реалізує цей інтерфейс.
 */
public interface Command {

    /**
     * Повертає опис команди для help меню.
     * @return опис команди
     */
    String getDescription();

    /**
     * Виконує логіку команди.
     * @param args параметри команди (можуть бути порожніми)
     */
    void execute(String args);
}
