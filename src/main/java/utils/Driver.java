package utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class Driver {
    public static WebDriver driver;

    public static WebDriver initiateDriver(){

        System.setProperty("webdriver.edge.driver","C:\\Users\\Admin\\IdeaProjects\\adapt-ready-assignment\\msedgedriver.exe");


        WebDriver driver = new EdgeDriver();
        driver.manage().window().maximize();


    return driver;
    }


    public static void  quitDriver(){
        if (driver!=null){
      driver.close();
        driver.quit();


    }}}
