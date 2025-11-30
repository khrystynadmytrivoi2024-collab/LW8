package transport.service;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import transport.model.*;
import java.io.*;
import java.util.Locale;

/**
 * Сервісний клас для роботи з файловою системою.
 * <p>
 * Відповідає за серіалізацію (збереження) та десеріалізацію (завантаження)
 * об'єкта {@link Train} у текстовий файл.
 * Використовує {@link Logger} для фіксації успішних операцій та критичних помилок (IO Errors).
 */
public class FileManager {
    private static final Logger logger = LogManager.getLogger(FileManager.class);

    /**
     * Зберігає стан потяга у текстовий файл.
     * <p>
     * Формат запису: {@code PassengerWagon;Type;Passengers;Baggage;Comfort}.
     * При виникненні помилки доступу або запису, подія логується як ERROR (що викликає відправку пошти).
     *
     * @param train    об'єкт потяга, який потрібно зберегти.
     * @param filename шлях до файлу.
     */
    public static void saveTrainToFile(Train train, String filename) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(filename))) {
            for (Wagon w : train.getWagons()) {
                if (w instanceof PassengerWagon pwagon) {
                    String line = String.format(Locale.US,
                            "PassengerWagon;%s;%d;%.2f;%s",
                            pwagon.getWagonType().name(),
                            pwagon.getPassengers(),
                            pwagon.getBaggageWeight(),
                            pwagon.getComfortLevel().name());
                    pw.println(line);
                }
            }
            logger.info("Дані успішно збережено у файл: {}", filename);
            System.out.println("Файл успішно збережено: " + filename);
        } catch (IOException e) {
            logger.error("ПОМИЛКА ЗБЕРЕЖЕННЯ у файл: {}", filename, e);
            System.out.println("Помилка при збереженні у файл: " + e.getMessage());
        }
    }

    /**
     * Завантажує дані про вагони з файлу у потяг.
     * <p>
     * Якщо файл не знайдено або він має некоректний формат, відповідні повідомлення логуються
     * як WARN або ERROR.
     *
     * @param filename  шлях до файлу.
     * @param trainName назва для нового об'єкта потяга.
     * @return відновлений об'єкт {@link Train} або пустий потяг у разі помилки.
     */
    public static Train loadTrainFromFile(String filename, String trainName) {
        Train train = new Train(trainName);
        File file = new File(filename);

        if (!file.exists()) {
            logger.warn("Файл не знайдено при спробі завантаження: {}", filename);
            System.out.println("Файл не знайдено: " + filename);
            return train;
        }

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty() || line.startsWith("#")) continue;

                String[] parts = line.split(";");
                if (parts.length != 5) continue;
                try {
                    WagonType type = WagonType.valueOf(parts[1].trim());
                    int passengers = Integer.parseInt(parts[2].trim());
                    double baggage = Double.parseDouble(parts[3].trim().replace(',', '.'));
                    ComfortLevel comfort = ComfortLevel.valueOf(parts[4].trim());
                    train.addWagon(new PassengerWagon(type, passengers, baggage, comfort));
                } catch (IllegalArgumentException ex) {
                    logger.warn("Помилка парсингу рядка (невірний формат даних): {}", line, ex);
                }
            }
            logger.info("Дані успішно завантажено з файлу: {}", filename);
            System.out.println("Файл успішно завантажено: " + filename);
        } catch (IOException e) {
            logger.error("ПОМИЛКА ЧИТАННЯ файлу: {}", filename, e);
            System.out.println("Помилка при читанні файлу: " + e.getMessage());
        }
        return train;
    }
}