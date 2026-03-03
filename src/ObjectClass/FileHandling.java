package pack.FullStack.Advanced.ObjectClass;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.InputMismatchException;
import java.util.Scanner;

public class FileHandling {
//	here we can discuss about file reading, writing, creating files and so on
	public static void main(String[] args) throws IOException, NumberFormatException, NullPointerException, 
													InputMismatchException, ArithmeticException, CloneNotSupportedException, ClassNotFoundException{
//		To create any folder
		File file = new File("/home/pc/Desktop/Java_File_Handling");
		file.mkdir(); // To create a directory
		
		File file1 = new File("/home/pc/Desktop/Java_File_Handling/Folder1");
		file1.mkdirs(); // To create a folder inside another
		
		File f = new File("/home/pc/Desktop/Java_File_Handling/Folder1/File1.jar");
		f.createNewFile(); // To create a file
		
		FileWriter fw = new FileWriter(f);
		fw.write("Hello World\nHow are you!!\n"); // To write to the file
		fw.close(); // We need to close the file then only the contents will be pasted into the file or else the cursor will wait
		
//		We can read contents of a file in 2 ways,
		Scanner s = new Scanner(f);
		while(s.hasNext()) { // It checks if the file has next content based on the cursor
			System.out.println(s.nextLine()); // It returns the next value and then moves the cursor to the next.
		}
		s.close();
//		Using FileReader
		FileReader fr = new FileReader(f);
		int a; // fr.read() returns -1 if the file is empty or else other values
		while((a = fr.read()) != -1) {
			char b = (char)a;
			System.out.print(b);
		}
		fr.close();
		
//		f.delete();
		System.out.println(f.canExecute());
		System.out.println(f.canRead());
		System.out.println(f.canWrite());
		System.out.println(f.getName());
		System.out.println(f.getAbsolutePath());
		System.out.println(f.exists());
		
		
//		Wrapper classes
		System.out.println("Boxing");
		int ab = 10;
		Integer integer = Integer.valueOf(ab);
		System.out.println(integer.hashCode()); // Hash code values are same for the integer numbers as the value
		String ss = "Gousik";
		Integer gousik = (int) Character.valueOf(ss.charAt(0));
		System.out.println(gousik);
		char c = 'A';
		Character ch = Character.valueOf(c); // Boxing
		System.out.println(ch);
		
		boolean b = 1 > 3;
		Boolean bn = b; // Auto boxing (Auto type casting)
		System.out.println(bn.hashCode());
		
//		Unboxing
		System.out.println("Unboxing");
		Integer d = 20;
		int d1 = d.intValue();
		System.out.println(d1);
		
		Character cr = 'W';
		char cha = cr.charValue();
		System.out.println(cha);
//		Auto unboxing
		Byte bk = 120;
		byte bnm = bk;
		System.out.println(bnm);
		
		Long lg = 2345665584883884884l;
		long l = lg;
		System.out.println(l * lg);
		
		
		
		
		
		
		
	}
}
