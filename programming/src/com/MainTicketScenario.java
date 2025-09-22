package com;

public class MainTicketScenario {
public static void main(String[] args) {
	Passenger p = new Passenger("Ravi");
    Conductor c = new Conductor("Manoj");

    
    p.giveMoney();
    c.collectMoney(p);
    c.issueTicket(p);
    p.receiveTicket();
}
}
