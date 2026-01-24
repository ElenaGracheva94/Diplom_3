package praktikum;

import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.WebDriver;
import praktikum.config.AppConfig;
import praktikum.pom.MainPage;

import static org.junit.Assert.assertTrue;

public class ConstructorTest {
    private WebDriver driver;

    @Before
    public void setUp() {
        driver = WebDriverFactory.getDriver();
        driver.get(AppConfig.BASE_URL);
        driver.manage().window().maximize();
    }

    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    @DisplayName("Переход к Соусам")
    @Description("Проверка переключения таба")
    public void checkSaucesTabTest() {
        MainPage mainPage = new MainPage(driver);
        mainPage.clickSaucesTab();
        assertTrue(mainPage.isSaucesTabActive());
    }

    @Test
    @DisplayName("Переход к Начинкам")
    @Description("Проверка переключения таба")
    public void checkFillingsTabTest() {
        MainPage mainPage = new MainPage(driver);
        mainPage.clickFillingsTab();
        assertTrue(mainPage.isFillingsTabActive());
    }

    @Test
    @DisplayName("Переход к Булкам")
    @Description("Проверка переключения таба")
    public void checkBunsTabTest() {
        MainPage mainPage = new MainPage(driver);
        mainPage.clickSaucesTab();
        mainPage.clickBunsTab();
        assertTrue(mainPage.isBunsTabActive());
    }
}