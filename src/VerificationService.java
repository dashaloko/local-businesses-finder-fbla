import java.util.Scanner;

public class VerificationService {

    public boolean verifyUser(Scanner scanner) {
        System.out.print("What is 2 + 0 ? ");
        int answer = scanner.nextInt();
        scanner.nextLine();

        return answer == 2;
    }
}
