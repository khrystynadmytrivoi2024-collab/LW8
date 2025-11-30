package transport.command;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import transport.model.Train;
import transport.model.Wagon;

/**
 * Команда для виведення загальної статистики по потягу.
 */
public class StatisticsCommand implements Command {
    private static final Logger logger = LogManager.getLogger(StatisticsCommand.class);
    private final Train train;

    public StatisticsCommand(Train train) {
        this.train = train;
    }

    @Override
    public String getDescription() {
        return "stats - Показати статистику (пасажири, багаж)";
    }

    @Override
    public void execute(String args) {
        logger.info("Запит статистики для потяга '{}'", train.getTrainName());

        System.out.println("=== Статистика ===");
        System.out.println("Загалом пасажирів: " + train.totalPassengers());
        System.out.println("Загалом багажу: " + train.totalBaggage() + " кг");
        System.out.printf("Середнє пасажирів на вагон: %.2f%n", train.averagePassengers());

        Wagon mostLoaded = train.getMostLoaded();
        if (mostLoaded != null) {
            System.out.println("Найзавантаженіший вагон: " + mostLoaded);
        } else {
            System.out.println("Вагонів немає.");
        }
    }
}