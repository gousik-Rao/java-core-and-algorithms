package pack.FullStack.Advanced.ObjectClass;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class OneFileToOther {
	public static void main(String[] args) {
		File file = new File("/home/pc/Desktop/Java_File_Handling/Folder1/OneFile.html");
		File file1 = new File("/home/pc/Desktop/Java_File_Handling/Folder1/File1.txt");

		try {
			file.createNewFile();
		} catch (IOException e) {
			e.printStackTrace();
		}
				
		String str = "";
		try (Scanner scan = new Scanner(file1); FileWriter fw = new FileWriter(file);) {
			while(scan.hasNext()) {
				str += scan.nextLine();
			}
			fw.write(str);
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
}
