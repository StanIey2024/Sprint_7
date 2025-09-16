import client.ApiClient;
import io.qameta.allure.Step;
import io.restassured.response.Response;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.greaterThan;
import static org.hamcrest.Matchers.notNullValue;

public class OrdersListTests {

    private ApiClient apiClient = new ApiClient();

    @Test
    @DisplayName("Список заказов возвращается")
    public void ordersListCanBeFetched() {
        Response response = sendGetOrdersRequest();
        response.then().statusCode(200).body("orders", notNullValue());
    }


    // Steps
    @Step("Отправляем запрос на получение списка заказов")
    public Response sendGetOrdersRequest() {
        return given()
                .header("Content-type", "application/json")
                .when()
                .get("/api/v1/orders");
    }
}
