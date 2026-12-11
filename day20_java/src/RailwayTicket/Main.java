package RailwayTicket;

public class Main {

	public static void main(String[] args) throws InterruptedException {
		RailwayTicket ticket = new RailwayTicket();
		Passenger passenger = new Passenger(ticket);
		BookingSystem booking = new BookingSystem(ticket);
		passenger.start();
		booking.start();
		passenger.join();
		booking.join();
		System.out.println("Main: Railway booking process completed.");
	}

}
