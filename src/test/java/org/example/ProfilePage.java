package org.example;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ProfilePage {

    public WebDriver driver;

    public ProfilePage(WebDriver driver) {
        PageFactory.initElements(driver, this);
        this.driver = driver;
    }

    @FindBy(xpath = "//*[contains(@id, 'password')]")
    private WebElement fieldPassword;

    @FindBy(xpath = "//*[contains(@id, 'first_name')]")
    private WebElement fieldFirstName;

    @FindBy(xpath = "//*[contains(@id, 'last_name')]")
    private WebElement fieldLastName;

    @FindBy(xpath = "//*[contains(@id, 'address1')]")
    private WebElement fieldAddress1;

    @FindBy(xpath = "//*[contains(@id, 'state')]")
    private WebElement fieldState;

    @FindBy(xpath = "//*[contains(@id, 'city')]")
    private WebElement fieldCity;

    @FindBy(xpath = "//*[contains(@id, 'zipcode')]")
    private WebElement fieldZipcode;

    @FindBy(xpath = "//*[contains(@id, 'mobile_number')]")
    private WebElement fieldMobileNumber;

    @FindBy (xpath = "//*[@data-qa='create-account']")
    private WebElement createAccBtn;

    @FindBy(xpath = "//*[@data-qa='account-created']")
    private WebElement accountCreatedTitle;


    public void inputPassword(String password) {
        fieldPassword.sendKeys(password);
    }

    public void inputFirstName(String first_name) {
        fieldFirstName.sendKeys(first_name);
    }

    public void inputLastName(String last_name) {
        fieldLastName.sendKeys(last_name);
    }

    public void inputAddress1(String address1) {
        fieldAddress1.sendKeys(address1);
    }

    public void inputState(String state) {
        fieldState.sendKeys(state);
    }

    public void inputCity(String city) {
        fieldCity.sendKeys(city);
    }

    public void inputZipcode(String zipcode) {
        fieldZipcode.sendKeys(zipcode);
    }

    public void inputMobileNumber(String mobile_number) {
        fieldMobileNumber.sendKeys(mobile_number);
    }

    public void clickCreateAccBtn() {
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", createAccBtn);
        createAccBtn.click();
    }

    public String getAccountCreatedText() {
        return accountCreatedTitle.getText();
    }

}
