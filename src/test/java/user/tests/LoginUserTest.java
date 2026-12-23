package user.tests;

import base.tests.BaseApiTest;
import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import io.restassured.response.Response;
import model.UserModel;
import org.junit.Before;
import org.junit.Test;

import static data.UserData.*;
import static org.hamcrest.CoreMatchers.equalTo;
import static org.hamcrest.CoreMatchers.notNullValue;
import static steps.UserSteps.createUser;
import static org.apache.http.HttpStatus.*;
import static steps.UserSteps.loginUser;

public class LoginUserTest extends BaseApiTest {

    private UserModel user;


    @Before
    public void setUpUser() {
        user = new UserModel(NAME, EMAIL, PASSWORD);
        accessToken = createUser(user)
                .then()
                .log().all()
                .statusCode(SC_OK)
                .body("success", equalTo(true))
                .extract()
                .path("accessToken");
    }

    @Test
    @DisplayName("Успешная авторизация пользователя в системе")
    @Description("Пользователь может авторизоваться в системе; код статуса: 200")
    public void loginUserSuccessTest() {
        Response loginResponse = loginUser(user);
        accessToken = loginResponse.path("accessToken");
        loginResponse
                .then()
                .log().all()
                .statusCode(SC_OK)
                .body("success", equalTo(true))
                .body("accessToken", notNullValue());
    }

    @Test
    @DisplayName("Ошибка при попытке авторизации пользователя без email")
    @Description("Пользователь не может авторизоваться в системе с пустым полем Email; код статуса: 401 Unauthorized")
    public void loginUserWithoutEmailFailureTest() {
        UserModel userWithoutEmail = new UserModel(null, PASSWORD);
        loginUser(userWithoutEmail)
                .then()
                .log().all()
                .statusCode(SC_UNAUTHORIZED)
                .body("success", equalTo(false));
    }

    @Test
    @DisplayName("Ошибка при попытке авторизации пользователя без пароля")
    @Description("Пользователь не может авторизоваться в системе с пустым полем Пароль; код статуса: 401 Unauthorized")
    public void loginUserWithoutPasswordFailureTest() {
        UserModel userWithoutPassword = new UserModel(EMAIL, null);
        loginUser(userWithoutPassword)
                .then()
                .log().all()
                .statusCode(SC_UNAUTHORIZED)
                .body("success", equalTo(false))
                .body("message", equalTo("email or password are incorrect"));
    }

}
