package model;

import java.util.Date;

public class Reservation {
    private int reservation_id;
    private int customer_id;
    private Date check_in;
    private Date check_out;

    public Reservation() {
        super();
    }

    public Reservation(int reservation_id, int customer_id, Date check_in, Date check_out) {
        super();
        this.reservation_id = reservation_id;
        this.customer_id = customer_id;
        this.check_in = check_in;
        this.check_out = check_out;
    }

    public int getReservation_id() {
        return reservation_id;
    }

    public void setReservation_id(int reservation_id) {
        this.reservation_id = reservation_id;
    }

    public int getCustomer_id() {
        return customer_id;
    }

    public void setCustomer_id(int customer_id) {
        this.customer_id = customer_id;
    }

    public Date getCheck_in() {
        return check_in;
    }

    public void setCheck_in(Date check_in) {
        this.check_in = check_in;
    }

    public Date getCheck_out() {
        return check_out;
    }

    public void setCheck_out(Date check_out) {
        this.check_out = check_out;
    }
}
