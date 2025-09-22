class Student
{
 String name;
   Student(String name)
{
  this.name=name;
}

void studentInfo()
{
 System.out.println("Student name is:"+name);
}
}

class Library
{
 Student student;
  Library(Student student)
{
 this.student=student;

}
void libraryInfo()
{
  student.studentInfo();

}

}

class MainAggreLibrary
{
 public static void main(String[]args)
{
 Student s=new Student("Teju");
 Library l1=new Library(s);

l1.libraryInfo();
}

}