//FOR STRING = "RAJU";
// R
// A A
// J J J 
// U U U U
package tanmoy.pattern;
import java.util.Scanner;
class  StrPtr59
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
          System.out.print(st.charAt(i) +" ");
           }
      System.out.println();
     }
   }
}