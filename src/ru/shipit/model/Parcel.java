package ru.shipit.model;

public abstract class Parcel {

    protected final String description;
    protected final double weight;
    protected final String deliveryAddress;
    protected final int sendDay;

    public Parcel(String description, double weight,
                  String deliveryAddress, int sendDay) {

        if (description == null || description.isBlank()) {
            throw new IllegalArgumentException("Описание не может быть пустым.");
        }

        if (!Double.isFinite(weight) || weight <= 0) {
            throw new IllegalArgumentException("Вес должен быть положительным числом.");
        }

        if (deliveryAddress == null || deliveryAddress.isBlank()) {
            throw new IllegalArgumentException("Адрес доставки не может быть пустым.");
        }

        if (sendDay < 1) {
            throw new IllegalArgumentException("День отправки должен быть больше нуля.");
        }

        this.description = description;
        this.weight = weight;
        this.deliveryAddress = deliveryAddress;
        this.sendDay = sendDay;
    }

    protected abstract int getBaseCost();

    public double calculateDeliveryCost() {
        return weight * getBaseCost();
    }

    public abstract void packageItem();

    public abstract void deliver();

    public String getDescription() {
        return description;
    }

    public double getWeight() {
        return weight;
    }

    public String getDeliveryAddress() {
        return deliveryAddress;
    }

    public int getSendDay() {
        return sendDay;
    }
}
