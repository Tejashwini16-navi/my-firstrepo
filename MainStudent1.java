class MainStudent1{
public static void main(String[]args)
{
 Student.clgcode=143;
Student s1=new Student();
 s1.stdid=123;
 s1.stdname="Rajesh";
 s1.stdper=79.34;

Student s2=new Student();
 s2.stdid=163;
 s2.stdname="Ramesh";
 s2.stdper=89.84;

Student s3=new Student();
 s3.stdid=193;
 s3.stdname="Rakesh";
 s3.stdper=99.34;
 
s1.studentInfo();
s2.studentInfo();
s3.studentInfo();

}
}
class Student{

static int clgcode;
       int stdid;
       String stdname;
       double stdper;

 void studentInfo(){

System.out.println(clgcode+","+stdid+","+stdname+","+stdper);
}

}