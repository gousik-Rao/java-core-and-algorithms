package pack.StaticExample;

//this is a demo to show initialisation of static variables
public class StaticBlock {
 static int a = 4;
 static int b;

 // will only run once, when the first obj is created i.e. when the class is loaded for the first time
 static {
     System.out.println("I am a static block");
     b = a * 5;
 }

 public static void main(String[] args) {
     System.out.println(StaticBlock.a + " " + StaticBlock.b);

     b += 3;

     System.out.println(StaticBlock.a + " " + StaticBlock.b);

     System.out.println(StaticBlock.a + " " + StaticBlock.b);
 }

}