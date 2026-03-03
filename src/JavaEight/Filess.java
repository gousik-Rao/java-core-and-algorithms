package pack.java2;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class Filess {

	
	public static void main(String[] args) {
		try {
			FileWriter fw = new FileWriter("/home/pc/eclipse-workspace-SE/Java_OOPS/Output.txt", true);
//			Buffered Writer is better performance as it takes all characters in separate space and adds them all in the file
			BufferedWriter bw = new BufferedWriter(fw);
			bw.write("Hello World");
			
			bw.newLine();
			bw.write("I'm Java here !!");
			
			bw.close();
			System.out.println("Success");
		}catch(IOException f) {
			System.out.println("Some error ");
		}
	}
	
	void readerFile() {
		try (FileReader fr = new FileReader("/home/pc/eclipse-workspace-SE/Java_OOPS/Output.txt")){
			int f = fr.read(); // Gives -1 if reaches the end of file, or else some ASCII value
			System.out.println((char)f);
		}catch(IOException io) {
			System.out.println("Not printed some error");
		}
	}
	
	void readerBuffer() {
		try (FileReader fr = new FileReader("/home/pc/eclipse-workspace-SE/Java_OOPS/Output.txt")){
			BufferedReader bf = new BufferedReader(fr);
			
			String line = bf.readLine();
			
			while(line != null) {
				System.out.println(line);
				line = bf.readLine();
			}
			
			int f = fr.read(); // Gives -1 if reaches the end of file, or else some ASCII value
			System.out.println((char)f);
		}catch(IOException io) {
			System.out.println("Not printed some error");
		}
	}
}
