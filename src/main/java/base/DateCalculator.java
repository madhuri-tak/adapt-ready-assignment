package base;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.regex.Matcher;
import java.util.regex.Pattern;


public class DateCalculator {


    public static final Pattern datePattern=Pattern.compile("\\d{4}-\\d{2}-\\d{2}");


    public static String getDate(String text){

        if (text.matches(".*\\d{4}-\\d{2}-\\d{2}.*")) {
            return text.replaceAll(".*?(\\d{4}-\\d{2}-\\d{2}).*","$1");
        }                                           //Regex combination to extract the date from the Strings
        return "blank";                             //Return blank if no Date is present
    }


    public static long calculateDays(String c1, String c2) throws ParseException {
        if (c1.equals("Blank") || c2.equals("Blank")) return -1;        //not found if both Strings blank
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");  //Variable to store date in yyyy-mm-dd format
        Date date1 = sdf.parse(c1);         //String c1 converted to Date Format
        Date date2 = sdf.parse(c2);         //String c2 converted to date Format

        long difference = Math.absExact(date1.getTime()- date2.getTime());
        return difference/ (1000*60*60*24);                 //logic to get difference between two dates

    }
}
