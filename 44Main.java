class MyEx extends Exception{
 MyEx(String s){ super(s); }
}
class Main{
 public static void main(String[] args){
  try{
   throw new MyEx("Invalid");
  }catch(Exception e){
   System.out.println(e);
  }
 }
}