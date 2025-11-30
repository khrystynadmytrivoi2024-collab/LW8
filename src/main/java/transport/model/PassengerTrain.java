package transport.model;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * Клас пасажирського потяга.
 * Дозволяє додавати тільки пасажирські вагони.
 */
public class PassengerTrain extends Train {
    private static final Logger logger = LogManager.getLogger(PassengerTrain.class);

    public PassengerTrain(String trainName) {
        super(trainName);
    }

    @Override
    public boolean addWagon(Wagon wagon) {
        if (wagon instanceof PassengerWagon) {
            super.addWagon(wagon);
            System.out.println("Вагон успішно додано.");
            logger.info("До пасажирського потяга додано вагон: {}", wagon);
            return true;
        } else {
            System.out.println("Можна додавати тільки пасажирські вагони.");
            logger.warn("Невдала спроба додати не-пасажирський вагон ({}) до PassengerTrain", wagon.getClass().getSimpleName());
            return false;
        }
    }
}