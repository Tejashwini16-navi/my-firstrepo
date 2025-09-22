class Professor
{
  String name;
    Professor(String name)
{
 this.name=name;
}
}
class Department 
{
 Professor professor;
   Department(Professor professor)
{
 this.professor=professor;
}
 void showProfessor()
{
 System.out.println("Professor:"+professor.name);
}

}


class MainAggreDept
{
public static void main(String[]args)
{
Professor p=new Professor("Raghu sir");
Department d1=new Department(p);
d1.showProfessor();

}
}