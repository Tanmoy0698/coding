//         1
//       0 1 0
//     1 0 1 0 1
//   0 1 0 1 0 1 0
// 1 0 1 0 1 0 1 0 1



package tanmoy.pattern;
import java.util.Scanner;
class NumPtr35
{
  public static void main(String arg[])
   {
     Scanner sc =new Scanner(System.in);
     System.out.println("Enter the number of rows");
     int n=sc.nextInt();
     for(int i=1; i<=n; i++)
     {
       for(int j=1; j<=n-i; j++)
       {
         System.out.print("  ");
        }
       for(int k=0; k<=2*i-2 ; k++)
       {
        System.out.print((i+k)%2+" ");
       }
      System.out.println();
     }
  }
} 
