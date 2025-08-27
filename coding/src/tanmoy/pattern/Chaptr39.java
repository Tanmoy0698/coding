//         A
//       A B C 
//     A B C D E
//   A B C D E F G
// A B C D E F G H I

package tanmoy.pattern;
import java.util.Scanner;
class Chaptr39
{
 public static void main(String arg[])
  {
   Scanner sc=new Scanner(System.in);
    System.out.println("Enter number of rows");
    int n=sc.nextInt();
     int p=64;
    for(int i=1; i<=n; i++)
     {
       for(int j=1; j<=n-i; j++)
        {
          System.out.print("  ");
         }
        for(int k=1; k<=2*i-1; k++)
        {
         System.out.print((char) (p+k)+" ");
         
         
         } 
        System.out.println();
       }
  }
}