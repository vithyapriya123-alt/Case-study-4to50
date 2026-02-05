class A extends Thread{
 public void run(){
  System.out.println("Thread Running");
 }
}
class Main{
 public static void main(String[] args){
  A t=new A();
  t.start();
 }
}