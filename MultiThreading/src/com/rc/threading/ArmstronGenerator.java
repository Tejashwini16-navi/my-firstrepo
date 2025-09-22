package com.rc.threading;

public class ArmstronGenerator implements Runnable {
int start;
int end;
	public ArmstronGenerator(int start,int end) {
		this.start=start;
		this.end=end;
	}
	@Override
	public void run() {
       
		for(int i=start;i<=end;i++) {
			
			if(ArmsStrong.isArmStrong(i)) 
				System.out.println(Thread.currentThread().getName()+ ":" +i+ "->is Armstrong number");
		}
		try {
			Thread.sleep(500);
		}catch(InterruptedException e) {
			System.out.println(e);
		}

	}
	public static void main(String[] args) {
		ArmstronGenerator a1=new ArmstronGenerator(0,50000);
		ArmstronGenerator a2=new ArmstronGenerator(50001,100000);
		Thread t1=new Thread(a1);
		Thread t2=new Thread(a2);
		t1.start();
		t2.start();
		
	}
	
}
