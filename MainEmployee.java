class Employee{
 int eid;
 String ename;
 double esal;

void employeeInfo(){
System.out.println("employee id:"+eid);
System.out.println("employee name:"+ename);
System.out.print
ln("employee sal:"+esal);

}
}
class MainEmployee{
public static void main(String[]args)
{
 Employee emp1=new Employee();
 emp1.eid=420;
 emp1.ename="Ramesh";
 emp1.esal=25000.67;

Employee emp2=new Employee();
 emp2.eid=423;
 emp2.ename="Rakesh";
 emp2.esal=65000.97;
Employee emp3=new Employee();
 emp3.eid=425;
 emp3.ename="Rajesh";
 emp3.esal=75000.87;
System.out.println("First Employee:");
emp1.employeeInfo();

System.out.println("Second Employee:");
emp2.employeeInfo();

System.out.println("Third Employee:");
emp3.employeeInfo();

}

}