package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import java.time.Duration;

public class DashboardPage {

    WebDriver driver;

    @FindBy(xpath = "//*[@id=\"app-root\"]/nav/div[1]/div[2]/div[1]/button")
    WebElement learnDropdown;

    @FindBy(xpath = "//*[@id=\"tab-btn-web\"]/span[2]")
    WebElement webAutomationAdvanceButton;

    @FindBy(id = "inventory-title")
    WebElement inventoryForm;

    @FindBy(id = "deviceType")
    WebElement deviceTypeDropDown;

    @FindBy(id = "brand")
    WebElement phoneBrandDropDown;

    @FindBy(id = "storage-128GB")
    WebElement selectPhoneStorage;

    @FindBy(id = "unit-price-value")
    WebElement verifyUnitPriceValue;

    @FindBy(id = "color")
    WebElement phoneColorDropDown;


    @FindBy(id = "quantity")
    WebElement quantityInput;

    @FindBy(id = "address")
    WebElement address;

    @FindBy(id = "inventory-next-btn")
    WebElement inventoryNextButton;


    @FindBy(id = "shipping-express")
    WebElement expressShippingRadio;


    @FindBy(id = "warranty-1yr")
    WebElement warranty1YearRadio;


    @FindBy(id = "discount-code")
    WebElement discountCodeInput;

    @FindBy(id = "apply-discount-btn")
    WebElement applyDiscountButton;


    @FindBy(id = "purchase-device-btn")
    WebElement confirmPurchaseButton;


    @FindBy(id = "purchase-success-toast")
    WebElement purchaseSuccessToast;


    @FindBy(xpath = "//button[contains(@id, 'view-history-btn')]")
    WebElement viewInvoiceButton;


    @FindBy(xpath = "//*[starts-with(@id, 'view-invoice-')]")
    WebElement dynamicInvoiceButton;



    public DashboardPage(WebDriver driver){
        this.driver = driver;
    }


    // Generic method to select option by visible text
    public void selectFromLearnDropdown(String learnSelect) throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        Thread.sleep(2000);
        wait.until(ExpectedConditions.elementToBeClickable(learnDropdown));
        learnDropdown.click();
        WebElement option = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//span[text()='" + learnSelect + "']")
        ));
        option.click();
    }

    public void clickWebAutomationAdvanceButton() throws InterruptedException {
        webAutomationAdvanceButton.click();
        Thread.sleep(2000);
    }

    public void inventoryFormIsDisplayed() throws InterruptedException {
        inventoryForm.isDisplayed();
        Thread.sleep(2000);
    }

    public void selectFromDeviceTypeDropDown(String deviceTypeOption) throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        Thread.sleep(2000);
        wait.until(ExpectedConditions.elementToBeClickable(deviceTypeDropDown));
        deviceTypeDropDown.click();
        Select select = new Select(deviceTypeDropDown);
        // Select by VISIBLE TEXT ("Phone")
        select.selectByVisibleText(deviceTypeOption);
    }

    public void selectFromBrandDropDown(String brandOption) throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        Thread.sleep(2000);
        wait.until(ExpectedConditions.visibilityOf(phoneBrandDropDown));
        Select select = new Select(phoneBrandDropDown);
        // Select by VISIBLE TEXT ("Apple")
        select.selectByVisibleText(brandOption);
    }

    public void choosePhoneStorage() throws InterruptedException {
        selectPhoneStorage.click();
        Thread.sleep(2000);
    }

    public void unitPriceValue(String price) throws InterruptedException {
        verifyUnitPriceValue.isDisplayed();
        Thread.sleep(2000);
    }


    public  void selectPhoneColor(String colourOption) throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        Thread.sleep(2000);
        wait.until(ExpectedConditions.visibilityOf(phoneColorDropDown));
        Select select = new Select(phoneColorDropDown);
        select.selectByVisibleText(colourOption);

    }

    // Directly set quantity
    public void setQuantity(int value) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        wait.until(ExpectedConditions.visibilityOf(quantityInput));
        quantityInput.clear();
        quantityInput.sendKeys(String.valueOf(value));
    }

    public void enterAddress(String enterAddress){
        address.sendKeys(enterAddress);
    }


    public void clickNextButton(){
        inventoryNextButton.click();
    }

    public void selectExpressShipping() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        wait.until(ExpectedConditions.elementToBeClickable(expressShippingRadio));
        expressShippingRadio.click();
    }


    public void selectWarranty1Year() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        // Wait until the radio button is clickable
        wait.until(ExpectedConditions.elementToBeClickable(warranty1YearRadio));
        warranty1YearRadio.click();
    }

    public void enterDiscountCode(String code) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        wait.until(ExpectedConditions.visibilityOf(discountCodeInput));
        discountCodeInput.clear(); // clear input first
        discountCodeInput.sendKeys(code); // enter discount code
    }

    public void clickApplyDiscountButton() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        wait.until(ExpectedConditions.elementToBeClickable(applyDiscountButton));
        applyDiscountButton.click();
    }

    public void clickConfirmPurchaseButton() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        wait.until(ExpectedConditions.elementToBeClickable(confirmPurchaseButton));
        confirmPurchaseButton.click();
    }


    public boolean isPurchaseSuccessToastVisible() {
        //explicit wait
        //new WeDriverWait(driver, Duration.ofSeconds(20)).until(visibilityOF(element));
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        wait.until(ExpectedConditions.visibilityOf(purchaseSuccessToast));
        return purchaseSuccessToast.isDisplayed();
    }

    public void clickViewInvoiceButton() throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        Thread.sleep(5000);
        wait.until(ExpectedConditions.elementToBeClickable(viewInvoiceButton));
        viewInvoiceButton.click();
    }

    public void clickInvoiceButton() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(dynamicInvoiceButton));
        dynamicInvoiceButton.click();
    }

}
