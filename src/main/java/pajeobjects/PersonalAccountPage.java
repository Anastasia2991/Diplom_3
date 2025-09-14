package pajeobjects;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Condition.enabled;
import static com.codeborne.selenide.Selectors.byLinkText;
import static com.codeborne.selenide.Selectors.byXpath;
import static com.codeborne.selenide.Selenide.$;

public class PersonalAccountPage {

    SelenideElement buttonExit = $(byXpath(".//button[text()='Выход']"));
    SelenideElement buttonConstructor = $(byLinkText("Конструктор"));
    SelenideElement logo = $(".AppHeader_header__logo__2D0X2");

    @Step("Проверка на доступность кнопки Выход в личном кабинете")
    public void checkButtonExitEnabled(){
        buttonExit.shouldBe(enabled);
    }

    @Step("Нажатие на кнопку Выход")
    public LoginPage clickButtonExit(){
        buttonExit.click();
        return new LoginPage();
    }

    @Step("Нажатие на кнопку Конструктор из Личного кабинета")
    public MainPage clickButtonConstructor() {
        buttonConstructor.click();
        return new MainPage();
    }

    @Step("Нажатие на Лого из Личного кабинета")
    public MainPage clickLogo() {
        logo.click();
        return new MainPage();
    }
}
