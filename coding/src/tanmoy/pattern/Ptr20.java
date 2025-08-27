// 1 
// 2 1
// 3 2 1
// 4 3 2 1
// 5 4 3 2 1


package tanmoy.pattern;
import java.util.Scanner;
class Ptr20
{
  
  public static void main(String arg[])
  {
   Scanner s=new Scanner(System.in);
   System.out.println("Enter your number");
   int n= s.nextInt();
   
   for(int i=1; i<=n; i++)
    {
      for(int j=i; j>=1; j--)
       {
         
         System.out.print(j + " ");
        
        }
     System.out.println();
   }
}
}