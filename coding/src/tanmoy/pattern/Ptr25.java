// 1
// 0 1
// 0 1 0
// 1 0 1 0
// 1 0 1 0 1

package tanmoy.pattern;
import java.util.Scanner;
class Ptr25
{
  
  public static void main(String arg[])
  {
   Scanner s=new Scanner(System.in);
   System.out.println("Enter your number");
   int n= s.nextInt();
   int k=1;
   for(int i=1; i<=n; i++)
    {
      int num=i;
      for(int j=1; j<=i; j++)
       {
         System.out.print(k%2 + " ");
          k++;
         
        }
     System.out.println();
   }
}
}