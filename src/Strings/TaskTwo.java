package pack.FullStack.Advanced.Strings;

public class TaskTwo {

	int mark1 = 30, mark2 = 40, mark3 = 90, mark4 = 98, mark5 = 99;
	
	int mark() {
		int total = mark1 + mark2 + mark3 + mark4 + mark5;
		System.out.println("Total marks: " + total);
		return total;
	}
	
	void aveg(int total) {
		double avg = total / 5;
		System.out.println("Average of the marks: " + avg);
	}
	
	public static void main(String[] prg) {
		TaskTwo tt = new TaskTwo();
		
		
		tt.aveg(tt.mark());
	}
}

/*

Task 2

class Student
{

    mark()
	{
	   int tot= add 5 marks;
	}
	average()
	{
	 int avg=  /5;
	}
	
}
*/