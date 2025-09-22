import java.util.Scanner;
class PrimeOrNot
{
public static void main(String[]args)
{
Scanner sc=new Scanner(System.in);
System.out.println("enter the number n:");
int n=sc.nextInt();
int count=0;
for(int i=1;i<=n;i++)
{
 if(n%i==0)
  {
     count++;
  }
}

if(count==2)
{
 System.out.println("is prime num");
}
 else{
  System.out.println("not a prime num");
}
}
}