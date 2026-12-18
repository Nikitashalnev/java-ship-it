package ru.shipit.model;

import ru.shipit.tracking.Trackable;

public class ValuableLetter implements Trackable {
    private final String recipient;

    public ValuableLetter(String recipient) {
        if (recipient == null || recipient.isBlank()) {
            throw new IllegalArgumentException(
                    "Имя получателя не должно быть пустым.");
        }

        this.recipient = recipient;
    }

    @Override
    public void reportStatus() {
        System.out.println("Отслеживание: ценное письмо для "
                + recipient + " зарегистрировано.");
    }
}
