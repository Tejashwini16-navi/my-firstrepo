import java.util.Scanner;
class Mainfact_Wh{
 public static void main(String[]args)
{
 Scanner sc=new Scanner(System.in);
System.out.println("enter the value of n:");
 int n=sc.nextInt();
 int fact=1;
 while(n>=1)
 {
  fact=fact*n;
  n--;
}
 System.out.println(fact);
}
}