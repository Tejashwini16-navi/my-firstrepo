class Animal
{
int x=10;
  Animal()
{
 System.out.println("I am Animal");
}
}

class Dog extends Animal
{
 int y=20;
  Dog()
{
 System.out.println("I am Dog");
}
}

class MainIsRelationship
{
 public static void main(String[]args)
{
 //Animal a1=new Animal();
 System.out.println("------------------------");
 Dog d1=new Dog();

}
}