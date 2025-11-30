package transport.command;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import transport.model.Train;
import transport.service.FileManager;

/**
 * Команда для збереження потяга у файл.
 */
public class SaveToFileCommand implements Command {
    private static final Logger logger = LogManager.getLogger(SaveToFileCommand.class);
    private final Train train;
    private final String filename;

    public SaveToFileCommand(Train train, String filename) {
        this.train = train;
        this.filename = filename;
    }

    @Override
    public String getDescription() { return "save - Зберегти у файл"; }

    @Override
    public void execute(String args) {
        logger.info("Ініційовано збереження у файл: {}", filename);
        FileManager.saveTrainToFile(train, filename);
    }
}