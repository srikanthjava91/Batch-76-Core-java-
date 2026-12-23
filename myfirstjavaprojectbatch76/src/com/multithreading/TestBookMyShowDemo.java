package com.multithreading;

class BookMyShow {
	int total_tickets = 20;

	synchronized void bookYourMovieTickets(int tickets, String name) {

		if (tickets <= total_tickets) {
			System.out.println(
					"Congrtulations !! Your " + tickets + " Tickets have been booked Successfully mr/ms :" + name);
			total_tickets = total_tickets - tickets;
			System.out.println("Available Total Tickets : " + total_tickets);
			
		} else {
			System.err.println("Sold out / Housefull ");
			System.err.println("Available Total Tickets : " + total_tickets);
		}

	}

}

class Customer extends Thread {

	String customerName;
	int tickets;
	BookMyShow bms;

	public Customer(String customerName, int tickets, BookMyShow bms) {
		this.customerName = customerName;
		this.tickets = tickets;
		this.bms = bms;
	}

	@Override
	public void run() {
		bms.bookYourMovieTickets(tickets, customerName);
	}

}

public class TestBookMyShowDemo {

	static BookMyShow bms = new BookMyShow();

	public static void main(String[] args) {
		System.out.println("Welcome to Vcube Theater :");

		Customer c1 = new Customer("Sampath", 6, bms);
		c1.start();
		
		Customer c2 = new Customer("Charan", 6, bms);
		c2.start();
		
		Customer c3 = new Customer("Chandu", 6, bms);
		c3.start();
		
		Customer c4 = new Customer("Loki", 6, bms);
		c4.start();

	}

}
