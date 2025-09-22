import java.util.Scanner;
class  main_skill{
public static void main(String[]args)
{
Scanner sc=new Scanner(System.in); 
System.out.println("enter the exp year");
int exp=sc.nextInt();
System.out.println("enter the skill");
String skill =sc.next();
if(exp>2 && (skill.equals("python") || skill.equals("java")))
 System.out.println("eligible to attend interview");
else
System.out.println("not eligible to attend interview");
}

}