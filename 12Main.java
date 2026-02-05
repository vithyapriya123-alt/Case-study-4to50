class Main{
 public static void main(String[] args){
  String s="java";
  int v=0;
  for(int i=0;i<s.length();i++)
   if("aeiou".indexOf(s.charAt(i))!=-1) v++;
  System.out.println(v);
 }
}