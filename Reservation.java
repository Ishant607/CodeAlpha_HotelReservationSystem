public class Reservation {

    private Customer customer;
    private Room room;

    public Reservation(Customer customer, Room room) {
        this.customer = customer;
        this.room = room;
    }

    public Customer getCustomer() {
        return customer;
    }

    public Room getRoom() {
        return room;
    }

    @Override
    public String toString() {
        return "Customer: " + customer.getName()
                + "\nPhone: " + customer.getPhone()
                + "\nRoom: " + room.getRoomNumber()
                + "\nCategory: " + room.getCategory()
                + "\nPrice: ₹" + room.getPrice();
    }
}
