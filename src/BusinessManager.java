import java.util.ArrayList;
import java.util.Scanner;

public class BusinessManager {

    ArrayList<Business> businesses = new ArrayList<>();

    public void addBusiness(Scanner scanner) {
        System.out.print("Enter business name ");
        String name = scanner.nextLine();

        System.out.print("Enter category ");
        String category = scanner.nextLine();

        businesses.add(new Business(name, category));
        System.out.println("Business added");
    }

    public void displayBusinesses() {
        if (businesses.isEmpty()) {
            System.out.println("No businesses available");
            return;
        }

        for (Business b : businesses) {
            System.out.println(b.name + " | " + b.category + " | Rating: " + b.rating);
        }
    }
}
