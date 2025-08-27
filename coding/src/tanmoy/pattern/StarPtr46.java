// for n=7;
//      *
//    *    *
//  *        *
//*            *
//  *        *
//    *    *
//      *

package tanmoy.pattern;
import java.util.Scanner;
class StarPtr46
{
 public static void main(String arg[])
  {
   Scanner sc=new Scanner(System.in);
    System.out.println("Enter number of rows");
    int n=sc.nextInt();
    int sp=n/2, st=1;
    for(int i=1; i<=n; i++)
     {
       for(int j=1; j<=sp; j++)
        {
          System.out.print("  ");
         }
       
        for(int k=1; k<=st; k++)
        {
         if(k==1 || k==st)
         System.out.print("* ");
         else
          System.out.print("  ");
         }
          if(i<=n/2)
          { sp--;
           st=st+2;}
          else
          {sp++;
          st=st-2;}
         
        
        System.out.println();
       }
 }  
}

