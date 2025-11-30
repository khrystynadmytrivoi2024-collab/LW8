package transport.command;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import transport.model.*;
import java.util.Scanner;

/**
 * Команда для додавання нового вагона до поточного потяга.
 */
public class AddWagonCommand implements Command {
    private static final Logger logger = LogManager.getLogger(AddWagonCommand.class);

    private final Train train;
    private final Scanner scanner;

    public AddWagonCommand(Train train, Scanner scanner) {
        this.train = train;
        this.scanner = scanner;
    }

    @Override
    public String getDescription() {
        return "add - Додати вагон до потяга";
    }

    @Override
    public void execute(String args) {
        System.out.println("Додавання вагону...");
        logger.info("Користувач ініціював додавання вагону.");

        try {
            if (train instanceof FreightTrain) {
                addFreightWagonInteractive();
            } else {
                addPassengerWagonInteractive();
            }
        } catch (Exception e) {
            logger.error("Помилка під час введення даних для вагону", e);
            System.out.println("Сталася помилка при введенні даних. Спробуйте ще раз.");
        }
    }

    private void addFreightWagonInteractive() {
        System.out.print("Вага вантажу (кг): ");
        double cargoWeight = Double.parseDouble(scanner.nextLine());

        Wagon wagon = new Wagon(0, cargoWeight, ComfortLevel.LOW) {
            @Override
            public String toString() {
                return String.format("Вантажний вагон { вантаж=%.1fkg }", getBaggageWeight());
            }
        };

        boolean added = train.addWagon(wagon);
        if (!added) logger.warn("Вагон не було додано через обмеження потяга.");
    }

    private void addPassengerWagonInteractive() {
        System.out.println("Оберіть тип вагону (KUPE, PLATSKART, LUX, BUSINESS):");
        WagonType type = WagonType.valueOf(scanner.nextLine().trim().toUpperCase());

        System.out.print("Кількість пасажирів: ");
        int passengers = Integer.parseInt(scanner.nextLine());

        System.out.print("Вага багажу (кг): ");
        double baggage = Double.parseDouble(scanner.nextLine());

        System.out.println("Рівень комфорту (LOW, MEDIUM, HIGH, LUXURY):");
        ComfortLevel comfort = ComfortLevel.valueOf(scanner.nextLine().trim().toUpperCase());

        PassengerWagon wagon = new PassengerWagon(type, passengers, baggage, comfort);
        boolean added = train.addWagon(wagon);

        if (!added) logger.warn("Пасажирський вагон не додано через обмеження потяга.");
    }
}