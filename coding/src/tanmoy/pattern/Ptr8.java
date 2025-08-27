// 5 5 5 5 5
// 4 4 4 4 
// 3 3 3
// 2 2
// 1
package tanmoy.pattern;
import java.util.Scanner;
class Ptr8
{
  public static void main(String arg[])
  {
   Scanner s=new Scanner(System.in);
   System.out.println("Enter your number");
   int n= s.nextInt();
   for(int i=n; i>=1; i--)
    {
      for(int j=i; j>=1; j--)
       {
         System.out.print(i+ " ");
        }
     System.out.println();
   }
}
}
