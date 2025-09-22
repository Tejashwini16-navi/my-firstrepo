import java.util.Scanner;
class Mainevenodd_Wh
{
public static void main(String[]args)
{
Scanner sc=new Scanner(System.in);
 System.out.print("Enter the value of n: ");
        int n = sc.nextInt();

        int i = 1;
        int evenSum = 0;
        int oddSum = 0;

        while (i <= n) {
            if (i % 2 == 0) {
                evenSum += i;
            } else {
                oddSum += i;
            }
            i++;
        }

        System.out.println("Sum of even numbers: " + evenSum);
        System.out.println("Sum of odd numbers: " + oddSum);
    }
}