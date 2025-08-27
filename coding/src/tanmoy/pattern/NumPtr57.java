// for n=5;
//         5
//       4 5
//     3 4 5
//   2 3 4 5
// 1 2 3 4 5
package tanmoy.pattern;
import java.util.Scanner;
class NumPtr57
{
 public static void main(String arg[])
  { 
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter number of rows");
    int n=sc.nextInt();
    for(int i=n; i>=1; i--)
     {
       for(int j=1; j<=i; j++)
        {
           System.out.print("  "); 
         } 
        for(int j=i;j<=n; j++)
         {
          System.out.print(j+" ");
           } 
      System.out.println();
     }
   }
}