// 5
// 4 5
// 3 4 5
// 2 3 4 5
// 1 2 3 4 5
package tanmoy.pattern;
import java.util.Scanner;
class Ptr9
{
  public static void main(String arg[])
  {
   Scanner s=new Scanner(System.in);
   System.out.println("Enter your number");
   int n= s.nextInt();
   for(int i=n; i>=1; i--)
    {
      for(int j=i; j<=n; j++)
       {
         System.out.print(j+ " ");
        }
     System.out.println();
   }
}
}