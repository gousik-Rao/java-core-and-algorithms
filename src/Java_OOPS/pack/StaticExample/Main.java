package pack.StaticExample;

import java.util.Arrays;

@SuppressWarnings("unused")
public class Main {
	
	static int[] twoSum(int[] A, int target) {
	    // add your logic here

		int[] result = new int[2];
		outer:
		for(int idx = 0; idx < A.length; idx++){
			int temp = A[idx];
			for(int jdx = idx + 1; jdx < A.length; jdx++){
				if(temp + A[jdx] == target){
					result[0] = idx;
					result[1] = jdx;
					break outer;
				}
			}
		}
		return result;
	}
	
	static String longestCommonPrefix(String[] str) {
	    // add your logic here
		
		if(str.length <= 1){
			return "";
		}
		String first = str[0];
		StringBuilder result = new StringBuilder();
		for(int idx = 1; idx < str.length; idx++){
			int one = 0;
			result = new StringBuilder();
			while(one < first.length() && one < str[idx].length() 
					&& first.charAt(one) == str[idx].charAt(one)){
				if(first.isEmpty()) {
					break;
				}
				result.append(first.charAt(one));
				one++;
			}
			first = result.toString();
			
		}
		return result.toString();
	}
	
	public static void main(String[] pqrs) {
//		int[] result = twoSum(new int[] {2, 4, 2, 3, 2}, 7);
//		for(int res : result) {
//			System.out.print(res + " ");
//		}
		
		System.out.println(longestCommonPrefix(new String[] {"helloworld", "he", "ll", "hello"}));
	}
//	This is also possible
//	static {
//		Human gousik=new Human(29,"Gousik Rao",35000,false);
//		System.out.println(Human.population);
//		
//		Human rahul=new Human(51,"Rahul",65000,true);
//		System.out.println(Human.population);
//		Main funn = new Main();
//	       funn.fun2();
//	       fun();
//	}

    // this is not dependent on objects
    static void fun() {
//      greeting(); // you cant use this because it requires an instance
//      but the function you are using it in does not depend on instances

//      you cannot access non static stuff without referencing their instances inside
//      a static context
    	
        // hence, here I am referencing it
        Main obj = new Main();
        obj.greeting();
    }

    void fun2() {
        greeting();
        fun();
    }

    // we know that something which is not static, belongs to an object
    void greeting() {
//        fun();
        System.out.println("Hello world");
    }
}