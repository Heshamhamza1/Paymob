package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class CreateAccountPage extends BasePage{
    private final By firstnameInput = By.id("firstname");
    private final By lastnameInput = By.id("lastname");
    private final By emailInput = By.id("email_address");
    private final By passwordInput = By.id("password");
    private final By confirmPasswordInput = By.id("password-confirmation");


    private final By createAcountButton = By.xpath("//div/button[@type='submit' and contains(., 'Create an Account')]");

    public CreateAccountPage (WebDriver driver){
        super(driver);
    }


    public CreateAccountPage enterFirstname (String firstname) {
        waitForElementToBeClickable(createAcountButton);
        findElement(firstnameInput).sendKeys(firstname);
        return this;
    }
    public CreateAccountPage enterLasttname (String lastname) {
        findElement(lastnameInput).sendKeys(lastname);
        return this;
    }
    public CreateAccountPage enterEmailAddress (String emailAddress) {
        findElement(emailInput).sendKeys(emailAddress);
        return this;
    }

    public CreateAccountPage enterPassword (String password) {
        findElement(passwordInput).sendKeys(password);
        findElement(confirmPasswordInput).sendKeys(password);
        return this;
    }

    public void createAccountDetails() {
        WebElement submitButton = findElement(createAcountButton);
        submitButton.click();
    }



}
