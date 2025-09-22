import java.util.Scanner;
class Prime{
public static void main(String[]args)
{
  Scanner sc=new Scanner(System.in);
  System.out.println("enter the value of n:");
  int n=sc.nextInt();
  boolean result=isPrime(n);
  System.out.println("Given number is"+n+"prime :"+result);
}
static boolean isPrime(int n)
{
 int factor=0;
 for(int i=1;i<=n;i++)
 	{
 	 if(n%i==0)
 	{
	 factor++;	
	}

	}

 return factor==2;
}
}