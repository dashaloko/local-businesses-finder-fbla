import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        BusinessManager manager = new BusinessManager();

        boolean running = true;

        while (running) {
            System.out.println("\nLocal Business Finder");
            System.out.println("1) View businesses");
            System.out.println("2) Add business");
            System.out.println("3) Exit");
            System.out.print("Choose an option ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    manager.displayBusinesses();
                    break;

                case 2:
                    manager.addBusiness(scanner);
                    break;

                case 3:
                    running = false;
                    System.out.println("Goodbye");
                    break;

                default:
                    System.out.println("Invalid option");
            }
        }

        scanner.close();
    }
}
