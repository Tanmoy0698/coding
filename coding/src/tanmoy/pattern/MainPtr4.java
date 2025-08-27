//WAJPT TO PRINT FOR USER ENTERED NUMBER 5
// 5 4 3 2 1
// 4 3 2 1
// 3 2 1
// 2 1
// 1
package tanmoy.pattern;
import java.util.Scanner;
class MainPtr4
{
 public static void main(String arg[])
  {
    Scanner s1=new Scanner(System.in);
    System.out.println("Enter your number");
    int t= s1.nextInt();
    for(int i=t; i>=1; i--)
    {
      for(int j=i; j>=1; j--)
    {
        System.out.print(j+" ");
     }
    System.out.println();
   }
  }
}




