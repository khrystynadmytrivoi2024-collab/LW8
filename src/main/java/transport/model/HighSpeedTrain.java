package transport.model;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * Високошвидкісний потяг.
 * Має суворі обмеження на кількість вагонів та рівень комфорту.
 */
public class HighSpeedTrain extends PassengerTrain {
    private static final Logger logger = LogManager.getLogger(HighSpeedTrain.class);

    private static final ComfortLevel MIN_COMFORT = ComfortLevel.HIGH;
    private static final int MAX_WAGONS = 5;

    public HighSpeedTrain(String trainName) {
        super(trainName);
    }

    @Override
    public boolean addWagon(Wagon wagon) {
        if (!(wagon instanceof PassengerWagon)) {
            logger.warn("Спроба додати вантажний вагон до швидкісного потяга.");
            System.out.println("Високошвидкісний потяг може мати лише пасажирські вагони.");
            return false;
        }

        if (wagon.getComfortLevel().ordinal() < MIN_COMFORT.ordinal()) {
            logger.warn("Відхилено вагон через низький комфорт: {}", wagon.getComfortLevel());
            System.out.println("Високошвидкісний потяг допускає лише вагони з комфортом HIGH або вище.");
            return false;
        }

        if (getWagons().size() >= MAX_WAGONS) {
            logger.warn("Досягнуто ліміт вагонів ({}) для швидкісного потяга.", MAX_WAGONS);
            System.out.println("Досягнуто максимальну кількість вагонів (" + MAX_WAGONS + ").");
            return false;
        }

        super.addWagon(wagon);
        return true;
    }
}