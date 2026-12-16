import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ParcelTest {

    @Test
    void testStandardParcelDeliveryCost() {
        StandardParcel parcel = new StandardParcel(
                "Книги", 10.0, "Москва", 1);

        assertEquals(600.0, parcel.calculateDeliveryCost());
    }

    @Test
    void testFragileParcelDeliveryCost() {
        FragileParcel parcel = new FragileParcel(
                "Стекло", 10.0, "Москва", 1);

        assertEquals(900.0, parcel.calculateDeliveryCost());
    }

    @Test
    void testPerishableParcelDeliveryCost() {
        PerishableParcel parcel = new PerishableParcel(
                "Продукты", 10.0, "Москва", 1, 5);

        assertEquals(950.0, parcel.calculateDeliveryCost());
    }

    @Test
    void testPerishableParcelNotExpiredBeforeTimeToLive() {
        PerishableParcel parcel = new PerishableParcel(
                "Продукты", 5.0, "Москва", 1, 5);

        assertFalse(parcel.isExpired(5));
    }

    @Test
    void testPerishableParcelNotExpiredAtTimeToLiveBoundary() {
        PerishableParcel parcel = new PerishableParcel(
                "Продукты", 5.0, "Москва", 1, 5);

        assertFalse(parcel.isExpired(6));
    }

    @Test
    void testPerishableParcelExpiredAfterTimeToLive() {
        PerishableParcel parcel = new PerishableParcel(
                "Продукты", 5.0, "Москва", 1, 5);

        assertTrue(parcel.isExpired(7));
    }

    @Test
    void testAddParcelBelowMaxWeight() {
        ParcelBox<StandardParcel> box = new ParcelBox<>(10);

        assertTrue(box.addParcel(
                new StandardParcel("Книги", 5.0, "Москва", 1)));

        assertEquals(5.0, box.getTotalWeight());
    }

    @Test
    void testAddParcelAboveMaxWeight() {
        ParcelBox<StandardParcel> box = new ParcelBox<>(10);

        assertFalse(box.addParcel(
                new StandardParcel("Книги", 11.0, "Москва", 1)));

        assertEquals(0.0, box.getTotalWeight());
    }

    @Test
    void testAddParcelAtMaxWeight() {
        ParcelBox<StandardParcel> box = new ParcelBox<>(10);

        assertTrue(box.addParcel(
                new StandardParcel("Книги", 10.0, "Москва", 1)));

        assertEquals(10.0, box.getTotalWeight());
    }

    @Test
    void testAddNullParcel() {
        ParcelBox<StandardParcel> box = new ParcelBox<>(10);

        assertFalse(box.addParcel(null));
        assertTrue(box.getParcels().isEmpty());
    }

    @Test
    void testRejectNegativeWeight() {
        assertThrows(IllegalArgumentException.class,
                () -> new StandardParcel("Книги", -1, "Москва", 1));
    }

    @Test
    void testRejectNegativeShelfLife() {
        assertThrows(IllegalArgumentException.class,
                () -> new PerishableParcel(
                        "Продукты", 1, "Москва", 1, -1));
    }
}
