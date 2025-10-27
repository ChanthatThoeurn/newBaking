package Banking;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Card card = new Card(123,BigDecimal.valueOf(5000),LocalDate.of(2024,1,1),"VisaCard");

        SavingAccount account = new SavingAccount(
                LocalDate.of(2024,10,10),
                BigDecimal.valueOf(5000),
                "BossCity",
                "99992222",card);


        do {
            System.out.println("-------------------------");
            System.out.println("Welcome to Banking system");
            System.out.println("-------------------------");
            System.out.println("1. Deposit");
            System.out.println("2. Withdrawal");
            System.out.println("3. Check Balance");
            System.out.println("0. Exit");

            System.out.print("Enter option: ");
            int option = Integer.parseInt(scanner.nextLine());
            System.out.println("-------------");

            switch (option) {
                case 1 -> {
                    System.out.print("Enter amount to deposit: ");
                    double amount = Double.parseDouble(scanner.nextLine());
                    account.deposit(BigDecimal.valueOf(amount));
                }
                case 2 -> {
                    System.out.print("Enter amount to withdraw: ");
                    double amount = Double.parseDouble(scanner.nextLine());
                    account.withdraw(BigDecimal.valueOf(amount));
                }
                case 3 -> account.showBalance();
                case 0 -> System.exit(0);
            }
        } while (true);

    }
}
