package com;

public class Passenger {
String name;
Passenger(String name)
{
	this.name=name;
}
void giveMoney() {
    System.out.println(name + " gives money to the conductor.");
}

void receiveTicket() {
    System.out.println(name + " receives the ticket.");
}
}
