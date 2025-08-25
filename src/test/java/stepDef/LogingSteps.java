package stepDef;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

import io.cucumber.java.en.*;
import page.LoginPage;

public class LogingSteps {
    WebDriver driver;
    LoginPage lppage;

    @Given("Open browser")
    public void open_browser() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
    }

    @And("Go to application login page")
    public void go_to_application_login_page() {
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        lppage = new LoginPage(driver);
    }

    @When("Put valid user name")
    public void put_valid_user_name() {
      lppage.enterUsername("Admin");
    }

    @And("Put valid password")
    public void put_valid_password() {
        lppage.enterPassword("admin123");
    }

    @When("Put invalid user name")
    public void put_invalid_user_name() {
    	lppage.enterUsername("admin123");
    }

    @And("Put invalid password")
    public void put_invalid_password() {
    	lppage.enterPassword("Admin");
    }

    @When("Put null user name")
    public void put_null_user_name() {
    	lppage.enterUsername("");
    }

    @And("Put null password")
    public void put_null_password() {
    	lppage.enterPassword("");
    }

    @And("Click login button")
    public void click_login_button() {
    	lppage.clickLogin();
    }

    @Then("Check login status should pass")
    public void check_login_status_should_pass() {
        String dashboardText = lppage.getDashboardText();
        Assert.assertTrue(dashboardText.contains("Dashboard"), 
                "Expected Dashboard but found: " + dashboardText);
        driver.quit();
    }

    @Then("Check login status should fail")
    public void check_login_status_should_fail() {
        String errorText = lppage.getErrorMessage();
        Assert.assertTrue(errorText.contains("Invalid credentials") || errorText.length() > 0, 
                "Expected error message but got: " + errorText);
        driver.quit();
    }
}
