package ru.shipit.box;

import ru.shipit.model.Parcel;

import java.util.ArrayList;
import java.util.List;

public class ParcelBox<T extends Parcel> {

    private final double maxWeight;
    private final List<T> parcels = new ArrayList<>();

    public ParcelBox(double maxWeight) {
        if (!Double.isFinite(maxWeight) || maxWeight < 0) {
            throw new IllegalArgumentException(
                    "Максимальный вес не может быть отрицательным."
            );
        }

        this.maxWeight = maxWeight;
    }

    public void addParcel(T parcel) {
        if (parcel == null) {
            throw new IllegalArgumentException(
                    "Нельзя добавить пустую посылку."
            );
        }

        if (getTotalWeight() + parcel.getWeight() > maxWeight) {
            throw new IllegalArgumentException(
                    "Превышен максимальный вес коробки."
            );
        }

        parcels.add(parcel);
    }

    public double getTotalWeight() {
        double totalWeight = 0;

        for (T parcel : parcels) {
            totalWeight += parcel.getWeight();
        }

        return totalWeight;
    }

    public List<T> getParcels() {
        return List.copyOf(parcels);
    }

    public double getMaxWeight() {
        return maxWeight;
    }
}
