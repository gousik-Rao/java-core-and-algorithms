package KunalAssignment;

public class Primes {

	public static void main(String[] args) {
		Primes pr = new Primes();
		
		System.out.println(pr.isPrime(2));
	}
	
	boolean isPrime(int n){
		
		int count = 0;
		for(int idx = 1; idx * idx <= n; idx++) {
			if(n % idx == 0) {
				count++;
				if(n / idx != idx) {
					count ++;
				}
			}
				
		}
		return count == 2;
	}
}
