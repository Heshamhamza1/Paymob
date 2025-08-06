package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.List;
import java.util.Random;

public class BasePage {
    protected WebDriver driver;
    protected final int TIMOUTINSECONDS = 10;

    public BasePage(WebDriver driver) {
        this.driver = driver;
    }

    public void waitForElementToBeClickable(By locator) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(TIMOUTINSECONDS));
        wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    public WebElement waitForElementFluently(By locator, WebDriver driver) {
        return new FluentWait<>(driver)
                .withTimeout(Duration.ofSeconds(10))
                .pollingEvery(Duration.ofMillis(200))
                .ignoring(TimeoutException.class)
                .ignoring(StaleElementReferenceException.class)
                .until(driver1 -> driver1.findElement(locator));
    }

    public void hoverAndClick(By cardLocator, By buttonLocator) {
        Actions actions = new Actions(driver);

        WebElement cardElement = waitForElementFluently(cardLocator, driver);

        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", cardElement);

        actions.moveToElement(cardElement).perform();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        WebElement buttonElement = wait.until(ExpectedConditions.elementToBeClickable(buttonLocator));

        try {
            buttonElement.click();
        } catch (ElementNotInteractableException e) {
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", buttonElement);
        }
    }

    public List<WebElement> waitForElementsToBePresent(By locator) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(TIMOUTINSECONDS));
        wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(locator));
        return null;
    }

    protected WebElement findElement(By locator) {
        waitForElementFluently(locator, driver);
        return driver.findElement(locator);
    }

    protected List<WebElement> findElements(By locator) {
        waitForElementsToBePresent(locator);
        return driver.findElements(locator);
    }

    public static String generateRandomCharacters(int length) {
        String alphabet = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz";
        StringBuilder result = new StringBuilder();
        Random random = new Random();

        for (int i = 0; i < length; i++) {
            result.append(alphabet.charAt(random.nextInt(alphabet.length())));
        }

        return result.toString();
    }

    public static String generateRandomNumbers(int length) {
        String digits = "0123456789";
        StringBuilder result = new StringBuilder();
        Random random = new Random();

        for (int i = 0; i < length; i++) {
            result.append(digits.charAt(random.nextInt(digits.length())));
        }

        return result.toString();
    }
}