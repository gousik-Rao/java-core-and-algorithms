package pack.FullStack.Advanced.Exceptionss;

import java.io.*;

@SuppressWarnings("serial")
class IOException extends Exception{
	IOException (String str){
		super(str);
	}
}

public class ThrowsKeyword {

	public static void main(String[] gousik) {
		
		ThrowsKeyword th = new ThrowsKeyword();
		
		
		try {
			th.one();
		}catch(ArithmeticException e) {
			System.out.println(e);
		}catch(IOException e) {
			System.out.println(e);
		}catch(FileNotFoundException e) {
			System.out.println(e);
		}
	}
	
	public void one() throws IOException, FileNotFoundException{
		two();
	}
	
	public void two() throws IOException, FileNotFoundException{
		three();
	}
	
	public void three() throws IOException, FileNotFoundException{
		four();
	}
	
	public void four() throws IOException, FileNotFoundException{
		five();
	}
	
	public void five() throws IOException, FileNotFoundException{
		sixe();
	}
	
	public void sixe() throws IOException, FileNotFoundException{
		int a = 10;
		
		int excp = a / 2; // For runtime exceptions we don't need to explicitly use throws keyword to pass the exception it will be implicitly thrown
		
		System.out.println(excp);
		
		seven();
	}
	
	@SuppressWarnings({"resource","unused"})
	public void seven() throws IOException, FileNotFoundException{ // FileNotFoundException is a subclass of IOException so both can handle the exception occuring here
		FileReader f = new FileReader("D://abcxyd.txt");
		System.out.println("File loading...");
		
		
	}
}
