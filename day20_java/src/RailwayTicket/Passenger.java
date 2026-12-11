package RailwayTicket;

public class Passenger extends Thread{

	RailwayTicket ticket;

	Passenger(RailwayTicket ticket) {
		this.ticket = ticket;
	}

	public void run() {
		try {
			ticket.checkTicket();
		} catch (InterruptedException e) {
			System.out.println(e);
		}
	}

}
