package transport.model;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * Клас, що описує пасажирський вагон.
 * <p>
 * Розширює базовий клас {@link Wagon}, додаючи специфічний тип вагона (купе, плацкарт тощо).
 */
public class PassengerWagon extends Wagon {
    // Ініціалізую логер саме для цього класу
    private static final Logger logger = LogManager.getLogger(PassengerWagon.class);

    /** Тип пасажирського вагону (KUPE, PLATSKART...). */
    private WagonType wagonType;

    /**
     * Конструктор пасажирського вагону.
     *
     * @param wagonType     тип вагону.
     * @param passengers    кількість пасажирів.
     * @param baggageWeight вага багажу.
     * @param comfortLevel  рівень комфорту.
     */
    public PassengerWagon(WagonType wagonType, int passengers, double baggageWeight, ComfortLevel comfortLevel) {
        super(passengers, baggageWeight, comfortLevel); // Це викличе лог у батьківському класі Wagon
        this.wagonType = wagonType;
        // Додатковий лог для специфіки пасажирського вагона
        logger.debug("Уточнено тип вагона: {}", wagonType);
    }

    public WagonType getWagonType() {
        return wagonType;
    }

    /**
     * Встановлює новий тип вагона.
     * Логує зміну типу.
     * * @param wagonType новий тип.
     */
    public void setWagonType(WagonType wagonType) {
        logger.info("Зміна типу вагона: {} -> {}", this.wagonType, wagonType);
        this.wagonType = wagonType;
    }

    @Override
    public String toString() {
        return String.format(
                "PassengerWagon { type=%s, passengers=%d, baggage=%.1fkg, comfort=%s }",
                wagonType, getPassengers(), getBaggageWeight(), getComfortLevel()
        );
    }
}