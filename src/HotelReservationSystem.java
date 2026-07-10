import java.util.Scanner;

class Room {
    int roomNo = 101;
    String type = "Deluxe";
    boolean available = true;
}

public class  HotelReservationSystem{
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Room room = new Room();

        int choice;

        do {
            System.out.println("\n--- Hotel Reservation ---");
            System.out.println("1. Search Room");
            System.out.println("2. Book Room");
            System.out.println("3. Cancel Booking");
            System.out.println("4. Exit");
            System.out.print("Enter Choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    if (room.available)
                        System.out.println("Room " + room.roomNo + " (" + room.type + ") is Available");
                    else
                        System.out.println("Room Not Available");
                    break;

                case 2:
                    if (room.available) {
                        System.out.println("Payment Successful");
                        room.available = false;
                        System.out.println("Room Booked Successfully");
                    } else {
                        System.out.println("Room Already Booked");
                    }
                    break;

                case 3:
                    room.available = true;
                    System.out.println("Booking Cancelled");
                    break;

                case 4:
                    System.out.println("Thank You!");
                    break;

                default:
                    System.out.println("Invalid Choice");
            }

        } while (choice != 4);

        sc.close();
    }
}