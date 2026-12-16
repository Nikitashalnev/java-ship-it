public class FragileParcel extends Parcel implements Trackable {

    public FragileParcel(String description, double weight,
                         String deliveryAddress, int sendDay) {
        super(description, weight, deliveryAddress, sendDay);
    }

    @Override
    public void packageItem() {
        System.out.println("Посылка обёрнута несколькими слоями мягкого материала.");
    }

    @Override
    public void deliver() {
        System.out.println("Хрупкая посылка доставлена с осторожностью по адресу: "
                + deliveryAddress);
    }

    @Override
    public double calculateDeliveryCost() {
        return 200 + weight * 70;
    }

    @Override
    public void reportStatus() {
        System.out.println("SMS: статус хрупкой посылки «"
                + description + "» обновлён.");
    }
}
