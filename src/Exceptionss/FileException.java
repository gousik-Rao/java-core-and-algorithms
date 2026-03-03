package pack.FullStack.BasicAdvance.Exceptionss;

import java.io.*;

public class FileException {
	public static void main(String[] agr) throws IOException{
		
//		File f = new File("/home/pc/abc.txt");

//		try {
//			FileReader fr = new FileReader("/home/pc/abc.txt");
//
//			FileWriter fw = new FileWriter(f);
//			fw.write("Hello Java");
//			fw.append(" How are you\n");
//			
//			fw.close();
//			fr.close();
//			
//			System.out.println("Success");
//		} catch (IOException e) {
//			System.out.println(e);
//		}finally {
//			System.out.println("Finally End");
//		}
		
		FileException fe = new FileException();

		try {
			fe.one();
		}catch(IOException io) {
			System.out.println(io);
		}finally {
			System.out.println("Main Method");
		}
		
	}
	
	
	void one() throws IOException{
		two();
	}
	
	void two() throws IOException{
		three();
	}
	
	void three() throws IOException{
		FileReader f = new FileReader("/home/pc/abcd.txt");
		
		System.out.println("File Read Successfully");
		f.close();
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
