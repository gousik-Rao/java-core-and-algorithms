package pack.FullStack.BasicAdvance.JavaEight;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.MonthDay;
import java.time.OffsetDateTime;
import java.time.OffsetTime;
import java.time.Year;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoField;
import java.time.temporal.ValueRange;

public class DateClass {
	public static void main(String[] args) {
		LocalDateTime now = LocalDateTime.now();
		System.out.println("Current date and time: " + now);
		
		LocalDate date = LocalDate.now();
		System.out.println("\nToday: " + date + "\n");
		
		LocalDate yesterday = date.minusDays(1);
		System.out.println("Yesterday: " + yesterday + "\n");
		date.hashCode();
		LocalDate tomorrow = date.plusDays(1);
		System.out.println("Tomorrow: " + tomorrow + "\n");
		
		LocalDate userDefine = LocalDate.of(2024, 8, 23);
		System.out.println("User defined time: " + userDefine.atTime(12,8,9) + "\n");
		
		System.out.println("User set date: " + userDefine);
		System.out.println("\nUser set date plus 2 days: " + userDefine.plusDays(2));
		System.out.println("\nUser set date plus 2 weeks: " + userDefine.plusWeeks(2));
		System.out.println("\nUser set date plus 2 months: " + userDefine.plusMonths(2));
		System.out.println("\nUser set date plus 2 years: " + userDefine.plusYears(2));
		
		System.out.println("\nUser set date plus 2 days: " + userDefine.minusDays(2));
		System.out.println("\nUser set date plus 2 weeks: " + userDefine.minusWeeks(2));
		System.out.println("\nUser set date plus 2 months: " + userDefine.minusMonths(2));
		System.out.println("\nUser set date plus 2 years: " + userDefine.minusYears(2));
		
		MonthDay month = MonthDay.now();
		System.out.println("\nMonth: " + month);
		
		LocalDate lDate = month.atYear(2024);
		System.out.println(lDate);
		
		ValueRange vr = month.range(ChronoField.DAY_OF_MONTH);
		System.out.println("Days of month range: " + vr);
		
		ValueRange vr2 = date.range(ChronoField.DAY_OF_WEEK);
		System.out.println("Days of week range: " + vr2);
		
//		ValueRange vr3 = month.range(ChronoField.DAY_OF_YEAR);
//		System.out.println("Day of year: " + vr3);
		
		
//		Time
//		To get current time
		System.out.println("\nTime: ");
		LocalTime time = LocalTime.now();
		DateTimeFormatter dateTime = DateTimeFormatter.ofPattern("HH:mm:ss");
		
		System.out.println("Current time: " + time.format(dateTime)); // Current time
		
//		To print the set time
		LocalTime setTime = LocalTime.of(12, 45, 10);
		System.out.println("User set time: " + setTime);
		
//		Plus and minus of time 
//		Plus of time
		System.out.println("User set time plus 30 seconds: " + setTime.plusSeconds(30));
		System.out.println("User set time plus 10 minutes: " + setTime.plusMinutes(10));
		System.out.println("User set time plus 3 hours: " + setTime.plusHours(3));
//		Minus of time
		System.out.println("\nUser set time minus 30 seconds: " + setTime.minusSeconds(30));
		System.out.println("User set time minus 10 minutes: " + setTime.minusMinutes(10));
		System.out.println("User set time minus 3 hours: " + setTime.minusHours(3));
		
//		Getting seconds
		OffsetTime offSet = OffsetTime.now();
		System.out.println("\nTime: " + offSet);
		int seconds = offSet.getSecond(); // To get seconds
		System.out.println("Current seconds: " + seconds);
		
//		Get day of the month
		OffsetDateTime offSetDateTime = OffsetDateTime.now();
		System.out.println("Day of the month: " + offSetDateTime.getDayOfMonth());
		
//		Get day of the week
		System.out.println("Day of the week: " + offSetDateTime.getDayOfWeek());
		
//		Getting year
		Year year = Year.now();
		System.out.println("Current year: " + year);
		
//		Setting the year
		Year setYear = Year.of(2023);
		System.out.println("User set year: " + setYear);
		
//		Getting Month
		YearMonth yearMon = YearMonth.now();
		System.out.println("Month of the current year: " + yearMon);
		
//		Setting month and year
		System.out.println("User set year and month and date: " + YearMonth.of(2023, 9));
		
		
		
		
		
		
	}
}
