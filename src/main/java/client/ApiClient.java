package client;

import io.restassured.RestAssured;

public class ApiClient {

    public ApiClient() {
        RestAssured.baseURI = "https://qa-scooter.praktikum-services.ru";
    }
}
