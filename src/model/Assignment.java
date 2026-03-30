package model;

public class Assignment {
    private int id;
    private int bookingId;
    private int staffId;

    public Assignment() {}

    public Assignment(int id, int bookingId, int staffId) {
        this.id = id;
        this.bookingId = bookingId;
        this.staffId = staffId;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getBookingId() {
        return bookingId;
    }

    public void setBookingId(int bookingId) {
        this.bookingId = bookingId;
    }

    public int getStaffId() {
        return staffId;
    }

    public void setStaffId(int staffId) {
        this.staffId = staffId;
    }
}
