package pack.Collections.Queues;

public class Main {

	public static void main(String[] args) throws Exception {
//		CustomQue que = new CustomQue();
//		
//		que.insert(20);
//		que.insert(45);
//		que.insert(90);
//		que.insert(83);
//		que.insert(59);
//		que.insert(18);
//		
//		que.display();
//		
//		System.out.println(que.remove());
//		
//		que.display();
		
		CircularQueue cr = new CircularQueue();
		
		cr.insert(34);
		cr.insert(45);
		cr.insert(90);
		cr.insert(83);
		cr.insert(59);
		
		cr.display();
		
		System.out.println(cr.remove());
		
		cr.display();
		
		cr.insert(100);
		
		cr.display();
	}
}
