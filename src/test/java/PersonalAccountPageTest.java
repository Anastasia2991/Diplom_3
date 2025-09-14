import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import static com.codeborne.selenide.Selenide.closeWebDriver;
import static com.codeborne.selenide.Selenide.open;
import static test_data.TestData.*;
import pajeobjects.MainPage;

@DisplayName("Тесты для страницы личного кабинета")
public class PersonalAccountPageTest {
    MainPage mainPage;


    @Before
    @DisplayName("Залогиниться под учетной записью")
    public void setupAccount(){
        DriverSetup.getDriver(BROWSERNAME);
        mainPage = new MainPage();
        open(MAIN);
        mainPage.pressButtonLogin()
                .enterEmail(EMAIL)
                .enterPassword(PASSWORD)
                .clickButtonLogin();
    }

    @After
    @DisplayName("Закрываю драйвер для следующих тестов")
    public void exitAccount(){
        closeWebDriver();
    }


    @Test
    @DisplayName("Открытие личного кабинета")
    @Description("Проверка открытия личного кабинета и доступности кнопки Выхода")
    public void openPersonalAccountPositiveTest(){
        mainPage.clickButtonPersonalAccountWithAuth()

                .checkButtonExitEnabled();
    }

    @Test
    @DisplayName("Переход на главную по кнопке Конструктор")
    @Description("Проверка переход на главную страницу после нажатия на кнопку Конструктор")
    public void openMainPagePressConstructorPositiveTest(){
        mainPage.clickButtonPersonalAccountWithAuth()
                .clickButtonConstructor()
                .checkLogoVisible();
    }

    @Test
    @DisplayName("Переход на главную по нажатию на лого")
    @Description("Проверка перехода на главную страницу после нажатия на кнопку логотипа")
    public void openMainPagePressLogoPositiveTest(){
        mainPage.clickButtonPersonalAccountWithAuth()
                .clickLogo()
                .checkLogoVisible();
    }

    @Test
    @DisplayName("Выход из аккаунта")
    @Description("Проверка перехода на страницу Логина после нажатия на кнопку Выхода")
    public void openLoginPagePressButtonExitPositiveTest(){
        mainPage.clickButtonPersonalAccountWithAuth()
                .clickButtonExit()
                .checkVisibleButtonLogin();
    }
}