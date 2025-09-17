package base;

import org.openqa.selenium.Alert;
import org.openqa.selenium.WebDriver;

public class AlertHandling {
    WebDriver driver;
    public void HandleAlert(){

        try{
            Alert alert = driver.switchTo().alert();
            alert.getText();
            alert.accept();
            System.out.println("Alert Accepted");

        } catch (Exception e) {
           System.out.println("No Alert Found");
        }//finally  {
           // System.out.println("No Alert Found");
        //}
    }
}
