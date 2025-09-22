import java.util.Scanner;
class Mainevenodd_Wh
{
public static void main(String[]args)
{
Scanner sc=new Scanner(System.in);
 System.out.print("Enter the value of n: ");
 int n=sc.nextInt();
 int eSum=0, oSum=0;
 while(n>0)
{
  if(n%2==0)
  eSum=eSum+n;
  else
  oSum=oSum+n;
n--;
}
 System.out.println("sum of even numbers:"+eSum);
 System.out.println("sum of odd numbers:"+oSum);
}
}