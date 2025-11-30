package transport.command;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import transport.model.*;
import java.util.List;
import java.util.Scanner;

/**
 * Команда для редагування існуючого вагона.
 */
public class EditWagonCommand implements Command {
    private static final Logger logger = LogManager.getLogger(EditWagonCommand.class);
    private final Train train;
    private final Scanner scanner;

    public EditWagonCommand(Train train, Scanner scanner) {
        this.train = train;
        this.scanner = scanner;
    }

    @Override
    public String getDescription() {
        return "edit <індекс> - Редагувати вагон за індексом";
    }

    @Override
    public void execute(String args) {
        try {
            int index;
            // Логіка отримання індексу (з аргументів або вводу)
            if (args != null && !args.trim().isEmpty()) {
                index = Integer.parseInt(args.trim());
            } else {
                System.out.println(train); // Показуємо список, щоб знати індекс
                System.out.print("Введіть індекс вагону для редагування: ");
                index = Integer.parseInt(scanner.nextLine());
            }

            List<Wagon> wagons = train.getWagons();
            if (index < 0 || index >= wagons.size()) {
                logger.warn("Спроба редагувати неіснуючий індекс: {}", index);
                System.out.println("Невірний індекс.");
                return;
            }

            Wagon w = wagons.get(index);
            logger.info("Початок редагування вагона під індексом {}: {}", index, w);

            // Визначаємо тип вагона і запускаємо відповідне редагування
            if (w instanceof PassengerWagon pw) {
                editPassengerWagon(pw);
            } else {
                editCargoWagon(w);
            }

            logger.info("Вагон успішно відредаговано: {}", w);
            System.out.println("Вагон оновлено успішно.");

        } catch (NumberFormatException e) {
            logger.warn("Помилка вводу числа при редагуванні", e);
            System.out.println("Введіть коректне число.");
        } catch (IllegalArgumentException e) {
            logger.warn("Помилка вводу типу або комфорту", e);
            System.out.println("Помилка: введено некоректне значення (enum).");
        } catch (Exception e) {
            logger.error("Критична помилка при редагуванні", e);
            System.out.println("Сталася помилка.");
        }
    }

    private void editPassengerWagon(PassengerWagon pw) {
        System.out.println("=== Редагування пасажирського вагона ===");

        // 1. Зміна пасажирів
        System.out.print("Нове число пасажирів (поточне " + pw.getPassengers() + "): ");
        String passInput = scanner.nextLine();
        if (!passInput.isEmpty()) {
            pw.setPassengers(Integer.parseInt(passInput));
        }

        // 2. Зміна ваги багажу
        System.out.print("Нова вага багажу (поточна " + pw.getBaggageWeight() + "): ");
        String bagInput = scanner.nextLine();
        if (!bagInput.isEmpty()) {
            pw.setBaggageWeight(Double.parseDouble(bagInput));
        }

        // 3. Зміна рівня комфорту (ОСЬ ТУТ ВИКЛИКАЄТЬСЯ setComfortLevel)
        System.out.println("Поточний комфорт: " + pw.getComfortLevel());
        System.out.println("Доступні: LOW, MEDIUM, HIGH, LUXURY");
        System.out.print("Введіть новий рівень (або Enter щоб пропустити): ");
        String comfortInput = scanner.nextLine().trim().toUpperCase();
        if (!comfortInput.isEmpty()) {
            pw.setComfortLevel(ComfortLevel.valueOf(comfortInput));
        }

        // 4. Зміна типу вагона (ОСЬ ТУТ ВИКЛИКАЄТЬСЯ setWagonType)
        System.out.println("Поточний тип: " + pw.getWagonType());
        System.out.println("Доступні: KUPE, PLATSKART, LUX, BUSINESS");
        System.out.print("Введіть новий тип (або Enter щоб пропустити): ");
        String typeInput = scanner.nextLine().trim().toUpperCase();
        if (!typeInput.isEmpty()) {
            pw.setWagonType(WagonType.valueOf(typeInput));
        }
    }

    private void editCargoWagon(Wagon w) {
        System.out.println("=== Редагування вантажного вагона ===");
        System.out.print("Нова вага вантажу (поточна " + w.getBaggageWeight() + "): ");
        String input = scanner.nextLine();
        if (!input.isEmpty()) {
            w.setBaggageWeight(Double.parseDouble(input));
        }
    }
}