import java.util.Scanner;
class mainage{
public static void main(String[]args)
{
 Scanner ag=new Scanner(System.in);
 int age=ag.nextInt();
 if(age>=18)
System.out.println("eligible to vote");
else
System.out.println("not eligible to vote");
}
}