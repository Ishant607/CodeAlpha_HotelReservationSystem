import java.util.ArrayList;

public class Hotel {

    private ArrayList<Room> rooms = new ArrayList<>();
    private ArrayList<Reservation> reservations = new ArrayList<>();

    public Hotel() {

        rooms.add(new Room(101, "Standard", 1500));
        rooms.add(new Room(102, "Standard", 1500));
        rooms.add(new Room(201, "Deluxe", 2500));
        rooms.add(new Room(202, "Deluxe", 2500));
        rooms.add(new Room(301, "Suite", 5000));
    }

    public void showRooms() {

        System.out.println("\nAvailable Rooms\n");

        for (Room room : rooms) {
            System.out.println(room);
        }
    }

    public void bookRoom(int roomNo, String name, String phone) {

        for (Room room : rooms) {

            if (room.getRoomNumber() == roomNo && !room.isBooked()) {

                room.setBooked(true);

                Customer customer = new Customer(name, phone);

                reservations.add(new Reservation(customer, room));

                System.out.println("\nPayment Successful");
                System.out.println("Room Booked Successfully.");
                return;
            }
        }

        System.out.println("Room not available.");
    }

    public void cancelReservation(int roomNo) {

        for (Reservation r : reservations) {

            if (r.getRoom().getRoomNumber() == roomNo) {

                r.getRoom().setBooked(false);

                reservations.remove(r);

                System.out.println("Reservation Cancelled.");
                return;
            }
        }

        System.out.println("Reservation not found.");
    }

    public void showReservations() {

        if (reservations.isEmpty()) {
            System.out.println("No Reservations.");
            return;
        }

        for (Reservation r : reservations) {

            System.out.println("-------------------------");
            System.out.println(r);
        }
    }
}