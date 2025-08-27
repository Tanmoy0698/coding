// 1
// 2 6
// 3 7 10
// 4 8 11 13
// 5 9 12 14 15

package tanmoy.pattern;
import java.util.Scanner;
class Ptr15
{
  
  public static void main(String arg[])
  {
   Scanner s=new Scanner(System.in);
   System.out.println("Enter your number");
   int n= s.nextInt();
   
   for(int i=1; i<=n; i++)
    {
      int num=i;
      for(int j=1; j<=i; j++)
       {
        
         System.out.print(num + " ");
        num =num+n-j;
        }
     System.out.println();
   }
}
}