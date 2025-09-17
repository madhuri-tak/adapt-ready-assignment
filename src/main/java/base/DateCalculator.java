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
        }
        return "blank";
    }


    public static long calculateDays(String c1, String c2) throws ParseException {
        if (c1.equals("Blank") || c2.equals("Blank")) return -1;
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        Date date1 = sdf.parse(c1);
        Date date2 = sdf.parse(c2);

        long difference = Math.absExact(date1.getTime()- date2.getTime());
        return difference/ (1000*60*60*24);

    }
}
