public abstract class Parcel {
    protected final String description;
    protected final double weight;
    protected final String deliveryAddress;
    protected final int sendDay;

    public Parcel(String description, double weight, String deliveryAddress, int sendDay) {
        if (description == null || description.isBlank()) {
            throw new IllegalArgumentException("Описание не должно быть пустым.");
        }
        if (!Double.isFinite(weight) || weight <= 0) {
            throw new IllegalArgumentException("Вес должен быть положительным числом.");
        }
        if (deliveryAddress == null || deliveryAddress.isBlank()) {
            throw new IllegalArgumentException("Адрес не должен быть пустым.");
        }
        if (sendDay < 1) {
            throw new IllegalArgumentException("День отправки должен быть положительным.");
        }

        this.description = description;
        this.weight = weight;
        this.deliveryAddress = deliveryAddress;
        this.sendDay = sendDay;
    }

    public abstract void packageItem();

    public abstract void deliver();

    public abstract double calculateDeliveryCost();

    public double getWeight() {
        return weight;
    }

    public String getDescription() {
        return description;
    }

    public String getDeliveryAddress() {
        return deliveryAddress;
    }

    public int getSendDay() {
        return sendDay;
    }
}
