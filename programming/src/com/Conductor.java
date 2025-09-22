package com;

public class Conductor {
String name;
Conductor(String name)
{
	this.name=name;
}
void collectMoney(Passenger p) {
    System.out.println(name + " collects money from " + p.name + ".");
}

void issueTicket(Passenger p) {
    System.out.println(name + " issues ticket to " + p.name + ".");
}
}
