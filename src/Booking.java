import java.util.Date;

public class Booking {
    private User user;
    private Room room;
    private Date checkIn;
    private Date checkOut;
    private int totalCost;

    public Booking(User user, Room room, Date checkIn, Date checkOut) {
        this.user = user;
        this.room = room;
        this.checkIn = checkIn;
        this.checkOut = checkOut;
        long diff = checkOut.getTime() - checkIn.getTime();
        int nights = (int) (diff / (1000 * 60 * 60 * 24));
        this.totalCost = nights * room.getPricePerNight();
    }

    public boolean overlaps(Date start, Date end) {
        return !(checkOut.before(start) || checkIn.after(end));
    }

    public User getUser() {
        return user;
    }

    public Room getRoom() {
        return room;
    }

    public int getTotalCost() {
        return totalCost;
    }

    @Override
    public String toString() {
        return "Booking [User: " + user.getUserId() + ", Room: " + room.getRoomNumber() +
                ", CheckIn: " + checkIn + ", CheckOut: " + checkOut + ", TotalCost: " + totalCost + "]";
    }
}
