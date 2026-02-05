class Main{
 public static void main(String[] args){
  int n=121, r, rev=0, t=n;
  while(n>0){
   r=n%10;
   rev=rev*10+r;
   n/=10;
  }
  if(t==rev) System.out.println("Valid");
  else System.out.println("Invalid");
 }
}