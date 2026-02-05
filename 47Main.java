class A implements Runnable{
 public void run(){
  System.out.println("Runnable Thread");
 }
}
class Main{
 public static void main(String[] args){
  Thread t=new Thread(new A());
  t.start();
 }
}