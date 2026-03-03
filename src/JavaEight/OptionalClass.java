package pack.FullStack.BasicAdvance.JavaEight;

import java.util.Optional;

public class OptionalClass {
	public static void main(String[] args) {
		String[] tg = new String[5];
		
		tg[0] = "Australia";
		tg[1] = "India";
		tg[2] = "New Zealand";
		tg[3] = "South Africa";
		tg[4] = "England";
		
		Optional<String> opt = Optional.ofNullable(tg[3]);
		
		if(opt.isPresent()) {
			System.out.println(tg[2]);
		}else {
			System.out.println("Element not present");
		}
		
	}
}
