package utility;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Random;
/**
 * this is the utility package to fetch the date
 * @author guru
 * @version25-11-03
 */
public class Javautility {
	/**
	 * this is java utility method to fetch the date format
	 * @param formate
	 * @return
	 */
public String getCalenderDeatiles(String formate) {
	Calendar cal = Calendar.getInstance();
	Date d=cal.getTime();
	SimpleDateFormat adf = new SimpleDateFormat(formate);
	String value=adf.format(d);
	return value;
	
}

public int getRendemnumber(int num) {
	Random rand = new Random();
	int value=rand.nextInt(num);
	return value;
}
}
