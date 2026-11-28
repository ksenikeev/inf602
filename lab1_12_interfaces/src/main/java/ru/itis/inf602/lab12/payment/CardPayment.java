package ru.itis.inf602.lab12.payment;

public class CardPayment implements IPaymentSystem{
    private String cardNumber;

    public CardPayment(String cardNumber) {
        this.cardNumber = cardNumber;
    }

    @Override
    public void makePayment(int sum) {
        System.out.println("Списали деньги в сумме" + sum + "с карты " + cardNumber);
    }
}
