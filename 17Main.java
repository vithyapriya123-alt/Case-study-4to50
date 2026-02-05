class Main{
 public static void main(String[] args){
  int a[]={5,2,8,1};
  int s=a[0],ss=a[1];
  for(int i=0;i<a.length;i++){
   if(a[i]<s){ ss=s; s=a[i]; }
   else if(a[i]<ss && a[i]!=s) ss=a[i];
  }
  System.out.println(s+" "+ss);
 }
}