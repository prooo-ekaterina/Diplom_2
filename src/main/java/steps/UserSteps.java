package steps;

import io.qameta.allure.Step;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import model.UserModel;

import static data.UserData.*;
import static io.restassured.RestAssured.given;

public class UserSteps {

    @Step("Создание пользователя")
    public static Response createUser(UserModel user) {
        return given()
                .log().all()
                .contentType(ContentType.JSON)
                .body(user)
                .when()
                .post(USER_PATH_CREATE)
                .then()
                .extract()
                .response();
}

@Step("Авторизация пользователя в системе")
    public static Response loginUser(UserModel user) {
    return given()
            .log().all()
            .contentType(ContentType.JSON)
            .body(user)
            .when()
            .post(USER_PATH_LOGIN)
            .then()
            .extract()
            .response();
}

@Step("Удаление пользователя по токену")
    public static Response deleteUser(String accessToken) {
        return given()
                .log().all()
                .header("Authorization", accessToken)
                .when()
                .delete(USER_PATH_DELETE)
                .then()
                .extract().response();
}
}



