package stepDefinitions;

import Utilities.DriverManager;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import org.junit.Assert;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import pages.CheckoutCompletePage;

public class CheckoutCompleteSteps {
    CheckoutCompletePage checkoutCompletePage = new CheckoutCompletePage(DriverManager.getDriver());


    @Then("A message that says {string} should be displayed")
    public void verifyCompleteMessage(String message){
        Assert.assertTrue(checkoutCompletePage.verifyCompleteMessage(message));
    }

    @And("I click on the Back To Products Button")
    public void iClickOnTheBackHomeButton()  {
        checkoutCompletePage.clickBackToHome();
    }
}
