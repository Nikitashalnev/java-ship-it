package ru.shipit.model;

import ru.shipit.tracking.Trackable;

public class FragileParcel extends Parcel implements Trackable {

    private static final int DELIVERY_COST = 3;

    public FragileParcel(String description, double weight,
                         String deliveryAddress, int sendDay) {
        super(description, weight, deliveryAddress, sendDay);
    }

    @Override
    protected int getBaseCost() {
        return DELIVERY_COST;
    }

    @Override
    public void packageItem() {
        System.out.println("Хрупкая посылка упакована с дополнительной защитой.");
    }

    @Override
    public void deliver() {
        System.out.println("Хрупкая посылка доставлена с осторожностью.");
    }

    @Override
    public void reportStatus() {
        System.out.println("Статус хрупкой посылки: отправлена.");
    }
}
