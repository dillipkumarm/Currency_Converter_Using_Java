import service.CurrencyService;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        CurrencyService service = new CurrencyService();

        try {
            System.out.println("===== HARD LEVEL CURRENCY CONVERTER =====");

            System.out.print("Enter Base Currency (e.g., USD, INR, EUR): ");
            String base = scanner.nextLine().trim().toUpperCase();

            System.out.print("Enter Target Currency (e.g., USD, INR, EUR): ");
            String target = scanner.nextLine().trim().toUpperCase();

            System.out.print("Enter Amount: ");
            double amount = scanner.nextDouble();

            if (amount <= 0) {
                throw new IllegalArgumentException("Amount must be positive.");
            }

            System.out.println("\nFetching live exchange rates...");
            double converted = service.convert(amount, base, target);

            System.out.println("\n===== RESULT =====");
            System.out.println("Base Currency: " + base);
            System.out.println("Target Currency: " + target);
            System.out.println("Amount: " + amount);
            System.out.println("Converted Amount: " + converted);
            System.out.println("==================");

        } catch (Exception e) {
            System.out.println("\nError: " + e.getMessage());
        }

        scanner.close();
    }
}
