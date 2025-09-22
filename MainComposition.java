class Human
{
 Heart hr;
      Human()
     {
       hr=new Heart();       
	}

  void live()
{
  hr.beat();
 System.out.println("Human is alive...");
}
}

class Heart
{
  void beat()
{
 System.out.println("heart is beating...");
}
}

class MainComposition
{
 public static void main(String[]args)
{
 Human h1=new Human();
 Human h2=new Human();
 Human h3=new Human();

h1.live();
h2.live();
h3.live();

 h2=null;
}
}