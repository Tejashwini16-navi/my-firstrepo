import java.util.Scanner;
class mainevodd{
public static void main(String[]args)
{
 System.out.println("enter the values:");
 Scanner eo=new Scanner(System.in);
 int n=eo.nextInt();
 if(n/2*2==n)
System.out.println(n+" is even");
   else
System.out.println(n+" is odd");
}
}