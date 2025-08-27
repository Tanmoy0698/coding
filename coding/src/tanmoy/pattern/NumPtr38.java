//         1
//       1 0
//     1 0 1
//   1 0 1 0
// 1 0 1 0 1
 

package tanmoy.pattern;
import java.util.Scanner;
class NumPtr38
{
 public static void main(String arg[])
  {
   Scanner sc=new Scanner(System.in);
    System.out.println("Enter number of rows");
    int n=sc.nextInt();
    int p=1;
    for(int i=1; i<=n; i++)
     {
       for(int j=1; j<=n-i; j++)
        {
          System.out.print("  ");
         }
        for(int k=1; k<=i; k++)
        {
         System.out.print(k%2 +" ");
        p++;
         } 
        System.out.println();
       }
  }
}
