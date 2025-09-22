class Person
{
 String name;
 int age;
    Person(String name,int age)
{
 this.name=name;
 this.age=age;

}
}

class Employee extends Person
{
 int cid;
 String dept;
 double sal;
  
     Employee(String name,int age,int cid,String dept,double sal)
	{
          super(name,age);
	  this.cid=cid;
          this.dept=dept;
	  this.sal=sal;
        }
void empInfo()
{
 System.out.println("emp name:"+name);
  System.out.println("emp age:"+age);
 System.out.println("emp cid:"+cid);
 System.out.println("emp dept:"+dept);
 System.out.println("emp sal:"+sal);

}
}
class MainSuperClass
{
public static void main(String[]args)
{
Employee e1=new Employee("Rohan",25,123,"developer",234449);
e1.empInfo();
}
}