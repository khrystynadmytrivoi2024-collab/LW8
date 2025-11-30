package transport.command;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import transport.model.Train;
import transport.model.Wagon;
import java.util.List;
import java.util.Scanner;

/**
 * Команда для пошуку вагонів за діапазоном кількості пасажирів.
 */
public class SearchByPassengerRangeCommand implements Command {
    private static final Logger logger = LogManager.getLogger(SearchByPassengerRangeCommand.class);
    private final Train train;
    private final Scanner scanner;

    public SearchByPassengerRangeCommand(Train train, Scanner scanner) {
        this.train = train;
        this.scanner = scanner;
    }

    @Override
    public String getDescription() {
        return "search_passengers <мін> <макс> - Пошук за діапазоном пасажирів";
    }

    @Override
    public void execute(String args) {
        int min, max;
        try {
            if (args != null && !args.trim().isEmpty()) {
                String[] parts = args.trim().split("\\s+");
                if (parts.length >= 2) {
                    min = Integer.parseInt(parts[0]);
                    max = Integer.parseInt(parts[1]);
                } else {
                    System.out.println("Введіть два числа.");
                    return;
                }
            } else {
                System.out.print("Мін. пасажирів: ");
                min = Integer.parseInt(scanner.nextLine());
                System.out.print("Макс. пасажирів: ");
                max = Integer.parseInt(scanner.nextLine());
            }

            logger.info("Пошук вагонів з пасажирами від {} до {}", min, max);

            List<Wagon> results = train.findByPassengerRange(min, max);
            if (results.isEmpty()) {
                System.out.println("Вагони не знайдено.");
            } else {
                results.forEach(System.out::println);
            }

        } catch (NumberFormatException e) {
            logger.warn("Помилка вводу діапазону пасажирів: {}", args);
            System.out.println("Помилка: введіть цілі числа.");
        }
    }
}