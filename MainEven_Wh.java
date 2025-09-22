import java.util.Scanner;
class MainEven_Wh{
 public static void main(String[]args)
{
 Scanner sc=new Scanner(System.in);
System.out.println("enter the value of n:");
 int n=sc.nextInt();
 int i=2;
 while(i<=n)
{
  if(i%2==0)
  System.out.println(i);
 i++;

}
}
}