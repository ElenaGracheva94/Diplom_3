package praktikum.pom;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class RegisterPage {
    private final WebDriver driver;
    private final By nameField = By.xpath(".//label[text()='Имя']/following-sibling::input");
    private final By emailField = By.xpath(".//label[text()='Email']/following-sibling::input");
    private final By passField = By.xpath(".//label[text()='Пароль']/following-sibling::input");
    private final By regButton = By.xpath(".//button[text()='Зарегистрироваться']");
    private final By loginLink = By.xpath(".//a[text()='Войти']");
    private final By errorText = By.xpath(".//p[text()='Некорректный пароль']");

    public RegisterPage(WebDriver driver) {
        this.driver = driver;
    }

    @Step("Регистрация")
    public void register(String name, String email, String password) {
        driver.findElement(nameField).sendKeys(name);
        driver.findElement(emailField).sendKeys(email);
        driver.findElement(passField).sendKeys(password);
        driver.findElement(regButton).click();
    }

    @Step("Клик на Войти")
    public void clickLoginLink() {
        driver.findElement(loginLink).click();
    }

    @Step("Проверка ошибки пароля")
    public boolean isPasswordErrorDisplayed() {
        return driver.findElement(errorText).isDisplayed();
    }
}