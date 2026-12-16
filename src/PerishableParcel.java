public class PerishableParcel extends Parcel {
    private final int timeToLive;

    public PerishableParcel(String description, double weight,
                            String deliveryAddress, int sendDay,
                            int timeToLive) {
        super(description, weight, deliveryAddress, sendDay);

        if (timeToLive < 0) {
            throw new IllegalArgumentException(
                    "Срок хранения не может быть отрицательным.");
        }

        this.timeToLive = timeToLive;
    }

    @Override
    public void packageItem() {
        System.out.println("Посылка упакована в специальную упаковку.");
    }

    @Override
    public void deliver() {
        System.out.println("Скоропортящаяся посылка доставлена по адресу: "
                + deliveryAddress);
    }

    @Override
    public double calculateDeliveryCost() {
        return 150 + weight * 80;
    }

    public boolean isExpired(int currentDay) {
        if (currentDay < sendDay) {
            throw new IllegalArgumentException(
                    "Текущий день не может быть раньше дня отправки.");
        }

        return currentDay - sendDay > timeToLive;
    }

    public int getTimeToLive() {
        return timeToLive;
    }
}
