package praktikum.client;

import io.qameta.allure.Step;
import io.restassured.response.Response;
import praktikum.model.User;
import static io.restassured.RestAssured.given;

public class UserClient extends RestClient {
    private static final String REGISTER_PATH = "/api/auth/register";
    private static final String LOGIN_PATH = "/api/auth/login";
    private static final String USER_PATH = "/api/auth/user";

    @Step("API: Создание пользователя")
    public Response create(User user) {
        return given().spec(getBaseSpec()).body(user).when().post(REGISTER_PATH);
    }

    @Step("API: Логин")
    public Response login(User user) {
        return given().spec(getBaseSpec()).body(user).when().post(LOGIN_PATH);
    }

    @Step("API: Удаление пользователя")
    public Response delete(String accessToken) {
        return given().spec(getBaseSpec()).header("Authorization", accessToken).when().delete(USER_PATH);
    }
}