import java.util.ArrayList;
import java.util.List;

public class ParcelBox<T extends Parcel> {
    private final List<T> parcels = new ArrayList<>();
    private final double maxWeight;

    public ParcelBox(double maxWeight) {
        if (!Double.isFinite(maxWeight) || maxWeight <= 0) {
            throw new IllegalArgumentException(
                    "Максимальный вес коробки должен быть больше нуля.");
        }

        this.maxWeight = maxWeight;
    }

    public boolean addParcel(T parcel) {
        if (parcel == null || getTotalWeight() + parcel.getWeight() > maxWeight) {
            return false;
        }

        parcels.add(parcel);
        return true;
    }

    public double getTotalWeight() {
        double total = 0;

        for (T parcel : parcels) {
            total += parcel.getWeight();
        }

        return total;
    }

    public List<T> getParcels() {
        return new ArrayList<>(parcels);
    }

    public double getMaxWeight() {
        return maxWeight;
    }
}
