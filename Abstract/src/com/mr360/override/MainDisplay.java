package com.mr360.override;

public class MainDisplay {

	public static void main(String[] args) {
		BookingOffice b=new BookingOffice();
		
		b.bookSeat(new RedBus());
		b.bookSeat(new IRTC());
		b.bookSeat(new Ola());

	}

}
