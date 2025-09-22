class Square{
 int side;
 void squareInfo()
 	{
	 System.out.println("side is:"+side);
         System.out.println("area is:"+side*side);
 	 System.out.println("perimeter is:"+4*side);

	}
}
class MainSquare{
public static void main(String[]args){
 Square s1=new Square();
 s1.side=45;
 Square s2=new Square();
 s2.side=34;
 s1.squareInfo();
 System.out.println("....................,,,,");
 s2.squareInfo();

}
}