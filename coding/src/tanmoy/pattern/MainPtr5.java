//wajpt PRNT FOR 5
// 1 2 3 4 5
// 1 2 3 4
// 1 2 3
// 1 2
// 1
  
package tanmoy.pattern;
import java.util.Scanner;
class MainPtr5
{
 public static void main(String arg[])
  {
    Scanner s1=new Scanner(System.in);
    System.out.println("Enter your number");
    int t= s1.nextInt();
    for(int i=t; i>=1; i--)
    {
      for(int j=1; j<=i; j++)
    {
        System.out.print(j+" ");
     }
    System.out.println();
   }
  }
}