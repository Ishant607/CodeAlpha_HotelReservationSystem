import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Hotel hotel = new Hotel();

        while (true) {

            System.out.println("\n===== HOTEL RESERVATION SYSTEM =====");
            System.out.println("1. View Rooms");
            System.out.println("2. Book Room");
            System.out.println("3. Cancel Reservation");
            System.out.println("4. View Reservations");
            System.out.println("5. Exit");

            System.out.print("Enter Choice: ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    hotel.showRooms();
                    break;

                case 2:

                    System.out.print("Room Number: ");
                    int room = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Customer Name: ");
                    String name = sc.nextLine();

                    System.out.print("Phone Number: ");
                    String phone = sc.nextLine();

                    hotel.bookRoom(room, name, phone);

                    break;

                case 3:

                    System.out.print("Room Number: ");
                    hotel.cancelReservation(sc.nextInt());

                    break;

                case 4:

                    hotel.showReservations();

                    break;

                case 5:

                    System.out.println("Thank You!");

                    sc.close();

                    System.exit(0);

                default:

                    System.out.println("Invalid Choice");
            }
        }
    }
}