import java.util.Scanner;
class mainswitch_eo{
public static void main(String[]args)
{
 System.out.println("enter the values:");
 Scanner eo=new Scanner(System.in);
 int n=eo.nextInt();
 switch(n%2)
{
 case 0:System.out.println(n+" is even");
        break;
 case 1:System.out.println(n+" is odd");
         break;
}
}
}