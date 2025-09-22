import java.util.Scanner;
class MainTwo{
public static void main(String[]args)
{
 Scanner sc=new Scanner(System.in);
 System.out.println("enter the number n:");
 int n=sc.nextInt();
 int Sum6
=0;
 for( int i=1;i<=n/2;i++)
  {
   if(n%i==0)
    Sum=Sum+i;
   }
if(n==Sum)
System.out.println(n+"is a perfect number");
else
System.out.println(n+"is not a perfect number");
}
}