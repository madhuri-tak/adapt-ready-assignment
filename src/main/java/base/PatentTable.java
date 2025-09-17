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
        List<WebElement> tables = driver.findElements(By.tagName("table"));

        for (WebElement table:tables){
            List<WebElement> rows = table.findElements((By.tagName("tr")));
            if (rows.isEmpty()) continue;


        String filling= "Blank";
        String publication= "Blank";
        String grant= "Blank";
        String finalName="noname";
        List<String> dates= new ArrayList<>();
        for (WebElement row:rows){
            List< WebElement> cols = row.findElements(By.tagName("td"));
            if (cols.size()<2) continue;

            String name = cols.get(0).getText().toLowerCase();
            String rawDate = cols.get(1).getText().toLowerCase();

            String date = DateCalculator.getDate(rawDate);

            if (name.contains("filing date")){

                filling=date;
            }
           else  if (name.contains("grant date")){
                grant=date;

            }
            else if (name.contains("publication date")){
                publication=date;

            }


        }

        if (filling.equals("Blank")&&grant.equals("Blank")&&publication.equals("Blank")){
            System.out.println("No dates are present");
        }else {
            System.out.println("Grant Date:" + grant);
            System.out.println("Publication Date" + publication);
            System.out.println("Filling Date" + filling);
        }
        if (!filling.equals("Blank")&& !grant.equals("Blank")){
          long finalAns=  DateCalculator.calculateDays(filling,grant);
            System.out.println("Difference in Filling Date and Grant Date is; " +finalAns);
        }
            if
            (!publication.equals("Blank")&& !filling.equals("Blank")){
                long finalAns=  DateCalculator.calculateDays(filling,publication);
                System.out.println("Difference in Filling Date and Publication Date is; " +finalAns);

        }
            if (!publication.equals("Blank")&& !grant.equals("Blank")){
                long finalAns=  DateCalculator.calculateDays(publication,grant);
                System.out.println("Difference in Publication Date and Grant Date is; " +finalAns);

            }


        if ((!filling.equals("Blank")&& !grant.equals("Blank"))||
            (!publication.equals("Blank")&& !filling.equals("Blank"))||
            (!publication.equals("Blank")&& !grant.equals("Blank"))){
            return;
            }
        }
    }}