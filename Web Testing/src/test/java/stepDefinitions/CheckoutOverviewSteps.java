package stepDefinitions;

import Utilities.DriverManager;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import org.junit.jupiter.api.Assertions;
import pages.CheckoutOverviewPage;

public class CheckoutOverviewSteps {
    CheckoutOverviewPage checkoutOverviewPage = new CheckoutOverviewPage(DriverManager.getDriver());

    @And("I click on the finish button")
    public void clickOnFinish(){
        checkoutOverviewPage.clickOnFinishButton();
    }

    @Then("Checkout:Overview shouldn't be displayed")
    public void checkoutOverviewShouldNotBeDisplayed() {
        Assertions.assertFalse(checkoutOverviewPage.isDisplayed());
    }

    @Then("I verify {string} is displayed")
    public void isProductDisplayed(String product) {
        Assertions.assertTrue(checkoutOverviewPage.verifyProductDisplayed(product));
    }
}
