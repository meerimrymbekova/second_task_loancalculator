import java.util.Scanner;

public class LoanCalculator {

    private Loan loan;

    // Constructor
    public LoanCalculator() {
        Scanner scanner = new Scanner(System.in);

        // Input
        System.out.print("Enter loan amount: ");
        double amount = scanner.nextDouble();

        System.out.print("Enter annual interest rate (%): ");
        double rate = scanner.nextDouble();

        System.out.print("Enter number of years: ");
        int years = scanner.nextInt();

        // Create Loan object
        loan = new Loan(amount, rate, years);

        // Output
        displayResults();
    }

    // Output method
    public void displayResults() {
        System.out.printf("Monthly payment: %.2f%n", loan.getMonthlyPayment());
        System.out.printf("Total payment: %.2f%n", loan.getTotalPayment());
    }

    // Main method
    public static void main(String[] args) {
        new LoanCalculator();
    }
}
