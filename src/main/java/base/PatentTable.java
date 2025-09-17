package base;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.text.ParseException;
import java.util.ArrayList;
import java.util.List;

public class PatentTable {


    WebDriver driver;
    public PatentTable(WebDriver driver) {

        this.driver=driver;
    }
    public void extractDates() throws ParseException {
        List<WebElement> tables = driver.findElements(By.tagName("table"));             //All table to be displayed

        for (WebElement table:tables){
            List<WebElement> rows = table.findElements((By.tagName("tr")));         //All rows present on the page
            if (rows.isEmpty()) continue;                                       //if any row is empty still continue


        String filling= "Blank";
        String publication= "Blank";
        String grant= "Blank";
        String finalName="noname";
        List<String> dates= new ArrayList<>();                              //An Array list to store dates
        for (WebElement row:rows){                                          //Fetch each row of Table
            List< WebElement> cols = row.findElements(By.tagName("td"));        //to get the column
            if (cols.size()<=1) continue;                                           //ignore if columns are less or equal to 1

            String name = cols.get(0).getText().toLowerCase();                  //Fetch first cell
            String rawDate = cols.get(1).getText().toLowerCase();               //Fetch second cell

            String date = DateCalculator.getDate(rawDate);                  //get the date from whole String by calling method DateCalculator

            if (name.contains("filling date")){

                filling=date;
            }
           else  if (name.contains("grant date")){
                grant=date;

            }
            else if (name.contains("publication date")){
                publication=date;

            }                               //all three conditions to verify presence of filling,grant,publication


        }

        if (filling.equals("Blank")&&grant.equals("Blank")&&publication.equals("Blank")){
            System.out.println("No dates are present");                 //If all 3 is Blank
        }else {
            System.out.println("Grant Date is : " + grant);
            System.out.println("Publication Date is : " + publication);
            System.out.println("Filling Date is : " + filling);               //Dates in Console
        }
        if (!filling.equals("Blank")&& !grant.equals("Blank")){
          long finalAns=  DateCalculator.calculateDays(filling,grant);
            System.out.println("Difference between Filling Date and Grant Date is: " +finalAns+ " Days");
        }
            if
            (!publication.equals("Blank")&& !filling.equals("Blank")){
                long finalAns=  DateCalculator.calculateDays(filling,publication);
                System.out.println("Difference between Filling Date and Publication Date is: " +finalAns+ " Days");

        }
            if (!publication.equals("Blank")&& !grant.equals("Blank")){
                long finalAns=  DateCalculator.calculateDays(publication,grant);
                System.out.println("Difference between Publication Date and Grant Date is; " +finalAns+ " Days");

            }


        if ((!filling.equals("Blank")&& !grant.equals("Blank"))||
            (!publication.equals("Blank")&& !filling.equals("Blank"))||
            (!publication.equals("Blank")&& !grant.equals("Blank"))){
            return;
            }           //stop the loop if table contains any two dates
        }
    }}