package pack.FullStack.Advanced.Collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;

@SuppressWarnings({"rawtypes", "unchecked"})
public class CollectionTask1 implements Comparator<Task2>{
	Task2 t2;
	CollectionTask1(){
		this.t2 = new Task2();
	}
	public static void main(String[] args) {
		CollectionTask1 ct = new CollectionTask1();
		ct.task1();
		
		ct.task2();
	}
//	Task 1
	void task1() {
		ArrayList<Task1> task1 = new ArrayList<>();
		task1.add(new Task1(1, "Asprin", 10000, "Medicine Head"));
		task1.add(new Task1(3, "Morphine", 56000, "Entertainment Head"));
		task1.add(new Task1(5, "Dopamine", 89000, "Motivational Head"));
		task1.add(new Task1(4, "Endomorphine", 70000, "Excitment Head"));
		task1.add(new Task1(2, "Melanin", 75000, "Skin Pigment Head"));
		
		HashMap<Integer, Task1> hash = new HashMap<>();
		for(Task1 t : task1) {
			Integer set = t.id;
			hash.put(set, t);
		}
		System.out.println("ArrayList: \n" + task1);
		System.out.println("HashMap: \n" + hash);
	}
//	Task 2
	void task2() {
		ArrayList<Task2> task2 = new ArrayList<>();
		task2.add(new Task2(30, "Rohan"));
		task2.add(new Task2(55, "Doni"));
		task2.add(new Task2(78, "Jason Rai"));
		task2.add(new Task2(21, "Gousik"));
		task2.add(new Task2(60, "Roster"));
		task2.add(new Task2(99, "Subin"));
		task2.add(new Task2(60, "Awan"));
		
		Collections.sort(task2, new CollectionTask1());
		System.out.println(task2);
		task3(task2);
	}
//	Task 3
	void task3(ArrayList al) {
		ArrayList task3 = new ArrayList<>(al);
		System.out.println("\n" + task3);
	}
	@Override
	public int compare(Task2 o, Task2 t) {
		if(o.score > t.score) {
			return 1;
		}else if(o.score < t.score) {
			return -1;
		}else if(o.score == t.score && o.playerName.compareTo(t.playerName) >= 1) {
			return +1;
		}else if(o.score == t.score && o.playerName.compareTo(t.playerName) <= -1) {
			return -1;
		}else {
			return 0;
		}
	}
}

class Task1{
	Integer id, salary;
	String name, designation;
	
	Task1(Integer id, String name, Integer salary, String designation){
		this.id = id;
		this.name = name;
		this.salary = salary;
		this.designation = designation;
	}
	
	@Override
	public String toString() {
		return "[" + name + ", " + salary + ", " + designation + "]\n";
	}
}

class Task2 {
	Integer score;
	String playerName;
	
	Task2(Integer score, String playerName){
		this.score = score;
		this.playerName = playerName;
	}
	Task2(){}
	@Override
	public String toString() {
		return "Score: " + score + ", Player: " + playerName + "\n";
	}
}
/*
Task 1

ArrayList---id,name,salary,job(1,A,1000,software)

HashMap ----key-id, values - name,salary,job(1, A 1000 software)

Task 2
ArrayList---player name ,score

based on score sort the list in descending order
if score is same ,name should be in alphabetical order.

   mansoor --80
   arun---70
   uma--80
   divya---80
   
   divya---80
   mansoor --80
   uma--80
   arun---70
   
Task 3
create an ArrayList
  al={4,2,1,6,7};
 
copy the ArrayList without using add,addAll,....,set 
  al2={4,2,1,6,7};
*/