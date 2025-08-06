package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import java.util.List;

public class HomePage extends BasePage {
    final String HOMEPAGE = "https://magento.softwaretestingboard.com/";
    public HomePage (WebDriver driver) {
        super(driver);
    }

    private final By createAccountLinks = By.xpath("//a[contains(text(),'Create an Account')]");
    private final List<WebElement> createAccountbutton = findElements(createAccountLinks);

    public CreateAccountPage clickOnCreateAnAccount () {

        createAccountbutton.get(0).click();
        return new CreateAccountPage(driver);
    }

    public HomePage returnHomePage () {
        driver.get(HOMEPAGE);
        return this;
    }

    public HomePage addItemToCompareList(int itemNo) {

        WebElement scrollElement = driver.findElement(By.xpath("//*[@id=\"maincontent\"]/div[3]/div/div[2]/div[2]/p"));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", scrollElement);

        String cardXPath = String.format("//*[@id=\"maincontent\"]/div[3]/div/div[2]/div[4]/div/div/ol/li[%d]", itemNo);
        String buttonXPath = String.format("%s/div/div/div[4]/div/div[2]/a[2]", cardXPath);

        By cardLocator = By.xpath(cardXPath);
        By buttonLocator = By.xpath(buttonXPath);

        hoverAndClick(cardLocator, buttonLocator);

        return this;
    }
}
