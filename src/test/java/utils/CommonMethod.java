package utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.time.Duration;

public class CommonMethod {
    public  static WebDriver driver;

    public void startBrowswer(){
        ChromeOptions options = new ChromeOptions();
        driver = new ChromeDriver();
        driver.get("https://bookcart.azurewebsites.net/");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

    }
    public void closeBrowser(){
        if (driver != null){
            driver.quit();
        }
    }
}

