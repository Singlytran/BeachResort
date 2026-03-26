package model;

public class ReservationRoom {
	private int reservation_id;
	private int room_id;
	
	public ReservationRoom() {
		super();
	}

	public ReservationRoom(int reservation_id, int room_id) {
		super();
		this.reservation_id = reservation_id;
		this.room_id = room_id;
	}

	public int getReservation_id() {
		return reservation_id;
	}

	public void setReservation_id(int reservation_id) {
		this.reservation_id = reservation_id;
	}

	public int getRoom_id() {
		return room_id;
	}

	public void setRoom_id(int room_id) {
		this.room_id = room_id;
	}
	
}
