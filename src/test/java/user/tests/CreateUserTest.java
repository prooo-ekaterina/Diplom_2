package user.tests;

import base.tests.BaseApiTest;
import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import model.UserModel;
import org.junit.Test;

import static data.UserData.*;
import static org.hamcrest.CoreMatchers.equalTo;
import static steps.UserSteps.createUser;
import static org.apache.http.HttpStatus.*;

public class CreateUserTest extends BaseApiTest {

    @Test
    @DisplayName("Успешное создание уникального пользователя")
    @Description("Пользователь успешно создан при передаче в ручку всех обязательных полей; успешный запрос возвращает 'success': 'true', код ответа: 200")
    public void createUserSuccessTest() {
        UserModel user = new UserModel(NAME, EMAIL, PASSWORD);
        accessToken = createUser(user)
                .then()
                .log().all()
                .statusCode(SC_OK)
                .body("success", equalTo(true))
                .body("user.email", equalTo(user.getEmail()))
                .body("user.name", equalTo(user.getName()))
                .extract()
                .path("accessToken");
    }

    @Test
    @DisplayName("Ошибка при создании уже зарегистрированного пользователя")
    @Description("При повторной регистрации с уже существующим email возвращается 'message': 'User already exists', код ответа: 403")
    public void createDoubleUserFailureTest() {
        UserModel user = new UserModel(NAME, EMAIL, PASSWORD);

        accessToken = createUser(user)
                .then()
                .log().all()
                .statusCode(SC_OK)
                .extract()
                .path("accessToken");
        createUser(user)
                .then()
                .log().all()
                .statusCode(SC_FORBIDDEN)
                .body("success", equalTo(false))
                .body("message", equalTo("User already exists"));
    }

    @Test
    @DisplayName("Ошибка при регистрации без имени")
    @Description("При регистрации без поля name возвращается ошибка, код ответа: 403")
    public void createUserWithoutNameFailureTest() {
        UserModel userWithoutName = new UserModel(null, EMAIL, PASSWORD);
        createUser(userWithoutName)
                .then()
                .log().all()
                .statusCode(SC_FORBIDDEN)
                .body("success", equalTo(false))
                .body("message", equalTo("Email, password and name are required fields"));
    }

    @Test
    @DisplayName("Ошибка при регистрации без email")
    @Description("При регистрации без поля email возвращается ошибка, код ответа: 403")
    public void createUserWithoutEmailFailureTest() {
        UserModel userWithoutPassword = new UserModel(NAME, null, PASSWORD);
        createUser(userWithoutPassword)
                .then()
                .log().all()
                .statusCode(SC_FORBIDDEN)
                .body("success", equalTo(false))
                .body("message", equalTo("Email, password and name are required fields"));
    }

    @Test
    @DisplayName("Ошибка при регистрации без пароля")
    @Description("При регистрации без поля password возвращается ошибка, код ответа: 403")
    public void createUserWithoutPasswordFailureTest() {
        UserModel userWithoutPassword = new UserModel(NAME, EMAIL, null);
        createUser(userWithoutPassword)
                .then()
                .log().all()
                .statusCode(SC_FORBIDDEN)
                .body("success", equalTo(false))
                .body("message", equalTo("Email, password and name are required fields"));
    }


}

