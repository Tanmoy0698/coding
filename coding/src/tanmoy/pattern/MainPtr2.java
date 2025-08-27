//WAJPT TO PRINT== FOR 3
// *
// **
// ***
package tanmoy.pattern;
import java.util.Scanner;
class MainPtr2
{
 public static void main(String arg[])
  {
    Scanner s1=new Scanner(System.in);
    System.out.println("Enter your number");
    int t= s1.nextInt();
    for(int j=1; j<=t; j++)
    {
      for(int i=1; i<=j; i++)
    {
        System.out.print("*");
     }
    System.out.println();
   }
  }
} 