package base;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class NavigationForPatentData {

    WebDriver driver;
    public NavigationForPatentData(WebDriver driver) {

        this.driver=driver;


    }

    public void getData() throws InterruptedException {
        driver.findElement(By.xpath("/html/body/app-root/page-search/div[2]/input")).click();
        System.out.println("Clicked");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));       //implicit wait
        driver.findElement(By.xpath("/html/body/app-root/page-search/div[2]/input"))
                .sendKeys("Zole");
       // Thread.sleep(3000);
        System.out.println("Sent Patent in Search Field");

        //     Alert alert = driver.switchTo().alert();
        //     alert.accept();

        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
            WebElement result = wait.until(ExpectedConditions.presenceOfElementLocated(By.linkText("Terms of Use and Disclaimers")));
            System.out.println("Terms and condition displayed");
            driver.findElement(By.xpath("//*[@id=\"modalsHomepage\"]/modal-acceptance/div[2]/button[1]")).click();
            System.out.println("Agreed on terms and conditions");

        } catch (Exception e) {
            System.out.println("No terms and conditions Displayed.");
        }           //try catch to check if Terms and Conditions Displayed.

        try{
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        WebElement result = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("/html/body/app-root/page-search/div[2]/div/table/thead")));
        System.out.println("Result displayed");


        driver.findElement(By.xpath("/html/body/app-root/page-search/div[2]/div/table/tbody/tr/td[3]/ul/li/div")).click();
        Thread.sleep(3000);
        WebDriverWait wait2 = new WebDriverWait(driver, Duration.ofSeconds(5));
        WebElement result2 = wait.until(ExpectedConditions.presenceOfElementLocated(By.linkText("contact us")));
        System.out.println("Patent Details Expanded");

    } catch (InterruptedException e) {
            System.out.println("No result Found");
        }               //try-catch for the search result displayed or not.
    }}
