package org.example;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {

    public WebDriver driver;

    public LoginPage(WebDriver driver) {
        PageFactory.initElements(driver, this);
        this.driver = driver; }

    @FindBy(xpath = "//*[@data-qa='signup-name']")
    private WebElement fieldName;

    @FindBy(xpath = "//*[@data-qa='signup-email']")
    private WebElement fieldMail;

    @FindBy(xpath = "//*[@data-qa='signup-button']")
    private WebElement sighBtn;



    public void inputName(String name) {
        fieldName.sendKeys(name);
    }

    public void inputMail(String mail) {
        fieldMail.sendKeys(mail);
    }

    public void clickSighBtn () {
        sighBtn.click();
    }







}

