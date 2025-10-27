package Banking;

import java.math.BigDecimal;
import java.time.LocalDate;

public class Account {
   private String actNo;
   private String actName;
   private BigDecimal balance;
   private LocalDate accCreateDay;

    public String getActNo() {
        return actNo;
    }

    public void setActNo(String actNo) {
        this.actNo = actNo;
    }

    public String getActName() {
        return actName;
    }

    public void setActName(String actName) {
        this.actName = actName;
    }

    public LocalDate getAccCreateDay() {
        return accCreateDay;
    }

    public void setAccCreateDay(LocalDate accCreateDay) {
        this.accCreateDay = accCreateDay;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public void setBalance(BigDecimal balance) {
        this.balance = balance;
    }

    public Account() {
    }

    @Override
    public int hashCode() {
        return super.hashCode();
    }

    public Account(LocalDate accCreateDay, BigDecimal balance, String actName, String actNo) {
        this.accCreateDay = accCreateDay;
        this.balance = balance;
        this.actName = actName;
        this.actNo = actNo;
    }

    public void deposit(BigDecimal amount){
        if(amount.compareTo(BigDecimal.ZERO)<=0){
            System.out.println("Invalid amount ...!");
        }
        balance = balance.add(amount);

    }

    public void withdraw(BigDecimal amount){
        if (amount.compareTo(BigDecimal.ZERO) <=0 ){
            System.out.println("Amount must bigger than zero");
            return;
        }
        if (amount.compareTo(balance) > 0){
            System.out.println("Insufficient balance ..!");
            return;
        }
        balance = balance.subtract(amount);
    }
    public void showBalance(){
        System.out.println("Account actNO: "+actNo);
        System.out.println("Account Name: "+actName);
        System.out.println("Account balance: "+balance);
        System.out.println("Account Create : "+ accCreateDay);
    }
}
