//          1
//        1 * 2
//      1 * 2 * 3
//    1 * 2 * 3 * 4
//  1 * 2 * 3 * 4 * 5


package tanmoy.pattern;
import java.util.Scanner;
class SNPtr30
{
  public static void main(String arg[])
   {
     Scanner sc =new Scanner(System.in);
     System.out.println("Enter the number of rows");
     int n=sc.nextInt();
     for(int i =1; i<=n; i++)
     {
       for(int j=1; j<=n-i; j++)
       {
         System.out.print("  ");
        }
       for(int k=1; k<=i ; k++)
       {
        System.out.print(k+" ");
        if(k<i)
         {
           System.out.print("* ");
         }
       }
      System.out.println();
     }
  }
}
  
