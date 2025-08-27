//diff b/w print and println;
//WAJPT PRINT "*"  FOR USER ENTERED NUMBER TIME IN A ROW AND THAT nUMBER OF COLOUM
package tanmoy.pattern;
import java.util.Scanner;
class MainPtr1
{
 public static void main(String arg[])
  {
    Scanner s1=new Scanner(System.in);
    System.out.println("Enter your number");
    int t= s1.nextInt();
    for(int j=1; j<=t; j++)
    {
      for(int i=1; i<=t; i++)
    {
        System.out.print("*");
     }
    System.out.println();
   }
  }
} 