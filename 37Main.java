class Data{
 private int x;
 void set(int a){ x=a; }
 int get(){ return x; }
}
class Main{
 public static void main(String[] args){
  Data d=new Data();
  d.set(10);
  System.out.println(d.get());
 }
}