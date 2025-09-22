class Student{
String sname;
String usn;
long contact;
}
class MainStudent{
public static void main(String[]args){

Student s1=new Student();
 s1.sname="teju";
 s1.usn="3NG21EC033";
 s1.contact=6364361315l;

Student s2=new Student();
  s2.sname="rush";
  s2.usn="2NG21ICS089";
  s2.contact=9164864301l;
System.out.println(s1.sname+" student bearing usn: "+s1.usn+ " with contact number:"+s1.contact);
System.out.println(s2.sname+" student bearing usn: "+s2.usn+ " with contact number:"+s2.contact);
}

}