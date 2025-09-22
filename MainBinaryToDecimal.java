import java.util.Scanner;
class MainBinaryToDecimal
{
public static void main(String[]args)
{
 Scanner sc=new Scanner(System.in);
 System.out.println("enter the number:");
 int n=sc.nextInt();
long bd= binaryToDecimal(n);
System.out.println("Decimal no is:"+bd);
}

public static long binaryToDecimal(long n)
{
 
 int count=0;
 long dec=0;
 while(n>0)
  {
 long rem=n%10;
 dec=dec+rem*pow(2,count);
 n=n/10;
 count++;
  }
  return dec;
}

public static int pow(int n,int p)
{
 int pow=1;
 while(p>0)
  {
 pow=pow*n;
 p--;
  }
 return pow;
}



}
