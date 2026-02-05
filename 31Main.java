class SI{
 int p=1000,r=5,t=2;
 void calc(){
  System.out.println((p*r*t)/100);
 }
}
class Main{
 public static void main(String[] args){
  SI s=new SI();
  s.calc();
 }
}