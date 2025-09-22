import java.util.Scanner;
class Ascending{
public static void main(String[]args)
{
 Scanner sc=new Scanner(System.in);
 System.out.println("enter the number n:");
 int a=sc.nextInt();
 int b=sc.nextInt();
 int c=sc.nextInt();
 int big=a;
 if(b>big)
 big=b;
 else if(c>big)
 big=c;
 int small=a;
 if(b<small)
 small=b;
 else if(c<small)
 small=c;
 int mid=(a+b+c)-(big+small);
 System.out.println("Ascend:"+small+ "," +mid+ "," +big);

}
}