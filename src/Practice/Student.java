package pack.Practice;

import java.util.Scanner;

public class Student{
    private String name;
    private int[] grades;
    private int gradeCount;
    
    static Scanner s = new Scanner(System.in);
    
    // Parameterized constructor
    public Student(String name, int maxGrades){
        this.name = name;
        this.grades = new int [maxGrades];
        this.gradeCount = 0;
    }
    
    public void addGrade(int grade){
        if(gradeCount < grades.length){
            grades[gradeCount] = grade;
            gradeCount++;
        }else{
            System.out.println("Cannot add more grades");
        }
    }
    
    public double calculateAverage(){
        if(gradeCount == 0){
            return 0;
        }
         int sum = 0;
         for(int i = 0; i < gradeCount; i++){
             sum += grades[i];
         }
         
         return (double) sum / gradeCount;
    }
    
    // Method to print student details 
    public void printStudentInfo(){
    	System.out.println("Name: " + name);
    	System.out.print("Grades: ");
    	for(int gr : grades) {
    		System.out.println(gr + " ");
    	}
    	System.out.println("\nTotal Grades: " + gradeCount);
    }
    
}
