import client.ApiClient;
import io.qameta.allure.Step;
import io.restassured.response.Response;
import model.Order;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import utils.OrderGenerator;

import java.util.Arrays;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.notNullValue;

public class CreateOrderTests {

    private ApiClient apiClient = new ApiClient();

    @Test
    @DisplayName("Можно создать заказ без указания цвета")
    public void orderCanBeCreatedWithoutColor() {
        Order order = OrderGenerator.getRandom();
        Response response = sendCreateOrderRequest(order);
        response.then().statusCode(201).body("track", notNullValue());
    }

    @Test
    @DisplayName("Можно создать заказ с разными цветами")
    public void orderCanBeCreatedWithColors() {
        Order order = OrderGenerator.getWithColors(Arrays.asList("BLACK", "GREY"));
        Response response = sendCreateOrderRequest(order);
        response.then().statusCode(201).body("track", notNullValue());

    }

    @Test
    @DisplayName("Можно создать заказ с черным цветом")
    public void orderCanBeCreatedWithColorBlack() {
        Order order = OrderGenerator.getWithColors(Arrays.asList("BLACK"));
        Response response = sendCreateOrderRequest(order);
        response.then().statusCode(201).body("track", notNullValue());

    }

    @Test
    @DisplayName("Можно создать заказ с серым цветом")
    public void orderCanBeCreatedWithColorGrey() {
        Order order = OrderGenerator.getWithColors(Arrays.asList("GREY"));
        Response response = sendCreateOrderRequest(order);
        response.then().statusCode(201).body("track", notNullValue());

    }

    //Steps
    @Step("Отправить запрос на создание заказа")
    public Response sendCreateOrderRequest(Order order) {
        return given()
                .header("Content-type", "application/json")
                .body(order)
                .when()
                .post("/api/v1/orders");
    }
}
