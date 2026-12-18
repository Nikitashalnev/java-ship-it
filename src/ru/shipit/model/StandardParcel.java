package ru.shipit.model;

public class StandardParcel extends Parcel {

    private static final int DELIVERY_COST = 2;

    public StandardParcel(String description, double weight,
                          String deliveryAddress, int sendDay) {
        super(description, weight, deliveryAddress, sendDay);
    }

    @Override
    protected int getBaseCost() {
        return DELIVERY_COST;
    }

    @Override
    public void packageItem() {
        System.out.println("Стандартная посылка упакована.");
    }

    @Override
    public void deliver() {
        System.out.println("Стандартная посылка доставлена.");
    }
}
