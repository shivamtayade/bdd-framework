package stepdefinitions;

import base.DriverFactory;
import io.cucumber.java.en.*;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import pages.LoginPage;

public class LoginSteps {
    LoginPage loginPage = new LoginPage(DriverFactory.getDriver());

    @Given("user is on login page")
    public void userOnLoginPage() {
        // URL opened in DriverFactory or in @Before hook
    }

    @When("user logs in with username {string} and password {string}")
    public void login(String username, String password) {
        loginPage.enterUsername(username);
        loginPage.enterPassword(password);
        loginPage.clickLogin();
    }

    @Then("login should fail")
    public void verifyLoginFailed() {
    	WebElement flashMessage = DriverFactory.getDriver()
                .findElement(By.id("flash-messages"));

        // Extract text & clean unwanted symbols like ×
        String actualMsg = flashMessage.getText();

        String expectedMsg = "Your username is invalid!";

        Assert.assertTrue(actualMsg.contains(expectedMsg),
                "Expected error message not displayed. Actual: " + actualMsg);
    }
}
