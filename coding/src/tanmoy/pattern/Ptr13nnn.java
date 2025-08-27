// 1
// 0 1
// 0 1 0
// 1 0 1 0
// 1 0 1 0 1

package tanmoy.pattern;
import java.util.Scanner;
class Ptr13nnn
{
  
  public static void main(String arg[])
  {
   Scanner s=new Scanner(System.in);
   System.out.println("Enter your number");
   int n= s.nextInt();
   int p=1;
   for(int i=1; i<=n; i++)
    {
      for(int j=1; j<=i; j++)
       {
         
         System.out.print(p%2 + " ");
         p++;
        }
     System.out.println();
   }
}
}