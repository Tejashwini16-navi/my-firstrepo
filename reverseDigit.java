import java.util.Scanner;
class reverseDigit{
public static void main(String[]args)
{
  Scanner sc=new Scanner(System.in);
  System.out.println("enter the value of n:");
  int n=sc.nextInt();
  int result=reverseDigit(n);
 System.out.println("reverse of " +n+ "is:"+result);
}

  static int reverseDigit(int n)
  {
    int reverse=0;
    while(n!=0)
   	 {
	int d=n%10;
        reverse=reverse*10+d;
         n=n/10;

	 }
      return reverse;
  }
}