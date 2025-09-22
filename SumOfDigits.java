import java.util.Scanner;
class SumOfDigits{
public static void main(String[]args)
{
  Scanner sc=new Scanner(System.in);
  System.out.println("enter the value of n:");
  int n=sc.nextInt();
  int sd=getSumOfDigits(n);
 System.out.println("Sum Of Digits of "+n+"is:"+sd);
}
static int getSumOfDigits(int x)
{
 int Sum=0;
 while(x!=0)
    {
      Sum=Sum+x%10; //int d=x%10 
      x=x/10;
    }

     return Sum;
}
}