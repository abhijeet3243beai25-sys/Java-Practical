package RailwayTicket;

public class RailwayTicket {
	boolean ticketConfirmed = false;

	synchronized void checkTicket() throws InterruptedException {
		while (!ticketConfirmed) {
			System.out.println("Passenger: Waiting for ticket confirmation...");
			wait();
		}
		System.out.println("Passenger: Ticket Confirmed!");
	}

	synchronized void confirmTicket() {
		ticketConfirmed = true;
		System.out.println("Booking System: Ticket is confirmed.");
		notify();
	}
}
