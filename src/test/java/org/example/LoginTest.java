package org.example;

import org.junit.AfterClass;
import org.junit.Assert;
import org.junit.BeforeClass;
import org.junit.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.concurrent.TimeUnit;

public class LoginTest {

    public static LoginPage loginPage;
    public static ProfilePage profilePage;
    public static WebDriver driver;

    @BeforeClass

        public static void setup() {


        driver = new ChromeDriver();
        loginPage = new LoginPage(driver);
        profilePage = new ProfilePage(driver);

        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(5, TimeUnit.SECONDS);

        driver.get(ConfProperties.getProperty("loginpage"));
    }

    @Test

    public void LoginTest() {


        String uniqueMail = "ivantester_" + System.currentTimeMillis() + "@example.com";
        loginPage.inputName(ConfProperties.getProperty("name"));
        loginPage.inputMail(uniqueMail);
        loginPage.clickSighBtn();

        profilePage.inputPassword(ConfProperties.getProperty("password"));
        profilePage.inputFirstName(ConfProperties.getProperty("firstName"));
        profilePage.inputLastName(ConfProperties.getProperty("lastName"));
        profilePage.inputAddress1(ConfProperties.getProperty("address1"));
        profilePage.inputState(ConfProperties.getProperty("state"));
        profilePage.inputCity(ConfProperties.getProperty("city"));
        profilePage.inputZipcode(ConfProperties.getProperty("zipcode"));
        profilePage.inputMobileNumber(ConfProperties.getProperty("mobileNumber"));
        profilePage.clickCreateAccBtn();

        String actualTitle = profilePage.getAccountCreatedText();
        Assert.assertEquals("ACCOUNT CREATED!", actualTitle);

    }

        @AfterClass
        public static void closeTest() {

            if (driver != null) {
                driver.quit();
            }
    }
}
