package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.FindBys;
import org.openqa.selenium.support.PageFactory;

public class CheckoutOverviewPage {

    WebDriver driver;

    @FindBy(id="finish")
    WebElement finishButton;

    @FindBy(css = ".inventory_item_name")
    WebElement product;
    public CheckoutOverviewPage(WebDriver driver){
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void clickOnFinishButton(){
        finishButton.click();
    }

    public boolean isDisplayed(){
        return finishButton.isDisplayed();
    }

    public boolean verifyProductDisplayed(String p){
        return  product.getText().equalsIgnoreCase(p);
    }
}
