// 1 0 1 0 1
// 1 0 1 0 1
// 1 0 1 0 1
// 1 0 1 0 1
// 1 0 1 0 1

package tanmoy.pattern;
import java.util.Scanner;
class Ptr7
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
        System.out.print((j%2)+" ");
     }
    System.out.println();
   }
  }
}