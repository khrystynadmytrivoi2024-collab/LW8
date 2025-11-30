package transport;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import transport.command.*;
import transport.model.Train;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

/**
 * Клас меню, що реалізує взаємодію з користувачем (User Interface).
 * <p>
 * Використовує патерн проєктування "Команда" (Command) для обробки запитів.
 * Відповідає за зчитування команд з консолі та їх виконання.
 */
public class Menu {
    private static final Logger logger = LogManager.getLogger(Menu.class);

    /** Мапа для зберігання команд, де ключ - це текстова назва команди. */
    private final Map<String, Command> commands = new HashMap<>();
    private final Scanner scanner = new Scanner(System.in);
    private final Train train;
    private final String filename;

    /**
     * Конструктор меню.
     *
     * @param train    об'єкт потяга, з яким будуть виконуватися дії.
     * @param filename назва файлу для збереження/завантаження даних.
     */
    public Menu(Train train, String filename) {
        this.train = train;
        this.filename = filename;
        registerCommands();
    }

    /**
     * Реєструє доступні команди у системі.
     * <p>
     * Додає об'єкти команд у мапу {@code commands}.
     */
    private void registerCommands() {
        commands.put("add", new AddWagonCommand(train, scanner));
        commands.put("remove", new RemoveWagonCommand(train, scanner));
        commands.put("edit", new EditWagonCommand(train, scanner));
        commands.put("show", new ShowTrainCommand(train));
        commands.put("stats", new StatisticsCommand(train));
        commands.put("sort", new SortByComfortCommand(train));
        commands.put("search_passengers", new SearchByPassengerRangeCommand(train, scanner));
        commands.put("search_comfort", new SearchByComfortCommand(train, scanner));
        commands.put("search_baggage", new SearchByMinBaggageCommand(train, scanner));
        commands.put("save", new SaveToFileCommand(train, filename));
        commands.put("load", new LoadFromFileCommand(filename, train));
    }

    /**
     * Виводить список доступних команд у консоль.
     */
    private void showHelp() {
        System.out.println("\n=== ДОСТУПНІ КОМАНДИ ===");
        for (Map.Entry<String, Command> entry : commands.entrySet()) {
            System.out.println(entry.getValue().getDescription());
        }
        System.out.println("help - Показати цю довідку");
        System.out.println("exit - Вийти з програми");
        System.out.println("========================\n");
    }

    /**
     * Запускає головний цикл обробки команд.
     * <p>
     * Цикл триває доти, доки користувач не введе команду "exit".
     * Всі дії користувача логуються. Помилки виконання команд перехоплюються,
     * щоб програма не завершувала роботу аварійно.
     */
    public void run() {
        System.out.println("Тип потяга: " + train.getClass().getSimpleName());
        System.out.println("Назва потяга: " + train.getTrainName());
        showHelp();

        boolean running = true;
        while (running) {
            System.out.print("> ");
            String input = scanner.nextLine().trim();

            if (input.isEmpty()) continue;

            String[] parts = input.split(" ", 2);
            String commandKey = parts[0];
            String commandArgs = parts.length > 1 ? parts[1] : "";

            if (commandKey.equalsIgnoreCase("exit")) {
                running = false;
                logger.info("Користувач вибрав вихід.");
                System.out.println("Дякуємо за використання програми!");
            } else if (commandKey.equalsIgnoreCase("help")) {
                showHelp();
            } else {
                Command command = commands.get(commandKey);
                if (command != null) {
                    try {
                        logger.info("Виконання команди: {}", commandKey);
                        command.execute(commandArgs);
                    } catch (Exception e) {
                        logger.error("Помилка при виконанні команди {}", commandKey, e);
                        System.out.println("Помилка виконання команди: " + e.getMessage());
                    }
                } else {
                    logger.warn("Невідома команда: {}", commandKey);
                    System.out.println("Невідома команда: " + commandKey);
                }
            }
        }
    }
}