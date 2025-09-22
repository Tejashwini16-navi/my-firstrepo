import java.util.Scanner;
class Addition{
 public static void main(String[]args)
{
  Scanner sc=new Scanner(System.in);
  int Sum=0;
  System.out.println("enter the number:");
  while(true){
     int n=sc.nextInt();
     if(n==0)
      break;
     Sum=Sum+n;
	}
 System.out.println("Sum is "+Sum);

}

}