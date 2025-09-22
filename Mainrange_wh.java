import java.util.Scanner;
class Mainrange_wh{
public static void main(String[]args)
{
 Scanner sc=new Scanner(System.in);
 System.out.println("enter value n:");
 int n=sc.nextInt();
 int x=sc.nextInt();
 int i=1;
 while(i<=n)
{
 if(i%x==0)
 System.out.println(i);
 i++;

}

}
}