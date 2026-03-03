package pack.Heaps;

public class Main {

	public static void main(String[] args) throws Exception {
		Heap<Integer> heap = new Heap<>();
		
		heap.insert(78);
		heap.insert(88);
		heap.insert(68);
		heap.insert(58);
		heap.insert(28);
		
		System.out.println(heap.heapSort());
	}
}
