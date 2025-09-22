import java.util.Scanner;
class Main_Switch{
public static void main(String[]args)
{
 Scanner sc=new Scanner(System.in);
 System.out.println("enter the month");
 Char ch=sc.next().toLowerCase().charAt(0);
 switch(ch){
 case 'a':
 case 'e':
 case 'i':
 case 'o': 
 case 'u':
 System.out.println("is a vowel");
break;
default: System.out.println("consonant "+ch);
}

}

}