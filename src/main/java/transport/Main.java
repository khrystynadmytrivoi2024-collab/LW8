package transport;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import transport.model.*;

import java.util.Scanner;

/**
 * Головний клас програми для управління залізничними перевезеннями.
 * <p>
 * Цей клас є точкою входу в програму. Він відповідає за:
 * <ul>
 * <li>Ініціалізацію логера Log4j2.</li>
 * <li>Вибір типу потяга користувачем.</li>
 * <li>Запуск головного меню.</li>
 * <li>Глобальну обробку критичних помилок.</li>
 * </ul>
 *
 * @author Ваше Ім'я
 * @version 1.0
 */
public class Main {
    /** Логер для запису подій життєвого циклу програми. */
    private static final Logger logger = LogManager.getLogger(Main.class);

    /** Назва файлу для збереження даних за замовчуванням. */
    private static final String FILE_NAME = "train_data.txt";

    private static final Scanner scanner = new Scanner(System.in);

    /**
     * Точка входу в програму.
     * <p>
     * Метод ініціалізує необхідні компоненти та запускає цикл меню.
     * Всі непередбачені помилки перехоплюються тут і логуються з рівнем ERROR.
     *
     * @param args аргументи командного рядка (не використовуються).
     */
    public static void main(String[] args) {
        logger.info("=== Запуск програми Train System ===");
        System.out.println("=== СИСТЕМА УПРАВЛІННЯ ПОТЯГАМИ ===");

        try {
            Train train = selectTrainType();
            Menu menu = new Menu(train, FILE_NAME);
            menu.run();
        } catch (Exception e) {
            // Критична помилка, яка буде відправлена на пошту
            logger.error("Критична помилка завершення програми!", e);
            System.out.println("Сталася критична помилка. Перевірте пошту або лог-файл.");
        } finally {
            scanner.close();
            logger.info("=== Програма завершила роботу ===");
        }
    }

    /**
     * Запитує у користувача тип потяга для створення.
     *
     * @return об'єкт нащадка класу {@link Train} (PassengerTrain, FreightTrain або HighSpeedTrain).
     */
    private static Train selectTrainType() {
        System.out.println("Оберіть тип потяга:");
        System.out.println("1 - Пасажирський потяг");
        System.out.println("2 - Вантажний потяг");
        System.out.println("3 - Високошвидкісний потяг");
        System.out.print("Ваш вибір: ");

        String input = scanner.nextLine();
        int choice = 0;
        try {
            choice = Integer.parseInt(input);
        } catch (NumberFormatException e) {
            logger.warn("Користувач ввів не число при виборі потяга: {}", input);
        }

        System.out.print("Введіть назву потяга: ");
        String trainName = scanner.nextLine();

        logger.info("Створено потяг типу {} з назвою {}", choice, trainName);

        return switch (choice) {
            case 2 -> new FreightTrain(trainName);
            case 3 -> new HighSpeedTrain(trainName);
            default -> new PassengerTrain(trainName);
        };
    }
}