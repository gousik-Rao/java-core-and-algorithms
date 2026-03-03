package pack.Practice;

import java.util.Scanner;

public class KaprekarNumber {
	public static void main(String[] args) {
		KaprekarNumber kn = new KaprekarNumber();
		Scanner s = new Scanner(System.in);
		int num = s.nextInt();
		if(kn.isKaprekar(num)) {
			System.out.println(num + " is a Kaprekar number");
		}else { System.out.println(num + " is not a Kaprekar number"); }
		
		s.close();
	}
	
	Boolean isKaprekar(int num) {
		Integer sqr = (int)Math.pow(num, 2);
		String s = String.valueOf(sqr);
		for(int i = 1; i < s.length(); i++) {
			String left = s.substring(0, i);
			String right = s.substring(i);
			
			Integer leftNum = Integer.parseInt(left);
			Integer rightNum = Integer.parseInt(right);
			
			if(rightNum != 0 && leftNum + rightNum == num) {
				return true;
			}
		}
		return false;
	}
}
