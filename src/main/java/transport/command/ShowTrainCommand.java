package transport.command;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import transport.model.Train;

/**
 * Команда для відображення вмісту потяга.
 */
public class ShowTrainCommand implements Command {
    private static final Logger logger = LogManager.getLogger(ShowTrainCommand.class);
    private final Train train;

    public ShowTrainCommand(Train train) {
        this.train = train;
    }

    @Override
    public String getDescription() { return "show - Показати потяг"; }

    @Override
    public void execute(String args) {
        logger.info("Виклик команди перегляду потяга.");
        System.out.println(train);
    }
}