package pack.FullStack.Advanced.JavaEight;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

public class DateTimeAPI {
	public static void main(String[] args) {
		LocalDate date = LocalDate.now();
		System.out.println(date);
		
		LocalTime time = LocalTime.now();
		System.out.println(time);
		
		LocalDateTime dt = LocalDateTime.now();
		System.out.println(dt);
		System.out.println("\nDate Adding");
//		Add
		System.out.println(date.plusDays(10));
		System.out.println(date.plusWeeks(2));
		System.out.println(date.plusMonths(3));
		System.out.println(date.plusYears(2).isLeapYear());
		System.out.println("\nDate Reducing");
//		Reduce
		System.out.println(date.minusDays(10).minusMonths(2).plusYears(1));
		System.out.println(date.minusWeeks(2));
		System.out.println(date.minusMonths(3));
		System.out.println(date.minusYears(2).isLeapYear());
		
//		Time
		System.out.println("\nTime Adding");
		System.out.println(time.plusHours(3));
		System.out.println(time.plusMinutes(10));
		System.out.println(time.plusSeconds(200));
//		Same for reduce
		
//		Both Date and Time
		System.out.println("\nDate");
		System.out.println(dt.plusDays(14).plusHours(3).minusMinutes(10));
		System.out.println(dt.getDayOfWeek());
		System.out.println(dt.getDayOfMonth());
		System.out.println(dt.getMonth());
		System.out.println(dt.getMonthValue());
		System.out.println(dt.getYear());
		System.out.println(dt.getDayOfYear());
		
		System.out.println("\nTime");
		System.out.println(time.getHour());
		System.out.println(time.getMinute());
	}
}
