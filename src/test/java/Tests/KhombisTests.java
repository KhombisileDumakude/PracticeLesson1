package Tests;

import Utils.ReadFromFile;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.Test;

@Test
public class KhombisTests extends Base{

    public void verifyUserHomePageIsDisplayed(){
        homePage.verifyHomePageIsDisplayed();
        takeScreenshots.takeSnapShots(driver, "HomePageScreenshot");
    }

    @Test(dependsOnMethods = "verifyUserHomePageIsDisplayed")
    public void clickUserLoginButton(){
        homePage.clickLoginButton();
    }

    @Test(dependsOnMethods = "clickUserLoginButton")
    public void enterUserEmail(){
        loginPage.enterEmail(ReadFromFile.email);
    }

    @Test(dependsOnMethods = "enterUserEmail")
    public void enterUserPassword(){
        loginPage.enterPassword(ReadFromFile.password);
    }

    @Test(dependsOnMethods = "enterUserPassword")
    public void clickUserSubmitButton(){
        loginPage.clickSubmitButton();
    }


    @Test(dependsOnMethods = "clickUserSubmitButton")
    public void selectFromLearnDropDown() throws InterruptedException {
        dashboardPage.selectFromLearnDropdown("Learning Materials");
    }

    @Test(dependsOnMethods = "selectFromLearnDropDown")
    public void clickWebAutomationAdvanceButton() throws InterruptedException {
        dashboardPage.clickWebAutomationAdvanceButton();
    }


    @Test(dependsOnMethods = "clickWebAutomationAdvanceButton")
    public void verifyInventoryFormDisplayed() throws InterruptedException {
        dashboardPage.inventoryFormIsDisplayed();
    }

    @Test(dependsOnMethods = "verifyInventoryFormDisplayed")
        public void selectDeviceType() throws InterruptedException {
        dashboardPage.selectFromDeviceTypeDropDown("Phone");
    }

    @Test(dependsOnMethods = "selectDeviceType")
    public void selectPhoneBrand() throws InterruptedException {
        dashboardPage.selectFromBrandDropDown("Apple");
    }

    @Test(dependsOnMethods = "selectPhoneBrand")
    public void selectPhoneStorage() throws InterruptedException {
        dashboardPage.choosePhoneStorage();
    }

    @Test(dependsOnMethods = "selectPhoneStorage")
    public void verifyUnitPrice() throws InterruptedException {
        dashboardPage.unitPriceValue("R480");
    }


    @Test(dependsOnMethods = "verifyUnitPrice")
    public void selectPhoneColor() throws InterruptedException {
        dashboardPage.selectPhoneColor("Blue");
    }

//    @Test(dependsOnMethods = "selectPhoneColor")
////    public void increaseQuantityTest() {
////        dashboardPage.increaseQuantity(2);   // increases quantity 0 → 2
////    }


    @Test(dependsOnMethods = "selectPhoneColor")
    public void setQuantityTo2() throws InterruptedException {
        dashboardPage.setQuantity(2);  // sets directly to 2
    }

    @Test(dependsOnMethods = "setQuantityTo2")
    public void enterUserAddress() throws InterruptedException {
        dashboardPage.enterAddress("123 Test Street");
    }

    @Test(dependsOnMethods = "enterUserAddress")
    public void clickUserNextButton() throws InterruptedException {
        dashboardPage.clickNextButton();
    }


    @Test(dependsOnMethods = "clickUserNextButton")
    public void selectExpressShippingMethodTest() throws InterruptedException {
        dashboardPage.selectExpressShipping();
    }


    @Test(dependsOnMethods = "selectExpressShippingMethodTest")
    public void select1YearWarrantyTest() throws InterruptedException {
        dashboardPage.selectWarranty1Year();
    }


    @Test(dependsOnMethods = "select1YearWarrantyTest")
    public void enterDiscountCodeTest() throws InterruptedException {
        dashboardPage.enterDiscountCode("SAVE10");
    }


    @Test(dependsOnMethods = "enterDiscountCodeTest")
    public void applyDiscountTest() throws InterruptedException {
        dashboardPage.clickApplyDiscountButton();
    }


    @Test(dependsOnMethods = "applyDiscountTest")
    public void confirmPurchaseTest() throws InterruptedException {
        dashboardPage.clickConfirmPurchaseButton();
    }


    @Test(dependsOnMethods = "confirmPurchaseTest")
    public void verifyPurchaseSuccessToastAppears() throws InterruptedException {
        dashboardPage.clickConfirmPurchaseButton();  // triggers toast

        Assert.assertTrue(
                dashboardPage.isPurchaseSuccessToastVisible(),
                "Purchase success toast did NOT appear!"
        );
    }

    @Test(dependsOnMethods = "verifyPurchaseSuccessToastAppears")
    public void clickUserViewInvoiceButton() throws InterruptedException {

        dashboardPage.clickViewInvoiceButton();
}
    @Test(dependsOnMethods = "clickUserViewInvoiceButton")
    public void clickUserInvoiceButton() throws InterruptedException {

        dashboardPage.clickInvoiceButton();
    }

    @AfterClass
    public void tearDown(){
        driver.quit();
    }


}
