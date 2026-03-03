package pack.FullStack.Advanced.Strings;

import java.util.ArrayList;

public class OneIT {

	@SuppressWarnings("unused")
	public static void main(String[] args) {
		System.out.println(getUserName("paul", null));
		String test = "The fox, on the log";
		String tet = test.toLowerCase();
        String[] reg = test.split(" ");
        String result = "";
        int count = 1;
        for(int i = 0; i < reg.length; i++){
            for(int j = i + 1; j < reg.length; j++){
                if(reg[i].equals(reg[j])){
                    count++;
                }
            }
            String sillyResult = reg[i] + "," + count;
            result.concat("\n" +sillyResult);
        }
		
		
		
		ArrayList<String> list =new  ArrayList<String>();
		for(String ch : args) {
			ch.split(" ");
			list.add(ch);
		}
		for(int i = 0; i < args.length; i++){
            for(int j = i + 1; j < args.length; j++){
                if(list.get(i) == list.get(j)){
                    list.remove(i);
                }
            }
        }
		
	}
	    public static String getUserName (String firstName, String lastName) {
	        // return the user name as LastName, FirstName e.g. Smith, John
	        
	        if(lastName == null){
	            return firstName;
	        }else{
	            return capitaliseFirstLetter(lastName) + ", " + capitaliseFirstLetter(firstName);
	        }
	    }
	    
	    
	    public static String capitaliseFirstLetter (String s) {
	        if (s == null || s.length() < 1) {
	            return s;
	        }
	            
	        char[] chars = s.toCharArray();
	        
	        chars[0] = Character.toUpperCase(chars[0]);
	        
	        
	        return String.valueOf(chars);
	    }  
	    
	    
	    public static int addSubtractPairwise (int[] arr) {
            int total = 0;
            boolean choice = true; // For alternative
            for(int i = 0; i < arr.length; i += 2){
                int val = i + 1 < arr.length ? arr[i + 1] : 1;
                
                if(choice){
                    total += arr[i] * val;
                }else{
                    total -= arr[i] * val;
                }
                choice = !(choice);
            }
            return total;
            // return result
       }
	    
	
}
