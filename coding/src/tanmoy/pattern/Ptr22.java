//         *           |    *      
//       * *           |    
//     * * *           |     
//   * * * *           |
// * * * * *           |

package tanmoy.pattern;
import java.util.Scanner;
class Ptr22
{
  
  public static void main(String arg[])
  {
   Scanner s=new Scanner(System.in);
   System.out.println("Enter your number");
   int n= s.nextInt();
   
   for(int i=1; i<=n; i++)
    {
      for(int j=i; j<=n-1; j++)
       {
         System.out.print("  ");
        }
       for(int j=1; j<=i; j++)
       {
         System.out.print("* ");
        }
     System.out.println();
   }
}
}