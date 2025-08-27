// for n=7;

// * * * * * * *
// *     *     *
// *     *     *
// * * * * * * *
// *     *     *
// *     *     *
// * * * * * * *
package tanmoy.pattern;
import java.util.Scanner;
class StarPtr54
{
 public static void main(String arg[])
  { 
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter number of rows");
    int n=sc.nextInt();
    for(int i=1; i<=n; i++)
     {
       for(int j=1; j<=n; j++)
        {
          if(i==1 || i==n|| j==1 || j==n || i==n/2+1|| j==n/2+1)
           System.out.print("* ");
          else
            System.out.print("  ");
         }
      System.out.println();
     }
   }
}