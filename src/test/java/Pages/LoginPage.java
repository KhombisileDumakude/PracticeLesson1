package Pages;

import Utils.ReadFromFile;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.testng.annotations.Test;

public class LoginPage {

    WebDriver driver;

    @FindBy(id = "login-email")
    WebElement emailField;

    @FindBy(id = "login-password")
    WebElement passwordField;

    @FindBy(id = "login-submit")
    WebElement submitButton;

    @FindBy(xpath = "//*[@id=\"app-main-content\"]/section/div[3]/div[1]/div[1]/h3")
    WebElement verifyLoginPageIsDisplayed;


    public LoginPage (WebDriver driver){
        this.driver = driver;
    }

    public void enterEmail(String email){
        emailField.sendKeys(email);
    }

    public void enterPassword(String password){
        passwordField.sendKeys(password);
    }

    public void clickSubmitButton(){
        submitButton.click();
    }

    public void verifyLoginPageIsDisplayed(){
        verifyLoginPageIsDisplayed.isDisplayed();
    }


}
