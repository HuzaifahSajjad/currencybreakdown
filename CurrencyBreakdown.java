import java.util.Scanner;
public class CurrencyBreakdown {
    public static Scanner scanner = new Scanner(System.in);
    public static float getFloatInput(String prompt) {
        System.out.print(prompt);
        return scanner.nextFloat();
    }
    public static void main(String[] args) {
        final int CENTS_IN_DOLLAR = 100;
        final int CENTS_IN_QUARTER = 25;
        final int CENTS_IN_DIME = 10;
        final int CENTS_IN_NICKEL = 5;
        float amount = getFloatInput("Enter a monetary amount (e.g., 11.56): ");
        int cents = (int)(amount * 100);
        int dollars = cents / CENTS_IN_DOLLAR;
        cents = cents % CENTS_IN_DOLLAR;
        int quarters = cents / CENTS_IN_QUARTER;
        cents = cents % CENTS_IN_QUARTER;
        int dimes = cents / CENTS_IN_DIME;
        cents = cents % CENTS_IN_DIME;
        int nickels = cents / CENTS_IN_NICKEL;
        cents = cents % CENTS_IN_NICKEL;
        int pennies = cents;
        System.out.println("\nDollars: "+dollars+"\nQuarters: "+quarters+"\nDimes: "+dimes+"\nNickels: "+nickels+"\nPennies: "+pennies);
    }
}