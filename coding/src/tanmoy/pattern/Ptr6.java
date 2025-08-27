// 1 2 3 4 5
// 1 2 3 4 5
// 1 2 3 4 5
// 1 2 3 4 5
// 1 2 3 4 5
package tanmoy.pattern;
import java.util.Scanner;
class Ptr6
{
 public static void main(String arg[])
  {
    Scanner s1=new Scanner(System.in);
    System.out.println("Enter your number");
    int n= s1.nextInt();
    for(int i=1; i<=n; i++)
    {
      for(int j=1; j<=n; j++)
    {
        System.out.print(j+" ");
     }
    System.out.println();
   }
  }
}