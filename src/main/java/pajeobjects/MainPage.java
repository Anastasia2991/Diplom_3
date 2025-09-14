package pajeobjects;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Condition.enabled;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selectors.byLinkText;
import static com.codeborne.selenide.Selectors.byXpath;
import static com.codeborne.selenide.Selenide.$;

public class MainPage {

    SelenideElement buttonLogin = $(byXpath("//*[.='Войти в аккаунт']"));
    SelenideElement buttonMakeOrder = $(byXpath("//*[.='Оформить заказ']"));
    SelenideElement buttonPersonalAccount = $(byLinkText("Личный Кабинет"));
    SelenideElement textTitle = $(byXpath("//h1"));
    SelenideElement bunsTitle = $(byXpath("//h2[.='Булки']"));
    SelenideElement saucesTitle = $(byXpath("//h2[.='Соусы']"));
    SelenideElement fillingsTitle = $(byXpath("//h2[.='Начинки']"));
    SelenideElement bunsTab = $(byXpath(".//div/span[text()='Булки']"));
    SelenideElement saucesTab = $(byXpath(".//div/span[text()='Соусы']"));
    SelenideElement fillingsTab = $(byXpath(".//div/span[text()='Начинки']"));
    SelenideElement activeTab = $(".tab_tab_type_current__2BEPc");

    @Step("Нажитие кнопки Войти в аккаунт на главной странице")
    public LoginPage pressButtonLogin(){
        buttonLogin.click();
        return new LoginPage();
    }

    @Step("Нажитие кнопки Личный кабинет")
    public LoginPage pressButtonPersonalAccount(){
        buttonPersonalAccount.click();
        return new LoginPage();
    }

    @Step("Проверка,что кнопка Оформить заказ доступна")
    public void checkEnabledButtonMakeOrder(){
        buttonMakeOrder.shouldBe(enabled);
    }

    @Step("Нажитие кнопки Личный кабинет на главной странице")
    public PersonalAccountPage clickButtonPersonalAccountWithAuth(){
        buttonPersonalAccount.click();
        return new PersonalAccountPage();
    }

    @Step("Проверка,что видно заголовок Соберите бургер")
    public void checkLogoVisible(){
        textTitle.shouldBe(visible);
    }

    @Step("Выбор раздела Булки")
    public MainPage chooseBunsTab(){
        boolean isTrue = activeTab.isDisplayed();
        if(isTrue) {

        } else {
            bunsTab.click();}

        return this;
    }

    @Step("Выбор раздела Coусы")
    public MainPage chooseSaucesTab(){
        saucesTab.click();
        return this;
    }

    @Step("Выбор раздеа Начинки")
    public MainPage chooseFillingsTab(){
        fillingsTab.click();
        return this;
    }

    @Step("Проверка видимости заголовка Булки")
    public void checkBunsTitle(){
        bunsTitle.shouldBe(visible);
    }

    @Step("Проверка видимости заголовка Соусы")
    public void checkSaucesTitle(){
        saucesTitle.shouldBe(visible);
    }

    @Step("Проверка видимости заголовка Начинки")
    public void checkFillingsTitle(){
        fillingsTitle.shouldBe(visible);
    }
}
