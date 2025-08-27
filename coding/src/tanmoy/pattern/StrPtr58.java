// for String "RAGHU"
// R
// R A
// R A G
// R A G H
// R A G H U
package tanmoy.pattern;
import java.util.Scanner;
class StrPtr58
{
 public static void main(String arg[])
  { 
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter number of rows");
    String st=sc.next();
    for(int i=0; i<st.length(); i++)
     {
        for(int j=0;j<=i; j++)
         {
          System.out.print(st.charAt(j) +" ");
           }
      System.out.println();
     }
   }
}