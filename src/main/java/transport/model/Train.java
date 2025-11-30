package transport.model;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import java.util.*;
import java.util.stream.Collectors;

/**
 * Базовий клас потяга.
 * <p>
 * Зберігає список вагонів та надає базові методи для маніпуляції ними.
 */
public class Train {
    private static final Logger logger = LogManager.getLogger(Train.class);

    protected final String trainName;
    protected final List<Wagon> wagons = new ArrayList<>();

    /**
     * Конструктор потяга.
     * @param trainName назва потяга.
     */
    public Train(String trainName) {
        this.trainName = trainName;
    }

    public String getTrainName() { return trainName; }

    /**
     * Додає вагон до потяга.
     * @param wagon вагон для додавання.
     * @return true, якщо додано успішно.
     */
    public boolean addWagon(Wagon wagon) {
        wagons.add(wagon);
        // Логуємо на рівні DEBUG, бо це базова операція
        logger.debug("Вагон додано до базового списку потяга '{}'", trainName);
        return true;
    }

    /**
     * Видаляє вагон за індексом.
     * @param index індекс вагона (починаючи з 0).
     */
    public void removeWagon(int index) {
        if (index >= 0 && index < wagons.size()) {
            Wagon removed = wagons.remove(index);
            logger.info("Видалено вагон з позиції {}: {}", index, removed);
        } else {
            logger.warn("Спроба видалити вагон за невірним індексом: {}", index);
        }
    }

    public List<Wagon> getWagons() { return wagons; }

    public int totalPassengers() { return wagons.stream().mapToInt(Wagon::getPassengers).sum(); }

    public double totalBaggage() { return wagons.stream().mapToDouble(Wagon::getBaggageWeight).sum(); }

    public double averagePassengers() {
        return wagons.isEmpty() ? 0.0 : (double) totalPassengers() / wagons.size();
    }

    public Wagon getMostLoaded() {
        return wagons.stream().max(Comparator.comparingInt(Wagon::getPassengers)).orElse(null);
    }

    public Wagon getMostComfortable() {
        return wagons.stream().max(Comparator.comparingInt(w -> w.getComfortLevel().ordinal())).orElse(null);
    }

    public List<Wagon> searchByComfort(ComfortLevel level) {
        logger.info("Пошук вагонів за комфортом: {}", level);
        return wagons.stream().filter(w -> w.getComfortLevel() == level).collect(Collectors.toList());
    }

    public List<Wagon> searchByMinBaggage(double minWeight) {
        logger.info("Пошук вагонів з багажем більше ніж: {}", minWeight);
        return wagons.stream().filter(w -> w.getBaggageWeight() >= minWeight).collect(Collectors.toList());
    }

    public List<Wagon> findByPassengerRange(int min, int max) {
        logger.info("Пошук вагонів з пасажирами в діапазоні [{}, {}]", min, max);
        return wagons.stream()
                .filter(w -> w.getPassengers() >= min && w.getPassengers() <= max)
                .collect(Collectors.toList());
    }

    public void sortByComfort() {
        wagons.sort(Comparator.comparingInt(w -> w.getComfortLevel().ordinal()));
        logger.info("Вагони відсортовано за рівнем комфорту.");
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("Train: " + trainName + "\n");
        for (int i = 0; i < wagons.size(); i++) sb.append(String.format("[%d] %s%n", i, wagons.get(i)));
        return sb.toString();
    }
}