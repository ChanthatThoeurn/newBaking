package Banking;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.Period;

public class SavingAccount extends Account {
    private float interestRate = 1.5f;
    private final Card card;

    public SavingAccount(LocalDate accCreateDay,
                         BigDecimal balance,
                         String actName,
                         String actNo,
                         Card card) {
        super(accCreateDay, balance, actName, actNo);
        this.card = card;
    }
    public BigDecimal calculate() {
        int year = Period.between(getAccCreateDay(), LocalDate.now()).getYears();
        if (year >= 1) {
            return getBalance().multiply(BigDecimal.valueOf(interestRate / 100.0));
        } else {
            return BigDecimal.ZERO;
        }
    }
    @Override
    public void deposit(BigDecimal amount) {
        if (amount == null) {
            System.out.println("Amount is null");
            return;
        }

        if (card != null) {
            if (LocalDate.now().isAfter(card.getExpiredAt())) {
                System.out.println("Card is expired");
                return;
            }

            if (card.getPin() != 123) {
                System.out.println("Pin is incorrect!");
                return;
            }
        }

        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            System.out.println("Deposit amount must be positive!");
            return;
        }

        super.deposit(amount);
        System.out.println("Deposit successful: " + amount);
    }
    @Override
    public void withdraw(BigDecimal amount) {
        if (amount == null) {
            System.out.println("Amount is null");
            return;
        }

        if (card != null) {
            if (LocalDate.now().isAfter(card.getExpiredAt())) {
                System.out.println("Card is expired");
                return;
            }

            if (card.getPin() != 123) {
                System.out.println("Pin is incorrect!");
                return;
            }
        }

        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            System.out.println("Withdrawal amount must be positive!");
            return;
        }
        BigDecimal withdrawLimit = new BigDecimal("5000");
        if (amount.compareTo(withdrawLimit) > 0) {
            System.out.println("Withdrawal limit exceeded! You can only withdraw up to " + withdrawLimit);
            return;
        }
        super.withdraw(amount);
        System.out.println("Withdraw successful: " + amount);
    }
    @Override
    public void showBalance() {
        super.showBalance();
        System.out.println("Interest Rate: " + interestRate);
        System.out.println("Interest: " + calculate());
    }
    public void setInterestRate(float interestRate) {
        this.interestRate = interestRate;
    }
}
