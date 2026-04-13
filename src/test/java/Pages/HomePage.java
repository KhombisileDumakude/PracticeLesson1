package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage {

        WebDriver driver;

        @FindBy (xpath = "//*[@id=\"overview-hero\"]/h1")
        WebElement HomePageIsDisplayed;

        @FindBy (xpath = "//*[@id=\"app-root\"]/nav/div[1]/div[3]/button/span[2]")
        WebElement loginButton;

        public HomePage (WebDriver driver){
            this.driver = driver;
        }

        public void verifyHomePageIsDisplayed(){
            HomePageIsDisplayed.isDisplayed();
        }

        public void clickLoginButton(){
            loginButton.click();
        }
    }

