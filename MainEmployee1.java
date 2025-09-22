class Employee
{

  Employee(int id,String name,double sal)
{
  System.out.println("id is:"+id);
System.out.println("name is:"+name);
System.out.println("sal is:"+sal);

}

  Employee(String name, int id,double sal)
{
  System.out.println("name is:"+name);
    System.out.println("id is:"+id);
 System.out.println("sal is:"+sal);
}

Employee(double sal,String name, int id)
{
  System.out.println("sal is:"+sal);
System.out.println("name is:"+name);
 System.out.println("id is:"+id);

}
Employee(String name,double sal, int id)
{
   System.out.println("name is:"+name);
   System.out.println("sal is:"+sal);
   System.out.println("id is:"+id);
}

Employee()
{

}
}
class MainEmployee1
{
 public static void main(String[]args)
{
  Employee e1=new Employee(123,"Rush",190956.56);
 
System.out.println("--------------------");

Employee e2=new Employee("Teju",675,290956.56);
 
System.out.println("--------------------");

Employee e3=new Employee(90956.56,"Rohan",345);
 
System.out.println("--------------------");

Employee e4=new Employee("Rohit",45096.56,678);
 
System.out.println("--------------------");

Employee e5=new Employee();
 


}
}











