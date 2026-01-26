package stepdefinitions;

import io.cucumber.java.After;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.junit.Assert;

import java.time.Duration;

import static org.junit.Assert.assertTrue;

public class RegistrationSteps {

    WebDriver driver;
    WebDriverWait wait;

    @Given("user is on the registration page")
    public void user_is_on_the_registration_page() {
        driver = new ChromeDriver();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        driver.manage().window().maximize();
        driver.get("file:///Users/alex/Downloads/Register/Register.html");
    }

    @When("user enters valid registration details")
    public void user_enters_valid_registration_details() {

        JavascriptExecutor js = (JavascriptExecutor) driver;

        // Password
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.id("signupunlicenced_password")))
                .sendKeys("Password123");

        // Confirm password
        driver.findElement(By.id("signupunlicenced_confirmpassword"))
                .sendKeys("Password123");

        // Select role (Fan) - MUST use JavaScript click
        js.executeScript(
                "arguments[0].click();",
                driver.findElement(By.id("signup_basketballrole_19"))
        );
    }

    @And("user accepts terms and conditions")
    public void user_accepts_terms_and_conditions() {

        JavascriptExecutor js = (JavascriptExecutor) driver;

        // Terms & Conditions
        js.executeScript(
                "arguments[0].click();",
                driver.findElement(By.id("sign_up_25"))
        );

        // Age confirmation
        js.executeScript(
                "arguments[0].click();",
                driver.findElement(By.id("sign_up_26"))
        );

        // Code of Ethics
        js.executeScript(
                "arguments[0].click();",
                driver.findElement(By.id("fanmembersignup_agreetocodeofethicsandconduct"))
        );
    }

   @And("user submits the form")
public void user_submits_the_form() {

    JavascriptExecutor js = (JavascriptExecutor) driver;

    WebElement submitButton = driver.findElement(
            By.xpath("//input[@type='submit' and @value='CONFIRM AND JOIN']")
    );

    js.executeScript("arguments[0].click();", submitButton);
}

   @Then("account should be created successfully")
public void account_should_be_created_successfully() {

    // Om generalErrors innehåller text → fail
    WebElement errors = driver.findElement(By.id("generalErrors"));

    String errorText = errors.getText().trim();

    Assert.assertTrue(
            "Registration failed, errors were shown: " + errorText,
            errorText.isEmpty()
    );

    driver.quit();
}

    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
