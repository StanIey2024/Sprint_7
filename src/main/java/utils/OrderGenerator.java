package utils;

import model.Order;
import org.apache.commons.lang3.RandomStringUtils;

import java.time.LocalDate;
import java.util.Collections;
import java.util.List;

public class OrderGenerator {

    // генерация случайного заказа без цветов
    public static Order getRandom() {
        String firstName = "Имя" + RandomStringUtils.randomAlphabetic(5);
        String lastName = "Фамилия" + RandomStringUtils.randomAlphabetic(5);
        String address = "Город, ул. " + RandomStringUtils.randomAlphabetic(7);
        String phone = "+7999" + RandomStringUtils.randomNumeric(7);
        String metroStation = String.valueOf((int) (Math.random() * 10) + 1);
        int rentTime = (int) (Math.random() * 5) + 1;
        String deliveryDate = LocalDate.now()
                .plusDays((int) (Math.random() * 5) + 1)
                .toString();

        return new Order(
                firstName,
                lastName,
                address,
                metroStation,
                phone,
                rentTime,
                deliveryDate,
                "Автотест заказ",
                Collections.emptyList()
        );
    }

    // генерация случайного заказа с цветами
    public static Order getWithColors(List<String> colors) {
        String firstName = "Имя" + RandomStringUtils.randomAlphabetic(5);
        String lastName = "Фамилия" + RandomStringUtils.randomAlphabetic(5);
        String address = "Город, ул. " + RandomStringUtils.randomAlphabetic(7);
        String phone = "+7999" + RandomStringUtils.randomNumeric(7);
        String metroStation = String.valueOf((int) (Math.random() * 10) + 1);
        int rentTime = (int) (Math.random() * 5) + 1;
        String deliveryDate = LocalDate.now()
                .plusDays((int) (Math.random() * 5) + 1)
                .toString();

        return new Order(
                firstName,
                lastName,
                address,
                metroStation,
                phone,
                rentTime,
                deliveryDate,
                "Автотест заказ с цветами",
                colors
        );
    }
}
