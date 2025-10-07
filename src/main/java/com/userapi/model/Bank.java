package com.userapi.model;

import jakarta.persistence.Embeddable;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Embeddable
public class Bank {
    @NotBlank
    @Size(max = 10)
    private String cardExpire;
    @NotBlank
    @Size(max = 30)
    private String cardNumber;
    @NotBlank
    @Size(max = 20)
    private String cardType;
    @NotBlank
    @Size(max = 10)
    private String currency;
    @NotBlank
    @Size(max = 34)
    private String iban;
    public String getCardExpire() { return cardExpire; }
    public void setCardExpire(String cardExpire) { this.cardExpire = cardExpire; }
    public String getCardNumber() { return cardNumber; }
    public void setCardNumber(String cardNumber) { this.cardNumber = cardNumber; }
    public String getCardType() { return cardType; }
    public void setCardType(String cardType) { this.cardType = cardType; }
    public String getCurrency() { return currency; }
    public void setCurrency(String currency) { this.currency = currency; }
    public String getIban() { return iban; }
    public void setIban(String iban) { this.iban = iban; }
}
