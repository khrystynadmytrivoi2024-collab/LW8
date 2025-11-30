package transport.command;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import transport.model.Train;
import java.util.Scanner;

/**
 * Команда для видалення вагона з потяга.
 */
public class RemoveWagonCommand implements Command {
    private static final Logger logger = LogManager.getLogger(RemoveWagonCommand.class);
    private final Train train;
    private final Scanner scanner;

    public RemoveWagonCommand(Train train, Scanner scanner) {
        this.train = train;
        this.scanner = scanner;
    }

    @Override
    public String getDescription() { return "remove <індекс> - Видалити вагон"; }

    @Override
    public void execute(String args) {
        try {
            int index;
            if (args != null && !args.trim().isEmpty()) {
                index = Integer.parseInt(args.trim());
            } else {
                System.out.print("Введіть індекс: ");
                index = Integer.parseInt(scanner.nextLine());
            }

            logger.info("Спроба видалення вагона за індексом {}", index);
            train.removeWagon(index);
            System.out.println("Операцію завершено.");
        } catch (NumberFormatException e) {
            logger.warn("Некоректний індекс для видалення: {}", args);
            System.out.println("Індекс має бути числом.");
        }
    }
}