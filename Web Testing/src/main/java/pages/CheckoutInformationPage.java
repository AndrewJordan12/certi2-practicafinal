package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CheckoutInformationPage {

    WebDriver driver;

    @FindBy(id="first-name")
    WebElement firstNameTextBox;

    @FindBy(id="last-name")
    WebElement lastNameTextBox;

    @FindBy(id="postal-code")
    WebElement zipCodeTextBox;

    @FindBy(id="continue")
    WebElement continueButton;

    @FindBy(css = ".error-message-container > h3:nth-child(1)")
    WebElement errorMessage;

    public CheckoutInformationPage(WebDriver driver){
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void setFirstNameTextBox(String firstName){
        if (firstName == null) {
            firstNameTextBox.sendKeys("");
        } else {
            firstNameTextBox.sendKeys(firstName);
        }
    }

    public void setLastNameTextBox(String lastName){
        if (lastName == null) {
            lastNameTextBox.sendKeys("");
        } else {
            lastNameTextBox.sendKeys(lastName);
        }
    }

    public void setZipCodeTextBox(String zipCode){
        if (zipCode == null) {
            zipCodeTextBox.sendKeys("");
        } else {
            zipCodeTextBox.sendKeys(zipCode);
        }
    }
    public void clickOnContinueButton(){
        continueButton.click();
    }
    public  Boolean isDisplayed() {
        return firstNameTextBox.isDisplayed();
    }

    public boolean verifyErrorMessage(String message){
        return errorMessage.getText().equalsIgnoreCase(message);
    }
}
