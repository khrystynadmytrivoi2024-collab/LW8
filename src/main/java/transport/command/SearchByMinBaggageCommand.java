package transport.command;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import transport.model.Train;
import transport.model.Wagon;
import java.util.List;
import java.util.Scanner;

/**
 * Команда для пошуку вагонів, вага багажу в яких перевищує заданий мінімум.
 */
public class SearchByMinBaggageCommand implements Command {
    private static final Logger logger = LogManager.getLogger(SearchByMinBaggageCommand.class);
    private final Train train;
    private final Scanner scanner;

    public SearchByMinBaggageCommand(Train train, Scanner scanner) {
        this.train = train;
        this.scanner = scanner;
    }

    @Override
    public String getDescription() {
        return "search_baggage <мінімум> - Пошук вагонів за мін. вагою багажу";
    }

    @Override
    public void execute(String args) {
        try {
            double min;
            if (args != null && !args.trim().isEmpty()) {
                min = Double.parseDouble(args.trim());
            } else {
                System.out.print("Мінімальна вага багажу: ");
                min = Double.parseDouble(scanner.nextLine());
            }

            logger.info("Пошук вагонів з багажем >= {}", min);

            List<Wagon> results = train.searchByMinBaggage(min);
            if (results.isEmpty()) {
                System.out.println("Вагони не знайдено.");
            } else {
                results.forEach(System.out::println);
            }
        } catch (NumberFormatException e) {
            logger.warn("Помилка вводу числа при пошуку багажу: {}", args);
            System.out.println("Помилка: параметр має бути числом.");
        }
    }
}