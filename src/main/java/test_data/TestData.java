package test_data;

import org.apache.commons.lang3.RandomStringUtils;

public class TestData {

    public static final String BROWSERNAME = "yandex";
    public static final String MAIN = "https://stellarburgers.nomoreparties.site";
    public  static final String REGISTER = "https://stellarburgers.nomoreparties.site/register";
    public static final String FORGOT = "https://stellarburgers.nomoreparties.site/forgot-password";
    public static final String NAME = "Анастасия";
    public static final String EMAIL ="nadishka@yandex.ru";
    public static final String  PASSWORD = "1qaz2wsx";

    public static String randomEmail = RandomStringUtils.randomAlphanumeric(10)+"@yandex.ru";
    public static String randomCorrectPassword = RandomStringUtils.randomAlphanumeric(10);
    public static String randomIncorrectPassword = RandomStringUtils.randomAlphanumeric(3);
}
