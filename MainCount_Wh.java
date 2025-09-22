import java.util.Scanner;
class MainCount_Wh{
public static void main(String[]args)
{
 Scanner sc=new Scanner(System.in);
 System.out.println("enter number n:");
 int n=sc.nextInt();
 int dc=0;
 do{
    dc++;
   n=n/10;
}while(n!=0);
System.out.println("number of digits:"+dc);

}

}