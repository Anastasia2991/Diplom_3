import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import pajeobjects.LoginPage;
import pajeobjects.MainPage;
import pajeobjects.RegistrationPage;
import pajeobjects.ResetPasswordPage;

import static com.codeborne.selenide.Selenide.open;

import static com.codeborne.selenide.Selenide.closeWebDriver;
import static test_data.TestData.*;

@DisplayName("Тесты для страницы Логина")
public class TestLoginPage {
    RegistrationPage registrationPage;
    LoginPage loginPage;
    MainPage mainPage;
    ResetPasswordPage resetPasswordPage;

    @Before
    public void setupLogin(){
        DriverSetup.getDriver(BROWSERNAME);
        mainPage = new MainPage();
        loginPage = new LoginPage();
        registrationPage = new RegistrationPage();
        resetPasswordPage = new ResetPasswordPage();
    }

    @After
    @DisplayName("Закрываем драйвер для следующих тестов")
    public void exit(){
        closeWebDriver();
    }

    @Test
    @DisplayName("Залогиниться через кнопку Войти в аккаунт")
    @Description("Залогиниться через кнопку Войти в аккаунт на главной странице")
    public void loginWithMainPagePositiveTest(){
        open(MAIN);
        mainPage.pressButtonLogin()
                .enterEmail(EMAIL)
                .enterPassword(PASSWORD)
                .clickButtonLogin()

                .checkEnabledButtonMakeOrder();
    }

    @Test
    @DisplayName("Залогиниться через кнопку Личный кабинет")
    @Description("Нажатие кнопки Личный кабинет на главной странице и логин на форме")
    public void loginWithMainPageButtonPersonAccountPositiveTest(){
        open(MAIN);
        mainPage.pressButtonPersonalAccount()
                .enterEmail(EMAIL)
                .enterPassword(PASSWORD)
                .clickButtonLogin()

                .checkEnabledButtonMakeOrder();
    }

    @Test
    @DisplayName("Залогиниться с формы регистрации")
    @Description("Залогиниться через кнопку Войти в аккаунт на странице восстановления пароля")
    public void loginWitRegistrationPagePositiveTest(){
        open(REGISTER);
        registrationPage.clickButtonLogin()
                .enterEmail(EMAIL)
                .enterPassword(PASSWORD)
                .clickButtonLogin()

                .checkEnabledButtonMakeOrder();
    }

    @Test
    @DisplayName("Залогиниться с формы восстановления пароля ")
    @Description("Залогиниться через кнопку Войти в аккаунт на странице восстановления пароля")
    public void loginWithForgotPagePositiveTest(){
        open(FORGOT);
        resetPasswordPage.pressButtonLogin()
                .enterEmail(EMAIL)
                .enterPassword(PASSWORD)
                .clickButtonLogin()

                .checkEnabledButtonMakeOrder();
    }
}