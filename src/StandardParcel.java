public class StandardParcel extends Parcel {

    public StandardParcel(String description, double weight,
                          String deliveryAddress, int sendDay) {
        super(description, weight, deliveryAddress, sendDay);
    }

    @Override
    public void packageItem() {
        System.out.println("Стандартная упаковка посылки.");
    }

    @Override
    public void deliver() {
        System.out.println("Стандартная посылка доставлена по адресу: " + deliveryAddress);
    }

    @Override
    public double calculateDeliveryCost() {
        return 100 + weight * 50;
    }
}
