package ru.shipit.model;

public class PerishableParcel extends Parcel {

    private static final int DELIVERY_COST = 4;

    private final int timeToLive;

    public PerishableParcel(String description, double weight,
                            String deliveryAddress, int sendDay,
                            int timeToLive) {

        super(description, weight, deliveryAddress, sendDay);

        if (timeToLive < 0) {
            throw new IllegalArgumentException(
                    "Срок хранения не может быть отрицательным."
            );
        }

        this.timeToLive = timeToLive;
    }

    @Override
    protected int getBaseCost() {
        return DELIVERY_COST;
    }

    public boolean isExpired(int currentDay) {
        if (currentDay < 1) {
            throw new IllegalArgumentException(
                    "Текущий день должен быть больше нуля."
            );
        }

        return currentDay - sendDay > timeToLive;
    }

    public int getTimeToLive() {
        return timeToLive;
    }

    @Override
    public void packageItem() {
        System.out.println("Скоропортящаяся посылка упакована.");
    }

    @Override
    public void deliver() {
        System.out.println("Скоропортящаяся посылка доставлена.");
    }
}
