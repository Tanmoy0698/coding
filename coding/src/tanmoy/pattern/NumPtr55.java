// for n=7;
// 1 2 3 4 3 2 1
//   2 3 4 3 2
//     3 4 3
//       4
//     3 4 3
//   2 3 4 3 2
// 1 2 3 4 3 2 1

package tanmoy.pattern;
import java.util.Scanner;
class NumPtr55 
{
 public static void main(String arg[])
  { 
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter number of rows");
    int n=sc.nextInt();
    int sp=0, st=n;
    for(int i=1; i<=n; i++)
     {
       for(int j=1; j<=sp; j++)
        {
           System.out.print("  "); 
         } int p=sp+1;
        for(int j=1;j<=st; j++)
         {
          System.out.print(p+" ");
           if(j<=st/2)
            p++;
           else
            p--;
           } 
         if(i<=n/2)
         {
           sp++;
           st=st-2;
          }
         else
          {
            sp--;
            st=st+2;
           }
      System.out.println();
     }
   }
}