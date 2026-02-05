class Main{
 public static void main(String[] args){
  int a[]={1,2,3};
  int b[]={1,2,3};
  boolean same=true;
  for(int i=0;i<a.length;i++)
   if(a[i]!=b[i]) same=false;
  System.out.println(same);
 }
}