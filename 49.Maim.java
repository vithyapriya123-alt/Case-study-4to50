class A extends Thread{
 public void run(){ System.out.println("A"); }
}
class B extends Thread{
 public void run(){ System.out.println("B"); }
}
class Main{
 public static void main(String[] args){
  A t1=new A();
  B t2=new B();
  t1.setPriority(10);
  t2.setPriority(1);
  t1.start();
  t2.start();
 }
}