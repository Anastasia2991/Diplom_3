import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import pajeobjects.MainPage;

import static com.codeborne.selenide.Selenide.open;
import static com.codeborne.selenide.WebDriverRunner.closeWebDriver;
import static test_data.TestData.BROWSERNAME;
import static test_data.TestData.MAIN;

@DisplayName("Тесты главной страницы")
public class MainPageTest {
    MainPage mainPage;

    @Before
    @DisplayName("Открыть главную страницу без авторизации")
    public void setupMainPage() {
        DriverSetup.getDriver(BROWSERNAME);
        mainPage = new MainPage();

        open(MAIN);

    }

    @After
    @DisplayName("Закрыть драйвер для следующих тестов")
    public void exitMainPage() {
        closeWebDriver();
    }

    @Test
    @DisplayName("Раздел Булки")
    @Description("Выбрать раздел Булки и проверить заголовок")
    public void chooseBunsTabTest(){

        mainPage.chooseBunsTab()
                .checkBunsTitle();
    }

    @Test
    @DisplayName("Раздел Начинки")
    @Description("Выбрать раздел Булки и проверить заголовок")
    public void chooseFillingsTabTest(){
        mainPage.chooseFillingsTab()
                .checkFillingsTitle();
    }

    @Test
    @DisplayName("Раздел Соусы")
    @Description("Выбрать раздел Соусы и проверить заголовок")
    public void chooseSaucesTabTest(){
        mainPage.chooseSaucesTab()
                .checkSaucesTitle();
    }
}