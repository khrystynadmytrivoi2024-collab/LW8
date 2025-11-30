package transport.model;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * Клас вантажного потяга.
 * Дозволяє додавати тільки вантажні вагони та рахує загальну вагу.
 */
public class FreightTrain extends Train {
    private static final Logger logger = LogManager.getLogger(FreightTrain.class);
    private double totalCargo = 0.0;

    public FreightTrain(String trainName) {
        super(trainName);
    }

    @Override
    public boolean addWagon(Wagon wagon) {
        if (!(wagon instanceof PassengerWagon)) {
            super.addWagon(wagon);
            totalCargo += wagon.getBaggageWeight();
            System.out.println("Вантажний вагон успішно додано.");
            logger.info("До вантажного потяга додано вагон. Вага вантажу: +{}", wagon.getBaggageWeight());
            return true;
        } else {
            System.out.println("Вантажний потяг не може мати пасажирські вагони.");
            logger.warn("Невдала спроба додати пасажирський вагон до вантажного потяга.");
            return false;
        }
    }

    public double getTotalCargo() { return totalCargo; }
}