package Banking;

import java.math.BigDecimal;
import java.time.LocalDate;

public class Card extends Account {
   private int pin;
   private BigDecimal overLimit;
   private LocalDate expiredAt;
   private String CardType;

    public LocalDate getExpiredAt() {
        return expiredAt;
    }

    public void setExpiredAt(LocalDate expiredAt) {
        this.expiredAt = expiredAt;
    }

    public int getPin() {
        return pin;
    }

    public void setPin(int pin) {
        this.pin = pin;
    }

    public BigDecimal getOverLimit() {
        return overLimit;
    }

    public void setOverLimit(BigDecimal overLimit) {
        this.overLimit = overLimit;
    }

    public String getCardType() {
        return CardType;
    }

    public void setCardType(String cardType) {
        CardType = cardType;
    }

    public Card(int pin, BigDecimal overLimit, LocalDate expiredAt, String CardType) {
        this.pin = pin;
        this.overLimit = overLimit;
        this.expiredAt = expiredAt;
        this.CardType = CardType;
    }

}