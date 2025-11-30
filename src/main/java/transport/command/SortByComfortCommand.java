package transport.command;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import transport.model.Train;

/**
 * Команда для сортування вагонів за рівнем комфорту.
 */
public class SortByComfortCommand implements Command {
    private static final Logger logger = LogManager.getLogger(SortByComfortCommand.class);
    private final Train train;

    public SortByComfortCommand(Train train) {
        this.train = train;
    }

    @Override
    public String getDescription() {
        return "sort - Сортувати вагони за комфортом";
    }

    @Override
    public void execute(String args) {
        logger.info("Виклик сортування вагонів за рівнем комфорту.");
        train.sortByComfort();
        System.out.println("Вагони відсортовано.");
        // Можна автоматично показати результат
        System.out.println(train);
    }
}