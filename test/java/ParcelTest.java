package ru.shipit.model;

import org.junit.jupiter.api.Test;
import ru.shipit.box.ParcelBox;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ParcelTest {

    @Test
    void testStandardParcelDeliveryCost() {
        StandardParcel parcel = new StandardParcel(
                "Книги", 10, "Москва", 1
        );

        assertEquals(20.0, parcel.calculateDeliveryCost(), 0.001);
    }

    @Test
    void testFragileParcelDeliveryCost() {
        FragileParcel parcel = new FragileParcel(
                "Стекло", 10, "Москва", 1
        );

        assertEquals(30.0, parcel.calculateDeliveryCost(), 0.001);
    }

    @Test
    void testPerishableParcelDeliveryCost() {
        PerishableParcel parcel = new PerishableParcel(
                "Продукты", 10, "Москва", 1, 5
        );

        assertEquals(40.0, parcel.calculateDeliveryCost(), 0.001);
    }

    @Test
    void testPerishableParcelNotExpiredWithinTimeToLive() {
        PerishableParcel parcel = new PerishableParcel(
                "Продукты", 2, "Москва", 1, 5
        );

        assertFalse(parcel.isExpired(6));
    }

    @Test
    void testPerishableParcelExpiredAfterTimeToLive() {
        PerishableParcel parcel = new PerishableParcel(
                "Продукты", 2, "Москва", 1, 5
        );

        assertTrue(parcel.isExpired(7));
    }

    @Test
    void testPerishableParcelNotExpiredOnSendDay() {
        PerishableParcel parcel = new PerishableParcel(
                "Продукты", 2, "Москва", 3, 5
        );

        assertFalse(parcel.isExpired(3));
    }

    @Test
    void testNegativeWeightThrowsException() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new StandardParcel(
                        "Книги", -1, "Москва", 1
                )
        );
    }

    @Test
    void testZeroWeightThrowsException() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new StandardParcel(
                        "Книги", 0, "Москва", 1
                )
        );
    }

    @Test
    void testEmptyDescriptionThrowsException() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new StandardParcel(
                        "", 2, "Москва", 1
                )
        );
    }

    @Test
    void testEmptyAddressThrowsException() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new StandardParcel(
                        "Книги", 2, "", 1
                )
        );
    }

    @Test
    void testNegativeSendDayThrowsException() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new StandardParcel(
                        "Книги", 2, "Москва", 0
                )
        );
    }

    @Test
    void testNegativeTimeToLiveThrowsException() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new PerishableParcel(
                        "Продукты", 2, "Москва", 1, -1
                )
        );
    }

    @Test
    void testParcelBoxAddsParcel() {
        ParcelBox<Parcel> box = new ParcelBox<>(20);

        StandardParcel parcel = new StandardParcel(
                "Книги", 5, "Москва", 1
        );

        box.addParcel(parcel);

        assertEquals(5.0, box.getTotalWeight(), 0.001);
        assertEquals(1, box.getParcels().size());
    }

    @Test
    void testParcelBoxRejectsOverweightParcel() {
        ParcelBox<Parcel> box = new ParcelBox<>(5);

        StandardParcel parcel = new StandardParcel(
                "Книги", 6, "Москва", 1
        );

        assertThrows(
                IllegalArgumentException.class,
                () -> box.addParcel(parcel)
        );
    }

    @Test
    void testParcelBoxRejectsNullParcel() {
        ParcelBox<Parcel> box = new ParcelBox<>(20);

        assertThrows(
                IllegalArgumentException.class,
                () -> box.addParcel(null)
        );
    }

    @Test
    void testParcelBoxAllowsExactMaximumWeight() {
        ParcelBox<Parcel> box = new ParcelBox<>(5);

        StandardParcel parcel = new StandardParcel(
                "Книги", 5, "Москва", 1
        );

        assertDoesNotThrow(() -> box.addParcel(parcel));
        assertEquals(5.0, box.getTotalWeight(), 0.001);
    }

    @Test
    void testGetParcelsReturnsUnmodifiableList() {
        ParcelBox<Parcel> box = new ParcelBox<>(20);

        box.addParcel(new StandardParcel(
                "Книги", 5, "Москва", 1
        ));

        List<Parcel> result = box.getParcels();

        assertThrows(
                UnsupportedOperationException.class,
                () -> result.add(new StandardParcel(
                        "Журнал", 1, "Москва", 1
                ))
        );
    }
}
