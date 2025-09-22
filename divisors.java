import java.util.Scanner;
class divisors{
public static void main(String[]args)
{
 Scanner sc=new Scanner(System.in);
System.out.println("enter value of l:");
 int m=sc.nextInt();
 int n=sc.nextInt();
for(int i=m;i<=n;i++)
{
 if(m%i==0 && n%i==0)
 System.out.println(i);
}
}
}
