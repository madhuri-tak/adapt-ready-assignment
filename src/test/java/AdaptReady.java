import base.AlertHandling;
import base.NavigationForPatentData;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import base.PatentTable;
import org.openqa.selenium.support.ui.ExpectedConditions;
import utils.Driver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.text.ParseException;
import java.time.Duration;

public class AdaptReady {


    public static void main(String[] args) throws InterruptedException, ParseException {

        WebDriver driver = Driver.initiateDriver();
        driver.get("https://patinformed.wipo.int/");

        AlertHandling alert = new AlertHandling();
        alert.HandleAlert();
        // driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
      //  WebElement load = driver.findElement(By.linkText("My account"));
       try {
           WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
           WebElement myAcc = wait.until(ExpectedConditions.presenceOfElementLocated(By.linkText("My account")));
           System.out.println("My Account Visible.");
           System.out.println(driver.getCurrentUrl());
           System.out.println(driver.getTitle());
       } catch (Exception e) {
           System.out.println("Error in opening link");

       }


        NavigationForPatentData navigate = new NavigationForPatentData(driver);
        navigate.getData();



    PatentTable table = new PatentTable(driver);
    table.extractDates();


       driver.close();
       driver.quit();


    }}
