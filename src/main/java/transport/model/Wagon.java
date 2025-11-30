package transport.model; 

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;


/**
 * Абстрактний базовий клас, що описує загальні характеристики будь-якого вагона.
 */
public abstract class Wagon {
    private static final Logger logger = LogManager.getLogger(Wagon.class);

    private int passengers;
    private double baggageWeight;
    private ComfortLevel comfortLevel; // Цей клас має бути в цій же папці

    public Wagon(int passengers, double baggageWeight, ComfortLevel comfortLevel) {
        this.passengers = passengers;
        this.baggageWeight = baggageWeight;
        this.comfortLevel = comfortLevel;
        logger.debug("Створено вагон: [Пас: {}, Багаж: {}, Комфорт: {}]",
                passengers, baggageWeight, comfortLevel);
    }

    public int getPassengers() { return passengers; }
    public double getBaggageWeight() { return baggageWeight; }
    public ComfortLevel getComfortLevel() { return comfortLevel; }

    public void setPassengers(int passengers) {
        logger.info("Зміна пасажирів: {} -> {}", this.passengers, passengers);
        this.passengers = passengers;
    }

    public void setBaggageWeight(double baggageWeight) {
        logger.info("Зміна ваги багажу: {} -> {}", this.baggageWeight, baggageWeight);
        this.baggageWeight = baggageWeight;
    }

    public void setComfortLevel(ComfortLevel comfortLevel) {
        logger.info("Зміна комфорту: {} -> {}", this.comfortLevel, comfortLevel);
        this.comfortLevel = comfortLevel;
    }

    @Override
    public String toString() {
        return String.format("%s | Passengers: %d | Baggage: %.1f kg | Comfort: %s",
                this.getClass().getSimpleName(), passengers, baggageWeight, comfortLevel);
    }
}