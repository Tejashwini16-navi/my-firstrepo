class Piller
{
 void display(int a,char ch)
{
 System.out.println(a+","+ch);
}

void display(char ch,int a)
{
 System.out.println(ch+","+a);
}
}
class MainPiller
{
 public static void main(String[]args)
{
  Piller p1=new Piller();
  p1.display(2,'A');
  
  p1.display('B',3);
 // p1.display('A','B'); ambiguous
  //p1.display(8,8); CTE

}
}