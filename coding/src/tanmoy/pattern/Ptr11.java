// 1
// 0 0
// 1 1 1
// 0 0 0 0 
// 1 1 1 1 1


package tanmoy.pattern;
import java.util.Scanner;
class Ptr11
{
  
  public static void main(String arg[])
  {
   Scanner s=new Scanner(System.in);
   System.out.println("Enter your number");
   int n= s.nextInt();
   int p=1;
   for(int i=n; i>=1; i--)
    {
      for(int j=n; j>=i; j--)
       {
         
         System.out.print(i%2 + " ");
         p++;
        }
     System.out.println();
   }
}
}