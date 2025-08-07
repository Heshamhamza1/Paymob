package tests;

import base.BaseTest;
import org.testng.annotations.Test;
import pages.CreateAccountPage;
import pages.HomePage;

import static pages.BasePage.generateRandomCharacters;
import static pages.BasePage.generateRandomNumbers;

public class CompareItems extends BaseTest {
    @Test
    public void automationScenario () {
        HomePage homePage = new HomePage(driver);
        CreateAccountPage createAccountPage =  homePage.clickOnCreateAnAccount();
        createAccountPage.enterFirstname(generateRandomCharacters(7));
        createAccountPage.enterLasttname(generateRandomCharacters(6));
        createAccountPage.enterEmailAddress(generateRandomCharacters(4 )+"@gmail.com");
        createAccountPage.enterPassword(generateRandomNumbers(3) + "@#"+ generateRandomCharacters(5));
        createAccountPage.createAccountDetails();
        homePage.returnHomePage();
        homePage.addItemToCompareList(1);
        homePage.addItemToCompareList(2);
        Assert.assertTrue(
            driver.findElement(By.cssSelector("[data-ui-id='message-success']")).getText().contains("You added product"),"Product not added to compare list"
        );
    }
}
