class Test{
 void add(int a,int b){ System.out.println(a+b); }
 void add(int a,int b,int c){ System.out.println(a+b+c); }
}
class Main{
 public static void main(String[] args){
  Test t=new Test();
  t.add(2,3);
  t.add(1,2,3);
 }
}