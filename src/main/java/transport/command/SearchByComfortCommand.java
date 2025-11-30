package transport.command;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import transport.model.Train;
import transport.model.ComfortLevel;
import transport.model.Wagon;
import java.util.List;
import java.util.Scanner;

/**
 * Команда для пошуку вагонів за заданим рівнем комфорту.
 */
public class SearchByComfortCommand implements Command {
    private static final Logger logger = LogManager.getLogger(SearchByComfortCommand.class);
    private final Train train;
    private final Scanner scanner;

    public SearchByComfortCommand(Train train, Scanner scanner) {
        this.train = train;
        this.scanner = scanner;
    }

    @Override
    public String getDescription() {
        return "search_comfort <рівень> - Пошук вагонів за рівнем комфорту";
    }

    @Override
    public void execute(String args) {
        ComfortLevel comfort;
        try {
            if (args != null && !args.trim().isEmpty()) {
                comfort = ComfortLevel.valueOf(args.trim().toUpperCase());
            } else {
                System.out.println("Рівні: LOW, MEDIUM, HIGH, LUXURY");
                System.out.print("Введіть рівень: ");
                comfort = ComfortLevel.valueOf(scanner.nextLine().trim().toUpperCase());
            }

            logger.info("Виконується пошук вагонів з комфортом: {}", comfort);

            List<Wagon> results = train.searchByComfort(comfort);
            if (results.isEmpty()) {
                System.out.println("Вагони не знайдено.");
                logger.info("Пошук не дав результатів.");
            } else {
                results.forEach(System.out::println);
                logger.info("Знайдено {} вагонів.", results.size());
            }

        } catch (IllegalArgumentException e) {
            logger.warn("Користувач ввів некоректний рівень комфорту: {}", args);
            System.out.println("Помилка: Такого рівня комфорту не існує.");
        }
    }
}