// 1
// 1 * 2
// 1 * 2 * 3
// 1 * 2 * 3 * 4
// 1 * 2 * 3 * 4 * 5



package tanmoy.pattern;
import java.util.Scanner;
class Ptr27
{
  
  public static void main(String arg[])
  {
   Scanner s=new Scanner(System.in);
   System.out.println("Enter your number");
   int n= s.nextInt();
   
   for(int i=1; i<=n; i++)
    {
     
      for(int j=1; j<=i; j++)
       {
        
         System.out.print(j+ " ");
         if(j<i){
         System.out.print("* "); }// if here we print "* " then above we have to give "  " (2 spaces);  if here we print "*" then above we have to give " " (1 space only).
        }
     System.out.println();
   }
}
}       