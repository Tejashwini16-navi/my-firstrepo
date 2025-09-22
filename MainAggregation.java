class Student
{
 int id;
 String name;
 Course cr;
     Student(int id,String name,Course cr)
	{
	  this.id=id;
	  this.name=name;
	  this.cr=cr;
	}

void studentInfo()
{
  System.out.println("student id id:"+id);
  System.out.println("Student name is:"+name);
  cr.courseInfo();
}
}
class Course
{
  String cname;
  double cfees;

    Course(String cname,double cfees)
	{
	  this.cname=cname;
	  this.cfees=cfees;
	}

void courseInfo()
{
 System.out.println("course name is:"+cname);
 System.out.println("course fees is:"+cfees);
}
}
class MainAggregation
{
public static void main(String[]args)
{
  Course c=new Course("JFS",30000.0);
  Student s1=new Student(132,"Rohan",c);
  Student s2=new Student(145,"Rakesh",c);

s1.studentInfo();
System.out.println("---------------");
s2.studentInfo();

}
}