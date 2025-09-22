import java.util.Scanner;
class MainMultiple_for{
public static void main(String[]args)
{
 Scanner sc=new Scanner(System.in);
 System.out.println("enter the number n:");
int n=sc.nextInt();
for(int i=1;i<=n/2;i++)
{
 if(i%n==0)
 Sum=Sum+i;
}
if(n==Sum)
 System.out.println("is a perfect number");
}
}