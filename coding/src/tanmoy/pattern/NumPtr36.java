//         1
//       2 1 2
//     3 2 1 2 3
//   4 3 2 1 2 3 4 
// 5 4 3 2 1 2 3 4 5

package tanmoy.pattern;
import java.util.Scanner;
class NumPtr36
{
 public static void main(String arg[])
  {
   Scanner sc=new Scanner(System.in);
    System.out.println("Enter number of rows");
    int n=sc.nextInt();
    for(int i=1; i<=n; i++)
     {
       for(int j=1; j<=n-i; j++)
        {
          System.out.print("  ");
         }
         int p=i;
        for(int k=1; k<=2*i-1; k++)
        {
         System.out.print(p+" ");
          if(k<i)
           p--;
          else
           p++;
         }
        
        System.out.println();
       }
  }
}

