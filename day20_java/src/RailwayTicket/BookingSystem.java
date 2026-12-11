package RailwayTicket;

public class BookingSystem extends Thread{

	RailwayTicket ticket;

	BookingSystem(RailwayTicket ticket) {
		this.ticket = ticket;
	}

	public void run() {
		try {
			System.out.println("Booking System: Processing ticket...");
			Thread.sleep(3000);
			ticket.confirmTicket();
		} catch (InterruptedException e) {
			System.out.println(e);
		}
	}

}
