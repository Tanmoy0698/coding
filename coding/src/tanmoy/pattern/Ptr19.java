// A
// B A
// C B A
// D C B A 
// E D C B A


package tanmoy.pattern;
import java.util.Scanner;
class Ptr19
{
  
  public static void main(String arg[])
  {
   Scanner s=new Scanner(System.in);
   System.out.println("Enter your number");
   int n= s.nextInt();
   int p=64;
   for(int i=1; i<=n; i++)
    {
      for(int j=i; j>=1; j--)
       {
         
         System.out.print((char) (p+j) + " ");
        
        }
     System.out.println();
   }
}
}