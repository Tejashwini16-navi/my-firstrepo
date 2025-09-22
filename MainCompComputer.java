class CPU
{
  CPU()
	{
 	  System.out.println("CPU is processing");
	}
}

 class Computer
{
 CPU cpu;
   
   Computer()
	{
         cpu=new CPU();
          System.out.println("Computer is started");
	   }

}

class MainCompComputer
{
 public static void main(String[]args)
{
  Computer c1=new Computer();
  Computer c2=new Computer();

}

}