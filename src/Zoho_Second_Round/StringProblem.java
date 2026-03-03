import java.util.Scanner;
// 3[a]2[bc] ---> aaabcbc, 3[a2[c]] ---> accaccacc, 2[abc]3[cd]ef ---> abcabccdcdcdef
public class StringProblem {
	Scanner s = new Scanner(System.in);
	
	public static void main(String[] hdgf) {
		StringProblem sp = new StringProblem();
		
		sp.decode();
	}
	
//	To decode the given string
	public void decode() {
		
		String str = s.next();
		
		
		for(int i=0; i < str.charAt(0); i++) {
			System.out.print(str.charAt(2));
		}
		for(int j = 0; j < str.charAt(4); j++) {
			System.out.print(str.charAt(6)+""+str.charAt(7));
		}
	}
	
	
	
	
//	 To find the shortest path to form the string ZOHO
	public void shortestPathFinder() {
			
	}



	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
