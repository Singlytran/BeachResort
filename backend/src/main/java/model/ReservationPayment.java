package model;

public class ReservationPayment {
	private int reservation_id;
	private int payment_id;
	
	
	public ReservationPayment() {
		super();
	}


	public ReservationPayment(int reservation_id, int payment_id) {
		super();
		this.reservation_id = reservation_id;
		this.payment_id = payment_id;
	}


	public int getReservation_id() {
		return reservation_id;
	}


	public void setReservation_id(int reservation_id) {
		this.reservation_id = reservation_id;
	}


	public int getPayment_id() {
		return payment_id;
	}


	public void setPayment_id(int payment_id) {
		this.payment_id = payment_id;
	}
	
	
}
