interface Pay{
 void pay();
}
class GPay implements Pay{
 public void pay(){ System.out.println("GPay"); }
}
class PhonePe implements Pay{
 public void pay(){ System.out.println("PhonePe"); }
}
class Main{
 public static void main(String[] args){
  Pay p=new GPay();
  p.pay();
 }
}