package pack.Practice.shapes;

public class Main {
	public static void main(String[] arg) {
//		Circle.area(5);
//		Square.area(3);
			
			
//		Configuration instance = Configuration.getInstance("Development");

//		Configuration instance1 = Configuration.getInstance("Running");
//		Configuration instance2 = Configuration.getInstance("Idle");
			
//			
//		System.out.println(instance.getMode());
//		instance.setMode("Pre-Release");
//		Configuration instance2 = Configuration.getInstance("Running");
//		System.out.println("Updated Mode: "+instance2.getMode());
//		instance2.setMode("Testing");
//		Configuration instance3 = Configuration.getInstance("Crash");
//		System.out.println("Second Configuration: "+instance3.getMode());
			
//		Counter im = new Counter();
//		
//		Counter im1 = new Counter();
//		Counter im2 = new Counter();
//		Counter im3 = new Counter();
//			
//		int count = Counter.getCount();
//		System.out.println(im == im1);
		
		AppConfig instance = AppConfig.getInstance("Star Gray", "English");
		AppConfig instance1 = AppConfig.getInstance("Blue","Tamil");
//		instance1.setLanguage("American English");
//		instance.setTheme("Starry Black");
		System.out.println("Theme: "+instance1.getTheme()+" \nLanguage: "+instance.getLanguage());
		System.out.println(instance == instance1);
		
	
	}
		
		// string reverse
//		public String stringReverse(String str) {
//			String reversed = "";
//			for(int i = str.length() - 1; i >= 0; i--) {
//				reversed += str.charAt(i);
//			}
//			
//			return reversed;
//		}
		
		// using stringBuilder class
//		public String stringBuilder(String str /* num for numbers */) {
//			String str = Integer.toString(num);
//			StringBuilder strb = new StringBuilder(str).reverse();
//			String str1 = strb.toString();
//			
//			return str1;
//			
//			return new StringBuilder (str).reverse().toString();
//		}
	

}
