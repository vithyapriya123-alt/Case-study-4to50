abstract class Shape{
 abstract void area();
}
class Square extends Shape{
 void area(){ System.out.println(4*4); }
}
class Main{
 public static void main(String[] args){
  Shape s=new Square();
  s.area();
 }
}