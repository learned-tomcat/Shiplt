package tests;

import models.*;
import boxes.ParcelBox;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ParcelTests {

    // юнит-тест на стоимость доставки
    @Test
    void testStandardParcelCost() {
        StandardParcel parcel = new StandardParcel("Скетчбук", 5, "ул. Большая Садовая 28", 10);
        assertEquals(10, parcel.calculateDeliveryCost(), "Стоимость стандартной посылки рассчитана неверно!");
    }

    @Test
    void testFragileParcelCost() {
        FragileParcel parcel = new FragileParcel("Фотоаппарат", 3, "ул. Автозаводская 33/7", 5);
        assertEquals(12, parcel.calculateDeliveryCost(), "Стоимость хрупкой посылки рассчитана неверно!");
    }

    @Test
    void testPerishableParcelCost() {
        PerishableParcel parcel = new PerishableParcel("Торт клубничный", 4, "ул. Покровская 31", 7, 3);
        assertEquals(12, parcel.calculateDeliveryCost(), "Стоимость скоропортящейся посылки рассчитана неверно!");
    }

    // тест isExpired
    @Test
    void testPerishableParcelIsExpired() {
        PerishableParcel parcel = new PerishableParcel("Торт клубничный", 4, "ул. Покровская 31", 7, 3);

        assertFalse(parcel.isExpired(9), "Посылка не должна быть испорчена");
        assertFalse(parcel.isExpired(10), "Посылка в последний день не должна считаться испорченной");
        assertTrue(parcel.isExpired(11), "Посылка должна быть испорчена");
    }

    // тест на коробку
    @Test
    void testParcelBoxAddParcel() {
        ParcelBox<StandardParcel> box = new ParcelBox<>(10);

        StandardParcel parcel1 = new StandardParcel("Скетчбук", 5, "ул. Большая Садовая 28", 1);
        StandardParcel parcel2 = new StandardParcel("Фотоаппарат", 5, "ул. Автозаводская 33/7", 2);
        StandardParcel parcel3 = new StandardParcel("Книга", 3, "ул. Ленина 15", 3);

        // 1 посылка помещается
        box.addParcel(parcel1);
        assertEquals(1, box.getAllParcels().size(), "Первая посылка должна добавляться");

        // границы
        box.addParcel(parcel2);
        assertEquals(2, box.getAllParcels().size(), "Вторая посылка должна добавляться, суммарный вес равен max");

        // превышен вес
        box.addParcel(parcel3);
        assertEquals(2, box.getAllParcels().size(), "Третья посылка не должна добавляться, превышен max вес");
    }
}

