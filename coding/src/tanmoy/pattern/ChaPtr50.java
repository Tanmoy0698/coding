//for n=7;

//       A
//     B A B 
//   C B A B C
// D C B A B C D
//   C B A B C
//     B A B
//       A


package tanmoy.pattern;
import java.util.Scanner;
class ChaPtr50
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
     
        int p=st/2+1;
        for(int k=1; k<=st; k++)
        {
         System.out.print((char) (64+p)+" ");
          if(k<=st/2)
            p--;
          else
            p++;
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
