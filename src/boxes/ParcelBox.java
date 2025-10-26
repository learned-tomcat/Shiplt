package boxes;

import models.Parcel;
import java.util.ArrayList;
import java.util.List;

public class ParcelBox<T extends Parcel> {
    private int maxWeight;
    private int currentWeight = 0;
    private List<T> parcels = new ArrayList<>();

    public ParcelBox(int maxWeight) {
        this.maxWeight = maxWeight;
    }

    public void addParcel(T parcel) {
        if (currentWeight + parcel.getWeight() > maxWeight) {
            System.out.println("Невозможно добавить посылку " + parcel.getDescription() + " превышен максимальный вес коробки");
            return;
        }
        parcels.add(parcel);
        currentWeight += parcel.getWeight();
        System.out.println("Посылка " + parcel.getDescription() + " добавлена в коробку");
    }

    public List<T> getAllParcels() {
        return parcels;
    }
}


