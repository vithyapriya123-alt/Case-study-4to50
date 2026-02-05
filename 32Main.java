class Test{
 Test(){ System.out.println("No arg"); }
 Test(int a){ System.out.println(a); }
}
class Main{
 public static void main(String[] args){
  new Test();
  new Test(10);
 }
}