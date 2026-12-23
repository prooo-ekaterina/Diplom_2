package order.tests;

import base.tests.BaseApiTest;
import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import model.OrderModel;
import org.junit.Test;

import java.util.ArrayList;
import java.util.Arrays;

import static data.OrderData.INVALID_HASH_ONE;
import static data.OrderData.INVALID_HASH_TWO;
import static org.apache.http.HttpStatus.*;
import static org.hamcrest.CoreMatchers.*;
import static steps.OrderSteps.*;

public class OrderTest extends BaseApiTest {

    @Test
    @DisplayName("Успешное создание заказа с авторизацией пользователя")
    @Description("Заказ успешно создается при авторизации пользователя; код ответа: 200")
    public void createOrderWithAuthorizedUserSuccessTest() {
        OrderModel order = new OrderModel(getTwoRandomIngredients());
        createOrder(order, accessToken)
                .then()
                .log().all()
                .statusCode(SC_OK)
                .body("success", equalTo(true))
                .body("order.number", notNullValue());
    }

    @Test
    @DisplayName("Ошибка при создании заказа без авторизации пользователя")
    @Description("Заказ не создается при отсутствии авторизации пользователя; код ответа: 401")
    public void createOrderWithoutAuthorizedUserFailureTest() {
        OrderModel order = new OrderModel(getTwoRandomIngredients());
        createOrder(order, accessToken)
                .then()
                .log().all()
                .statusCode(SC_UNAUTHORIZED)
                .body("success", equalTo(false))
                .body("order.number", nullValue());
    }


    @Test
    @DisplayName("Успешное создание заказа при выборе ингредиентов")
    @Description("Заказ успешно создается при выборе ингредиентов; код ответа: 200")
    public void createOrderWithIngredientsSuccessTest() {
        OrderModel order = new OrderModel(getTwoRandomIngredients());
        createOrder(order, accessToken)
                .then()
                .log().all()
                .statusCode(SC_OK)
                .body("success", equalTo(true))
                .body("name", notNullValue());
    }


    @Test
    @DisplayName("Ошибка при создании заказа без ингредиентов")
    @Description("Заказ не создается при отсутствии выбора ингредиентов; код ответа: 400")
    public void createOrderWithoutIngredientsFailureTest() {
        OrderModel order = new OrderModel(new ArrayList<>());
        createOrder(order, accessToken)
                .then()
                .log().all()
                .statusCode(SC_BAD_REQUEST)
                .body("success", equalTo(false))
                .body("message", equalTo("Ingredient ids must be provided"));
    }

    @Test
    @DisplayName("Ошибка при создании заказа с неверным хешем ингредиентов")
    @Description("Заказ не создается при передаче неверных хешей ингредиентов; код ответа: 400")
    public void createOrderWithInvalidHashFailureTest() {
        OrderModel order = new OrderModel(Arrays.asList(INVALID_HASH_ONE, INVALID_HASH_TWO));
        createOrder(order, accessToken)
                .then()
                .log().all()
                .statusCode(SC_BAD_REQUEST)
                .body("success", equalTo(false));
    }
}
