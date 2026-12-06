package Nov_7;

import java.text.NumberFormat;
import java.text.ParseException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

public class CompactNumberFormatting {
	public static void main(String[] args) throws ParseException {
		
		NumberFormat numberFormatter = NumberFormat.getCompactNumberInstance(Locale.CANADA, NumberFormat.Style.LONG);
		System.out.println(numberFormatter.format(1));	
		System.out.println(numberFormatter.format(10));
		System.out.println(numberFormatter.format(100));
		System.out.println(numberFormatter.format(1000));
		System.out.println(numberFormatter.format(10000));

		NumberFormat numberFormatterShort = NumberFormat.getCompactNumberInstance(Locale.CANADA, NumberFormat.Style.SHORT);
		System.out.println(numberFormatterShort.format(1));	
		System.out.println(numberFormatterShort.format(10));
		System.out.println(numberFormatterShort.format(100));
		System.out.println(numberFormatterShort.format(1000));
		System.out.println(numberFormatterShort.format(10000));
		
		String result = numberFormatter.format(10000);
		System.out.println("Formatted Result : " + result);		
		Number parsedResult = numberFormatter.parse(result);
		System.out.println("Parsed Result : " + parsedResult);
		
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("hh:mm:ss B");
		String formattedString = formatter.format(LocalDateTime.now());
		System.out.println(formattedString);
		
		
		
	}
}
