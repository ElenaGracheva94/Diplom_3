package praktikum;

import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import io.restassured.response.Response;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.WebDriver;
import praktikum.client.UserClient;
import praktikum.config.AppConfig;
import praktikum.model.User;
import praktikum.pom.*;
import praktikum.util.UserGenerator;

import static org.apache.http.HttpStatus.SC_OK;
import static org.junit.Assert.assertTrue;

public class LoginTest {
    private WebDriver driver;
    private User user;
    private String token;
    private UserClient userClient;

    @Before
    public void setUp() {
        driver = WebDriverFactory.getDriver();
        userClient = new UserClient();
        user = UserGenerator.getRandomUser();
        Response response = userClient.create(user);
        if (response.statusCode() == SC_OK) token = response.path("accessToken");

        driver.get(AppConfig.BASE_URL);
    }

    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
        if (token != null) {
            userClient.delete(token);
        }
    }

    @Test
    @DisplayName("Вход через главную")
    @Description("Кнопка Войти в аккаунт")
    public void loginFromMainPageTest() {
        MainPage mainPage = new MainPage(driver);
        mainPage.clickLoginButton();
        new LoginPage(driver).login(user.getEmail(), user.getPassword());
        assertTrue(mainPage.isOrderButtonVisible());
    }

    @Test
    @DisplayName("Вход через ЛК")
    @Description("Кнопка Личный кабинет")
    public void loginFromPersonalCabinetTest() {
        MainPage mainPage = new MainPage(driver);
        mainPage.clickPersonalCabinet();
        new LoginPage(driver).login(user.getEmail(), user.getPassword());
        assertTrue(mainPage.isOrderButtonVisible());
    }

    @Test
    @DisplayName("Вход через форму регистрации")
    @Description("Ссылка Войти")
    public void loginFromRegistrationPageTest() {
        driver.get(AppConfig.BASE_URL + "/register");
        new RegisterPage(driver).clickLoginLink();
        new LoginPage(driver).login(user.getEmail(), user.getPassword());
        assertTrue(new MainPage(driver).isOrderButtonVisible());
    }

    @Test
    @DisplayName("Вход через восстановление пароля")
    @Description("Ссылка Войти")
    public void loginFromForgotPasswordPageTest() {
        driver.get(AppConfig.BASE_URL + "/forgot-password");
        new ForgotPasswordPage(driver).clickLoginLink();
        new LoginPage(driver).login(user.getEmail(), user.getPassword());
        assertTrue(new MainPage(driver).isOrderButtonVisible());
    }
}