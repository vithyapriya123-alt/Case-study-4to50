class Main{
 public static void main(String[] args){
  int a[]={1,2,2,3};
  for(int i=0;i<a.length;i++){
   int count=1;
   boolean done=false;
   for(int j=0;j<i;j++)
    if(a[i]==a[j]) done=true;
   if(done) continue;
   for(int j=i+1;j<a.length;j++)
    if(a[i]==a[j]) count++;
   System.out.println(a[i]+" : "+count);
  }
 }
}