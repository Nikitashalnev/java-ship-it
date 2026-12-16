import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Scanner;
import java.util.Set;

public class DeliveryApp {
    private static final Scanner scanner = new Scanner(System.in);
    private static final List<Parcel> allParcels = new ArrayList<>();
    private static final Set<Parcel> sentParcels = new HashSet<>();

    public static void main(String[] args) {
        boolean running = true;

        while (running) {
            showMenu();

            int choice = readInt("Ваш выбор: ");

            switch (choice) {
                case 1 -> addParcel();
                case 2 -> sendParcels();
                case 3 -> calculateCosts();
                case 4 -> packParcelsIntoBox();
                case 5 -> showParcels();
                case 0 -> {
                    running = false;
                    System.out.println("Программа завершена.");
                }
                default -> System.out.println("Неверный выбор. Выберите пункт от 0 до 5.");
            }
        }
    }

    private static void showMenu() {
        System.out.println("\n========== ShipIt ==========");
        System.out.println("1 — Добавить посылку");
        System.out.println("2 — Отправить посылки");
        System.out.println("3 — Рассчитать стоимость доставки");
        System.out.println("4 — Упаковать посылки в коробку");
        System.out.println("5 — Показать список посылок");
        System.out.println("0 — Завершить работу");
    }

    private static void addParcel() {
        System.out.println("\nТип посылки: 1 — стандартная, 2 — хрупкая, 3 — скоропортящаяся");

        int type = readInt("Выберите тип: ");

        if (type < 1 || type > 3) {
            System.out.println("Неизвестный тип посылки.");
            return;
        }

        String description = readNonBlank("Описание: ");
        double weight = readPositiveDouble("Вес (кг): ");
        String address = readNonBlank("Адрес доставки: ");
        int sendDay = readPositiveInt("День отправки: ");

        try {
            Parcel parcel;

            if (type == 1) {
                parcel = new StandardParcel(description, weight, address, sendDay);
            } else if (type == 2) {
                parcel = new FragileParcel(description, weight, address, sendDay);
            } else {
                int ttl = readNonNegativeInt("Срок хранения (дней): ");

                parcel = new PerishableParcel(
                        description, weight, address, sendDay, ttl);
            }

            allParcels.add(parcel);

            System.out.println("Посылка добавлена. Номер: " + allParcels.size());

        } catch (IllegalArgumentException e) {
            System.out.println("Не удалось создать посылку: " + e.getMessage());
        }
    }

    private static void sendParcels() {
        if (allParcels.isEmpty()) {
            System.out.println("Список посылок пуст.");
            return;
        }

        int currentDay = readPositiveInt("Укажите текущий день: ");
        int delivered = 0;

        for (Parcel parcel : allParcels) {
            if (sentParcels.contains(parcel)) {
                continue;
            }

            System.out.println("\nПосылка: " + parcel.getDescription());

            if (currentDay < parcel.getSendDay()) {
                System.out.println(
                        "Отправка пока невозможна: день отправки ещё не наступил.");
                continue;
            }

            if (parcel instanceof PerishableParcel perishable
                    && perishable.isExpired(currentDay)) {
                System.out.println("Срок годности истёк. Посылка не отправлена.");
                continue;
            }

            parcel.packageItem();
            parcel.deliver();

            if (parcel instanceof Trackable trackable) {
                trackable.reportStatus();
            }

            sentParcels.add(parcel);
            delivered++;
        }

        System.out.println("\nОтправлено новых посылок: " + delivered);
    }

    private static void calculateCosts() {
        if (allParcels.isEmpty()) {
            System.out.println("Нет посылок для расчёта.");
            return;
        }

        double total = 0;

        System.out.println("\nСтоимость доставки:");

        for (int i = 0; i < allParcels.size(); i++) {
            Parcel parcel = allParcels.get(i);
            double cost = parcel.calculateDeliveryCost();

            System.out.printf("%d. %s — %.2f руб.%n",
                    i + 1, parcel.getDescription(), cost);

            total += cost;
        }

        System.out.printf("Общая стоимость: %.2f руб.%n", total);
    }

    private static void packParcelsIntoBox() {
        System.out.println("\nТип посылок для коробки: 1 — стандартные, "
                + "2 — хрупкие, 3 — скоропортящиеся");

        int type = readInt("Выберите тип: ");

        if (type < 1 || type > 3) {
            System.out.println("Неизвестный тип.");
            return;
        }

        double maxWeight = readPositiveDouble("Максимальный вес коробки (кг): ");

        try {
            if (type == 1) {
                printBoxContents(fillBox(
                        StandardParcel.class, new ParcelBox<>(maxWeight)));
            } else if (type == 2) {
                printBoxContents(fillBox(
                        FragileParcel.class, new ParcelBox<>(maxWeight)));
            } else {
                printBoxContents(fillBox(
                        PerishableParcel.class, new ParcelBox<>(maxWeight)));
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка создания коробки: " + e.getMessage());
        }
    }

    private static <T extends Parcel> ParcelBox<T> fillBox(
            Class<T> parcelType, ParcelBox<T> box) {

        for (Parcel parcel : allParcels) {
            if (parcelType.isInstance(parcel)) {
                T typedParcel = parcelType.cast(parcel);

                if (!box.addParcel(typedParcel)) {
                    System.out.println(
                            "Не помещается в коробку: " + parcel.getDescription());
                }
            }
        }

        return box;
    }

    private static <T extends Parcel> void printBoxContents(ParcelBox<T> box) {
        System.out.println("\nКоробка: " + box.getParcels().size() + " посылок.");

        System.out.printf("Занятый вес: %.2f кг из %.2f кг.%n",
                box.getTotalWeight(), box.getMaxWeight());

        for (T parcel : box.getParcels()) {
            System.out.println("- " + parcel.getDescription());
        }
    }

    private static void showParcels() {
        if (allParcels.isEmpty()) {
            System.out.println("Список посылок пуст.");
            return;
        }

        System.out.println("\nСписок посылок:");

        for (int i = 0; i < allParcels.size(); i++) {
            Parcel parcel = allParcels.get(i);

            String status = sentParcels.contains(parcel)
                    ? "отправлена"
                    : "ожидает отправки";

            System.out.printf("%d. %s | %.2f кг | %s | день %d | %s%n",
                    i + 1,
                    parcel.getDescription(),
                    parcel.getWeight(),
                    parcel.getDeliveryAddress(),
                    parcel.getSendDay(),
                    status);
        }
    }

    private static String readNonBlank(String prompt) {
        while (true) {
            System.out.print(prompt);

            String value = scanner.nextLine().trim();

            if (!value.isEmpty()) {
                return value;
            }

            System.out.println("Поле не должно быть пустым.");
        }
    }

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);

            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Введите целое число.");
            }
        }
    }

    private static int readPositiveInt(String prompt) {
        while (true) {
            int value = readInt(prompt);

            if (value > 0) {
                return value;
            }

            System.out.println("Значение должно быть больше нуля.");
        }
    }

    private static int readNonNegativeInt(String prompt) {
        while (true) {
            int value = readInt(prompt);

            if (value >= 0) {
                return value;
            }

            System.out.println("Значение не может быть отрицательным.");
        }
    }

    private static double readPositiveDouble(String prompt) {
        while (true) {
            System.out.print(prompt);

            try {
                double value = Double.parseDouble(
                        scanner.nextLine().trim().replace(',', '.'));

                if (Double.isFinite(value) && value > 0) {
                    return value;
                }

            } catch (NumberFormatException ignored) {
                // Повторно запросим значение.
            }

            System.out.println("Введите положительное число.");
        }
    }
}
