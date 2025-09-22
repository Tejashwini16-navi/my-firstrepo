import java.util.Scanner;
class MainPrime{
public static void main(String[]args)
{
 Scanner sc=new Scanner(System.in);
 System.out.println("enter the prime number n:");
int n=sc.nextInt();
int count=2;
 for(int i=1;i<=n;i++)
 {
  if(n%i==0)
  count++;
}
System.out.println(count+":is a prime number");
}

}