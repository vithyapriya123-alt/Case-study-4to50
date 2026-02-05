class College{
 void name(){ System.out.println("College"); }
}
class Department extends College{
 void dept(){ System.out.println("Department"); }
}
class Student extends Department{
 void study(){ System.out.println("Student"); }
}
class Main{
 public static void main(String[] args){
  Student s=new Student();
  s.name(); s.dept(); s.study();
 }
}