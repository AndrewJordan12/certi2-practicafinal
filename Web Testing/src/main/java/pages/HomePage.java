package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.io.Console;
import java.io.PrintWriter;
import java.util.List;
import java.util.Objects;

public class HomePage {
    WebDriver driver;

    @FindBy(className = "app_logo")
    WebElement sauceDemoTitle;

    @FindBy(className = "inventory_item_name")
    List<WebElement> productNames;

    @FindBy(className = "shopping_cart_link")
    WebElement cartIcon;

    @FindBy(xpath = "/html/body/div/div/footer/ul/li[1]/a")
    WebElement twitterIcon;

    @FindBy(xpath = "/html/body/div/div/footer/ul/li[2]/a")
    WebElement facebookIcon;

    @FindBy(xpath = "/html/body/div/div/footer/ul/li[3]/a")
    WebElement linkedinIcon;


    public HomePage(WebDriver driver){
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public boolean sauceDemoTitleIsDisplayed() {
        if(sauceDemoTitle.isDisplayed()){
            return true;
        }
        return false;
    }

    public boolean productIsDisplayed(String expectedProductName){
        String actualProductName = "";
        for (WebElement element: productNames){
            actualProductName = element.getText();
            if(actualProductName.equalsIgnoreCase(expectedProductName)){
                return true;
            }
        }
        return false;
    }

    public void addProductToCart(String productName){
        String productId = "add-to-cart-"+productName.replace(" ", "-").toLowerCase();
        WebElement addToCartButton = driver.findElement(By.id(productId));
        addToCartButton.click();
    }

    public void clickOnCartIcon(){
        cartIcon.click();
    }





    public void clickOnSocialMedia(String mediaName) {
       // mediaName = mediaName.replace("\"", "").trim();

       // String mediaCss = ".social_" + mediaName + " > a:nth-child(1)";
        //WebElement socialMediaIcon = driver.findElement(By.cssSelector(mediaCss));

        if (Objects.equals(mediaName, "twitter")) {
            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("arguments[0].scrollIntoView(true);",twitterIcon);
            twitterIcon.click();
        } else if (Objects.equals(mediaName, "facebook")) {
            facebookIcon.click();
        } else if (Objects.equals(mediaName, "linkedin")) {
            linkedinIcon.click();
        }

    }


    public boolean verifyURL(String url){
       String current = driver.getCurrentUrl();
       System.out.print(current);
       return current.equalsIgnoreCase(url);
    }
}
