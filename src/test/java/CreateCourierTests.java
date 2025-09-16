import client.ApiClient;
import io.qameta.allure.Description;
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

public class CreateCourierTests {

    private ApiClient apiClient = new ApiClient();
    private Courier courier;
    private int courierId;

    @BeforeEach
    public void setUp() {
        courier = CourierGenerator.getRandom();
    }


    @Test
    @DisplayName("Курьера можно создать")
    @Description("Проверить успешное создание нового курьера")
    public void createCourierTest() {
        Response response = sendCreateCourierRequest(courier);
        response.then().statusCode(201).body("ok", equalTo(true));
        courierId = getCourierId(courier);

    }

    @Test
    @DisplayName("Нельзя создать двух одинаковых курьеров")
    public void createDuplicateCourierTest() {
        sendCreateCourierRequest(courier).then().statusCode(201);
        courierId = getCourierId(courier);

        Response duplicateResponse = sendCreateCourierRequest(courier);
        duplicateResponse.then().statusCode(409)
                .body("message", equalTo("Этот логин уже используется"));
    }

    @Test
    @DisplayName("Нельзя создать курьера без логина")
    public void createCourierWithoutLoginTest() {
        Courier courierWithoutLogin = new Courier("", courier.getPassword(), courier.getFirstName());
        Response response = sendCreateCourierRequest(courierWithoutLogin);
        response.then().statusCode(400)
                .body("message", equalTo("Недостаточно данных для создания учетной записи"));

    }

    @Test
    @DisplayName("Нельзя создать курьера без пароля")
    public void createCourierWithoutPasswordTest() {
        Courier courierWithoutPassword = new Courier(courier.getLogin(), "", courier.getFirstName());
        Response response = sendCreateCourierRequest(courierWithoutPassword);
        response.then().statusCode(400)
                .body("message", equalTo("Недостаточно данных для создания учетной записи"));

    }

    @Test
    @DisplayName("Можно создать курьера без имени")
    public void createCourierWithoutFirstNameTest() {
        Courier courierWithoutFirstName = new Courier(courier.getLogin(), courier.getPassword(), "");
        Response response = sendCreateCourierRequest(courierWithoutFirstName);
        response.then().statusCode(201).body("ok", equalTo(true));
        courierId = getCourierId(courier);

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

    @Step("Получить id курьера по логину и паролю")
    public int getCourierId(Courier courier) {
        return given()
                .header("Content-type", "application/json")
                .body("{\"login\":\"" + courier.getLogin() + "\", \"password\":\"" + courier.getPassword() + "\"}")
                .when()
                .post("/api/v1/courier/login")
                .then()
                .extract()
                .path("id");
    }

    @Step("Удалить курьера с id = {id}")
    public void deleteCourier(int id) {
        given()
                .header("Content-type", "application/json")
                .when()
                .delete("/api/v1/courier/" + id)
                .then()
                .statusCode(200);
    }

    @AfterEach
    public void tearDown() {
        if (courierId != 0) {
            deleteCourier(courierId);
        }
    }
}
