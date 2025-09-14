import io.qameta.allure.Description;
import io.qameta.allure.Step;
import io.qameta.allure.junit4.DisplayName;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import pajeobjects.LoginPage;
import pajeobjects.RegistrationPage;
import test_data.TestData;

import static com.codeborne.selenide.Selenide.closeWebDriver;
import static com.codeborne.selenide.Selenide.open;
import static test_data.TestData.*;


@DisplayName("Тесты на страницу регистрации")
    public class RegistrationPageTest {
        RegistrationPage registrationPage;
        LoginPage loginPage;

        @Before
        @Step ("Открыть ссылку на странице регистрации")
        public void setupRegistrationPage(){
            DriverSetup.getDriver(BROWSERNAME);
            registrationPage = new RegistrationPage();
            loginPage = new LoginPage();
            open(REGISTER);
        }

        @After
        @DisplayName("Закрыть драйвер для следующих тестов")
        public void closeDriver(){
            closeWebDriver();
        }

        @Test
        @DisplayName("Регистрация пользователя с корректными данными")
        @Description("Ввод случайных данных почты и пароля с корректной длинной полей")
        public void registrationUserPositiveTest(){
            registrationPage.enterName(NAME)
                    .enterEmail(TestData.randomEmail)
                    .enterPassword(TestData.randomCorrectPassword)
                    .pressButtonRegistration();

            loginPage.checkVisibleButtonLogin();
        }

        @Test
        @DisplayName("Регистрация пользователя с некорректным паролем")
        @Description("Ввод случайных данных почты и пароля с корректной длинной полей")
        public void registrationUserNegativeTest(){
            registrationPage.enterName(NAME)
                    .enterEmail(TestData.randomEmail)
                    .enterPassword(TestData.randomIncorrectPassword)
                    .pressButtonRegistration()

                    .checkErrorMessage();
        }
}