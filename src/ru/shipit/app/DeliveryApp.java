package ru.shipit.app;

import ru.shipit.box.ParcelBox;
import ru.shipit.model.FragileParcel;
import ru.shipit.model.Parcel;
import ru.shipit.model.PerishableParcel;
import ru.shipit.model.StandardParcel;
import ru.shipit.model.ValuableLetter;
import ru.shipit.tracking.Trackable;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class DeliveryApp {

    private static final Scanner scanner = new Scanner(System.in);

    private static final List<Parcel> parcels = new ArrayList<>();

    private static final ParcelBox<Parcel> parcelBox =
            new ParcelBox<>(100);

    public static void main(String[] args) {

        boolean running = true;

        while (running) {
            printMenu();

            int choice = readInt();

            switch (choice) {
                case 1 -> addParcel();
                case 2 -> sendParcels();
                case 3 -> calculateCosts();
                case 4 -> packParcel();
                case 5 -> showParcels();
                case 6 -> reportTracking();
                case 0 -> {
                    running = false;
                    System.out.println("Программа завершена.");
                }
                default -> System.out.println("Неверный пункт меню.");
            }
        }

        scanner.close();
    }

    private static void printMenu() {
        System.out.println("\n=== ShipIt ===");
        System.out.println("1. Добавить посылку");
        System.out.println("2. Отправить все посылки");
        System.out.println("3. Рассчитать стоимость доставки");
        System.out.println("4. Упаковать посылку в коробку");
        System.out.println("5. Показать список посылок");
        System.out.println("6. Проверить статус отслеживания");
        System.out.println("0. Выход");
        System.out.print("Выберите действие: ");
    }

    private static void addParcel() {
        System.out.println("\nВыберите тип посылки:");
        System.out.println("1. Стандартная");
        System.out.println("2. Хрупкая");
        System.out.println("3. Скоропортящаяся");

        int type = readInt();

        System.out.print("Введите описание: ");
        String description = scanner.nextLine();

        System.out.print("Введите вес: ");
        double weight = readDouble();

        System.out.print("Введите адрес доставки: ");
        String address = scanner.nextLine();

        System.out.print("Введите день отправки: ");
        int sendDay = readInt();

        try {
            Parcel parcel;

            switch (type) {
                case 1 -> parcel = new StandardParcel(
                        description, weight, address, sendDay
                );
                case 2 -> parcel = new FragileParcel(
                        description, weight, address, sendDay
                );
                case 3 -> {
                    System.out.print("Введите срок хранения: ");
                    int timeToLive = readInt();

                    parcel = new PerishableParcel(
                            description, weight, address,
                            sendDay, timeToLive
                    );
                }
                default -> {
                    System.out.println("Неизвестный тип посылки.");
                    return;
                }
            }

            parcels.add(parcel);
            System.out.println("Посылка успешно добавлена.");

        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }

    private static void sendParcels() {
        if (parcels.isEmpty()) {
            System.out.println("Список посылок пуст.");
            return;
        }

        for (Parcel parcel : parcels) {
            parcel.deliver();
        }
    }

    private static void calculateCosts() {
        if (parcels.isEmpty()) {
            System.out.println("Список посылок пуст.");
            return;
        }

        double totalCost = 0;

        for (Parcel parcel : parcels) {
            double cost = parcel.calculateDeliveryCost();

            System.out.println(
                    parcel.getDescription() + ": " + cost
            );

            totalCost += cost;
        }

        System.out.println("Общая стоимость доставки: " + totalCost);
    }

    private static void packParcel() {
        if (parcels.isEmpty()) {
            System.out.println("Нет посылок для упаковки.");
            return;
        }

        showParcels();

        System.out.print("Введите номер посылки: ");
        int index = readInt() - 1;

        if (index < 0 || index >= parcels.size()) {
            System.out.println("Неверный номер посылки.");
            return;
        }

        Parcel parcel = parcels.get(index);

        try {
            parcelBox.addParcel(parcel);
            parcel.packageItem();

            System.out.println("Посылка добавлена в коробку.");
            System.out.println(
                    "Общий вес коробки: " + parcelBox.getTotalWeight()
            );

        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка упаковки: " + e.getMessage());
        }
    }

    private static void showParcels() {
        if (parcels.isEmpty()) {
            System.out.println("Список посылок пуст.");
            return;
        }

        System.out.println("\nСписок посылок:");

        for (int i = 0; i < parcels.size(); i++) {
            Parcel parcel = parcels.get(i);

            System.out.println(
                    (i + 1) + ". "
                            + parcel.getDescription()
                            + " | Вес: " + parcel.getWeight()
                            + " | Адрес: " + parcel.getDeliveryAddress()
            );
        }
    }

    private static void reportTracking() {
        boolean found = false;

        for (Parcel parcel : parcels) {
            if (parcel instanceof Trackable trackable) {
                trackable.reportStatus();
                found = true;
            }
        }

        if (!found) {
            System.out.println(
                    "Нет посылок с поддержкой отслеживания."
            );
        }
    }

    private static int readInt() {
        while (true) {
            try {
                int value = Integer.parseInt(scanner.nextLine().trim());
                return value;
            } catch (NumberFormatException e) {
                System.out.print("Введите целое число: ");
            }
        }
    }

    private static double readDouble() {
        while (true) {
            try {
                String input = scanner.nextLine().trim().replace(',', '.');
                return Double.parseDouble(input);
            } catch (NumberFormatException e) {
                System.out.print("Введите число: ");
            }
        }
    }
}
