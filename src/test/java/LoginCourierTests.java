import client.ApiClient;
import io.qameta.allure.Step;
import io.restassured.response.Response;
import model.Courier;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import utils.CourierGenerator;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.notNullValue;

public class LoginCourierTests {

    private ApiClient apiClient = new ApiClient();
    private Courier courier;
    private int courierId;

    @BeforeEach
    public void setUp() {
        courier = CourierGenerator.getRandom();
        sendCreateCourierRequest(courier).then().statusCode(201);
        courierId = getCourierId(courier);
    }

    @Test
    @DisplayName("Курьер может авторизоваться с валидными данными")
    public void courierCanLogin() {
        Response response = sendLoginRequest(courier);
        response.then().statusCode(200).body("id", notNullValue());
    }

    @Test
    @DisplayName("Ошибка при неверном логине")
    public void loginFailsWithWrongLogin() {
        Courier wrongPassCourier = new Courier("wrongLogin", courier.getPassword(), courier.getFirstName());
        Response response = sendLoginRequest(wrongPassCourier);
        response.then().statusCode(404).body("message", equalTo("Учетная запись не найдена"));
    }

    @Test
    @DisplayName("Ошибка при неверном пароле")
    public void loginFailsWithWrongPassword() {
        Courier wrongPassCourier = new Courier(courier.getLogin(), "wrongPassword", courier.getFirstName());
        Response response = sendLoginRequest(wrongPassCourier);
        response.then().statusCode(404).body("message", equalTo("Учетная запись не найдена"));
    }

    @Test
    @DisplayName("Ошибка при пустом логине")
    public void loginFailsWithoutLogin() {
        Courier noLogin = new Courier("", courier.getPassword(), courier.getFirstName());
        Response response = sendLoginRequest(noLogin);
        response.then().statusCode(400).body("message", equalTo("Недостаточно данных для входа"));
    }

    @Test
    @DisplayName("Ошибка при пустом пароле")
    public void loginFailsWithoutPassword() {
        Courier noPassword = new Courier(courier.getLogin(), "", courier.getFirstName());
        Response response = sendLoginRequest(noPassword);
        response.then().statusCode(400).body("message", equalTo("Недостаточно данных для входа"));
    }

    // Steps
    @Step("Отправить запрос на создание курьера")
    public Response sendCreateCourierRequest(Courier courier) {
        return given()
                .header("Content-type", "application/json")
                .body(courier)
                .when()
                .post("/api/v1/courier");
    }

    @Step("Отправить запрос на логин курьера")
    public Response sendLoginRequest(Courier courier) {
        return given()
                .header("Content-type", "application/json")
                .body(courier)
                .when()
                .post("/api/v1/courier/login");
    }

    @Step("Получить ID курьера")
    public int getCourierId(Courier courier) {
        return sendLoginRequest(courier).then().extract().path("id");
    }

    @Step("Удалить курьера по ID")
    public void deleteCourier(int id) {
        given().delete("/api/v1/courier/" + id).then().statusCode(200);
    }

    @AfterEach
    void tearDown() {
        if (courierId != 0) {
            deleteCourier(courierId);
        }
    }
}
