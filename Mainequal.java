import java.util.Scanner;
class mainequal{
public static void main(String[]args)
{
 Scanner eq=new Scanner(System.in);
 System.out.println("enter the values");
 int num1=eq.nextInt();
int num2=eq.nextInt();
String st="equal";
 if(num1!=num2)
   st="not equal";
System.out.println("entered numbers are "+st);
}
}