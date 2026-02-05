class A extends Thread{
 public void run(){ System.out.println("Thread A"); }
}
class B extends Thread{
 public void run(){ System.out.println("Thread B"); }
}
class Main{
 public static void main(String[] args){
  new A().start();
  new B().start();
 }
}