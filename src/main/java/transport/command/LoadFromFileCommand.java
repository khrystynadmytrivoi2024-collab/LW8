package transport.command;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import transport.model.Train;
import transport.service.FileManager;

/**
 * Команда для завантаження даних про потяг із файлу.
 * <p>
 * Оновлює список вагонів поточного потяга даними з файлу.
 */
public class LoadFromFileCommand implements Command {
    private static final Logger logger = LogManager.getLogger(LoadFromFileCommand.class);

    private final String filename;
    private final Train train; // Посилання на головний об'єкт потяга

    /**
     * Конструктор команди.
     * @param filename назва файлу.
     * @param train посилання на об'єкт потяга, який треба оновити.
     */
    public LoadFromFileCommand(String filename, Train train) {
        this.filename = filename;
        this.train = train;
    }

    @Override
    public String getDescription() {
        return "load - Завантажити потяг з файлу";
    }

    @Override
    public void execute(String args) {
        logger.info("Спроба завантаження потяга з файлу: {}", filename);

        // 1. Завантажую дані у тимчасовий об'єкт
        Train tempTrain = FileManager.loadTrainFromFile(filename, train.getTrainName());

        // 2. Очищаю поточний список вагонів у головному потязі
        train.getWagons().clear();

        // 3. Копіюю вагони із завантаженого файлу у наш головний потяг
        train.getWagons().addAll(tempTrain.getWagons());

        logger.info("Дані успішно оновлено. Завантажено {} вагонів.", train.getWagons().size());
        System.out.println("Список вагонів оновлено з файлу.");
    }

}