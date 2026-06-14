import java.util.Scanner;

public class OnlineReservationSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String loginId = "admin";
        String password = "1290";

        System.out.println("===== ONLINE RESERVATION SYSTEM =====");

        System.out.print("Enter Login ID: ");
        String id = sc.nextLine();

        System.out.print("Enter Password: ");
        String pass = sc.nextLine();

        if (!id.equals(loginId) || !pass.equals(password)) {
            System.out.println("Invalid Login!");
            return;
        }

        System.out.println("\nLogin Successful!");

        System.out.println("\n----- Reservation Form -----");

        System.out.print("Passenger