package Banking;

import java.math.BigDecimal;

public class PayrollAccount extends Account {
    private BigDecimal lastDeposit = BigDecimal.ZERO;

    @Override
    public void deposit(BigDecimal amount) {
        if (amount.compareTo(BigDecimal.ZERO) < 0) {
            System.out.println("Deposit amount must be positive!");
            return;
        }

        super.deposit(amount);
        lastDeposit = amount;
        System.out.println("Deposit successful: " + amount);
    }

    @Override
    public void withdraw(BigDecimal amount) {
        BigDecimal depositLimit = new BigDecimal("5000");
        if (lastDeposit.compareTo(depositLimit) > 0) {
            System.out.println("You cannot withdraw because your last deposit was over 5000 (" + lastDeposit + ")");
            return;
        }

        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            System.out.println("Withdrawal amount must be positive!");
            return;
        }

        super.withdraw(amount);
        System.out.println("Withdraw successful: " + amount);
    }
}





