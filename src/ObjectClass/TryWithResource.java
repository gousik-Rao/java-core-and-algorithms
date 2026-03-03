package pack.FullStack.Advanced.ObjectClass;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class TryWithResource {
	public static void main(String[] args) throws IOException{
		
		File f = new File("/home/pc/Desktop/Java_File_Handling/Folder1/File2.txt");
		try {
			f.createNewFile();
		} catch (IOException e) {
			// TODO
			e.printStackTrace();
		} // To create a file
		
		try(FileWriter fw = new FileWriter(f);){
//			To use try-with-resource the resource need to be implemented from the AutoCloseable
			fw.write("Try with Resource\n"); // To write to the file
//			fw.close(); // This is not needed when we use try-with-resource
			
//			int a = 10/0;
		}	
		
		f.delete();
	}
}
