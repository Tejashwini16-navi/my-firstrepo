class MainPolymorphism
{
 public static void main(String[]args)
{
 System.out.println("main method started"); //we can also overload mainmethod
 main(100);
 System.out.println("main method end"); 
}
public static void main(int x)
{
 System.out.println("main method x started");
 System.out.println(x);
 System.out.println("main method x ended");
}

}