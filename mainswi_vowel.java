import java.util.Scanner;
class mainswi_vowel{
public static void main(String[]args)
{
 Scanner sc=new Scanner(System.in);
 System.out.println("enter vowel");
 char ch =sc.next().toLowerCase().charAt(0);
 switch(ch){
 case 'a':
 case 'e':
 case 'i':
 case 'o':
 case 'u':System.out.println(" is vowel");
 break;
 default: System.out.println("is not vowel");
}
}
}