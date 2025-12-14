import java.util.ArrayList;
import java.util.Date;

public class Service {
    ArrayList<Room> rooms = new ArrayList<>();
    ArrayList<User> users = new ArrayList<>();
    ArrayList<Booking> bookings = new ArrayList<>();

    public void setRoom(int roomNumber, RoomType roomType, int roomPricePerNight) {
        if (roomNumber <= 0 || roomPricePerNight < 0) {
            System.out.println("Invalid room number or price.");
            return;
        }
        for (Room r : rooms) {
            if (r.getRoomNumber() == roomNumber) {
                r.setRoomType(roomType);
                r.setPricePerNight(roomPricePerNight);
                return;
            }
        }
        rooms.addFirst(new Room(roomNumber, roomType, roomPricePerNight));
    }

    public void setUser(int userId, int balance) {
        if (userId <= 0 || balance < 0) {
            System.out.println("Invalid user ID or balance.");
            return;
        }

        for (User u : users) {
            if (u.getUserId() == userId) {
                try {
                    u.setBalance(balance);
                } catch (IllegalArgumentException e) {
                    System.out.println(e.getMessage());
                }
                return;
            }
        }
        try {
            users.add(new User(userId, balance));
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }

    public void bookRoom(int userId, int roomNumber, Date checkIn, Date checkOut) {
        try {
            if (checkIn == null || checkOut == null) {
                throw new IllegalArgumentException("Check-in and check-out dates cannot be null.");
            }
            if (checkOut.before(checkIn)) {
                throw new IllegalArgumentException("Check-out cannot be before check-in.");
            }

            User user = null;
            for (User u : users) {
                if (u.getUserId() == userId) {
                    user = u;
                    break;
                }
            }
            if (user == null) throw new IllegalArgumentException("User not found.");

            Room room = null;
            for (Room r : rooms) {
                if (r.getRoomNumber() == roomNumber) {
                    room = r;
                    break;
                }
            }
            if (room == null) throw new IllegalArgumentException("Room not found.");

            for (Booking b : bookings) {
                if (b.getRoom().getRoomNumber() == roomNumber && b.overlaps(checkIn, checkOut)) {
                    throw new IllegalArgumentException("Room is already booked for this period.");
                }
            }

            long diff = checkOut.getTime() - checkIn.getTime();
            int nights = (int) (diff / (1000 * 60 * 60 * 24));
            int cost = nights * room.getPricePerNight();

            user.deductBalance(cost); // will throw exception if balance < cost
            bookings.addFirst(new Booking(user, room, checkIn, checkOut));

            System.out.println("Booking successful: User " + userId + " booked Room " + roomNumber);

        } catch (IllegalArgumentException e) {
            System.out.println("Booking failed: " + e.getMessage());
        }
    }

    public void printAll() {
        System.out.println("--- Rooms ---");
        for (Room room: rooms ) {
            System.out.println(room);
        }
        System.out.println("--- Bookings ---");
        for (Booking b : bookings) {
            System.out.println(b);
        }
    }

    public void printAllUsers() {
        System.out.println("--- Users ---");
        for (int i = users.size() - 1; i >= 0; i--) {
            System.out.println(users.get(i));
        }
    }
}
