package pack.FullStack.BasicAdvance.Arrays.Multi;

import java.util.ArrayList;
import java.util.Scanner;

public class MultiArray {
	static Scanner a= new Scanner(System.in);
	String sec;
	String name;
	int mark;
	
	// Parameterized constructor
	MultiArray(String name,String sec)
	{
		System.out.print("Enter the Mark: ");
		this.sec = sec;
		this.name = name;
		mark = a.nextInt(); 
		System.out.println();
	}
	
	public String toString() {
		return sec + "	\t" + name + "	\t" + mark;	
	}    
	
	public static void main(String[] args) {
		System.out.println("Enter the no.of section");
		int row = a.nextInt();
		
		System.out.println("Enter the no.of students in each section");
		int col = a.nextInt();
		
		MultiArray[][] name = new MultiArray[row][col];
	    boolean	b = true;
		while (b == true) {
			System.out.println("\nEnter operation number: ");
			System.out.println("1.Load student\n2.Get details of all passed students\n3.Get details of all failed students\n4.Get details based on marks\n"
					+ "5.Get details based on section\n6.Get details based on alphabets\n7.Get section details\n8.Show all details");
			int key = a.nextInt();
			System.out.println();
			switch (key) {
			case 1: loadDataToEvaluvate(row,col,name);
			break;
			case 2: getallPassStudentName(name,row,col);
			break;
			case 3: getallFailStudentName(name,row,col);
			break;
			case 4: ascenBasedOnMark(name, row, col);
			break;
			case 5: basedOnSectionName(name, row, col);
			break;
			case 6: basedOnAlphabets(name, row, col);
			break;
			case 8: showAllDetails(name, row, col);
			break;
			case 7: showOnlyInputGivenSections(name, row, col);
			//case 6: showOnlyInputGivenSections(name, row, col);
			//break;
			default: b = false;
				break;
			}
		}
	}
	
	// Over
	// To get all passed student details
	static void getallPassStudentName(MultiArray[][] name, int row, int col){
		for (int i = 0; i <row; i++) {
			for (int j = 0; j < col; j++) {
				if(name[i][j].mark >= 35)
					System.out.println(name[i][j]);
			}
		}
	}
	
	// Over
	// To load data into the array
	static void loadDataToEvaluvate(int row, int col, MultiArray[][] name) {
		for (int i = 0; i < row; i++) {
			System.out.print("Enter the section name: ");
			String sec = a.next();
			for (int j = 0; j < col; j++) {
				System.out.print("Enter the name: ");
				name[i][j] = new MultiArray(a.next(), sec);		
			}
		}
	}
	
	// Over
	// To get failed student details
	static void getallFailStudentName(MultiArray [][]name,int row,int col){
		for (int i = 0; i <row; i++) {
			for (int j = 0; j < col; j++) {
				if(name[i][j].mark < 35)
					System.out.println(name[i][j]);
			}
		}
	}
	
	// To display details in ascending order based on marks
	static void ascenBasedOnMark(MultiArray[][] name, int row, int col) {
			//WRITE SWAPPING PROGRAM
		for(int k = 0; k < col; k++) {
			for (int i = 0; i < row; i++) {
				for (int j = 0; j < col; j++) {
					// if j is = col then in the next condition j will be increased to col+1, which will throw an ArrayIndexOutOfBoundsException
					if(j == col - 1) {
						break;
					}
					if(name[i][j].mark > name[i][j + 1].mark) {
						MultiArray temp = name[i][j];
						name[i][j] = name[i][j + 1];
						name[i][j + 1] = temp;
					}
				}
			}
		}
		
		for(int i = 0; i < row; i++) {
			for(int j = 0; j < col; j++) {
				System.out.println(name[i][j] + " ");
			}
		}
	}
	
	// Over
	// Display details based on Section name
	static void basedOnSectionName(MultiArray[][] name, int row, int col) {
		//use string concept
		System.out.println("\nEnter section: ");
		String sectn = a.next().toLowerCase();
		for(int i=0; i < row; i++) {
			for(int j=0; j < col; j++) {
				if(!sectn.contains(name[i][j].sec)) {
					System.out.printf("No %s section %n", sectn);
					break;
				}
				if(sectn.equalsIgnoreCase(name[i][j].sec)) {
					System.out.println(name[i][j]);
				}
			}
		}
	}
	
	// Display details based on name
	static void basedOnAlphabets(MultiArray[][] name, int row, int col) {
		// string concept
		for(int o = 0; o < col; o++) {
			for(int i=0; i < row; i++) {
				for(int j=0; j < col; j++) {
					
					// if j is = col then in the next condition j will be increased to col+1, which will throw an ArrayIndexOutOfBoundsException
					if(j == col - 1) {
						break;
					}
					if(name[i][j].name.charAt(0) > name[i][j + 1].name.charAt(0)) {
						MultiArray temp = name[i][j];
						name[i][j] = name[i][j + 1];
						name[i][j + 1] = temp;
					}
				}
			}
		}
		
		// Printing array
		for(int i = 0; i < row; i++) {
			for(int j = 0; j < col; j++) {
				System.out.println(name[i][j] + " ");
			}
		}
	}
	
	// Over
	// Display only the given section inputs
	static void showOnlyInputGivenSections(MultiArray[][] name, int row, int col) {
		ArrayList<String> ars = new ArrayList<String>();
		
		for(int i=0; i < row; i++) {
			for(int j = 0; j < col; j++) {
				if(!ars.contains(name[i][j].sec)) {
					System.out.println(name[i][j].sec);
					ars.add(name[i][j].sec);
				}
			}
		}
	}
	
	// Printing all details
	static public void showAllDetails(MultiArray[][] name, int row, int col) {
		for(int i = 0; i < row; i++) {
			for(int j = 0; j < col; j++) {
				System.out.println(name[i][j] + " ");
			}
		}
	}
	
}
