class Main{
 public static void main(String[] args){
  String s="Java is very easy";
  String[] w=s.split(" ");
  String max=w[0];
  for(int i=1;i<w.length;i++)
   if(w[i].length()>max.length())
    max=w[i];
  System.out.println(max);
 }
}