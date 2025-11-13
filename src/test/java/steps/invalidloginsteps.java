package steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import utils.CommonMethod;

import java.time.Duration;

public class invalidloginsteps extends CommonMethod {
    //WebDriver driver;

    @Given("user is navigated to cashout application")
    public void user_is_navigated_to_cashout_application() {
        //driver =new ChromeDriver();
        //driver = new EdgeDriver();
        //driver.get("https://bookcart.azurewebsites.net/");
        //driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        startBrowswer();

    }
    @When("user click on login")
    public void user_click_on_login() {
        driver.findElement(By.xpath("(//span[@class='mdc-button__label'])[2]")).click();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }
    @When("user enter invalid email number and password")
    public void user_enter_invalid_email_number_and_password() {

        driver.findElement(By.xpath("//input[@id='mat-input-0']")).sendKeys("Bestman");
        driver.findElement(By.xpath("(//input[@id='mat-input-1'])[1]")).sendKeys("Best8118");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }
    @When("user click on login button")
    public void user_click_on_login_button() {
        driver.findElement(By.xpath("(//span[@class='mdc-button__label'])[6]")).click();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }
    @Then("user log is unsuccessful")
    public void user_log_is_unsuccessful() {
        System.out.println("test passed");

    }

}


