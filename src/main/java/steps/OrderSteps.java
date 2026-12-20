package steps;

import io.qameta.allure.Step;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import model.OrderModel;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static data.OrderData.*;
import static io.restassured.RestAssured.given;
import static org.apache.http.HttpStatus.SC_OK;

public class OrderSteps {

    public static String accessToken;

    @Step("Создание зказа")
    public static Response createOrder(OrderModel order, String accessToken) {
        return given()
                .log().all()
                .contentType(ContentType.JSON)
                .body(order)
                .when()
                .post(ORDER_PATH)
                .then()
                .extract()
                .response();
    }

    @Step("Получение списка заказов")
    public static Response getOrderList() {
        return given()
                .log().all()
                .when()
                .get(GET_ORDERS_PATH)
                .then()
                .extract()
                .response();
    }

    @Step("Получение данных об ингредиентах")
    public static Response getIngredients() {
        return given()
                .log().all()
                .when()
                .get(GET_INGREDIENTS_PATH)
                .then()
                .extract()
                .response();
    }

    @Step("Получение двух случайных ингредиентов")
    public static List<String> getTwoRandomIngredients() {
        List<String> ids = new ArrayList<>(
                getIngredients()
                        .then()
                        .statusCode(SC_OK)
                        .extract()
                        .path("data._id"));
        Collections.shuffle(ids);
        return ids.subList(0, 2);
    }

}
