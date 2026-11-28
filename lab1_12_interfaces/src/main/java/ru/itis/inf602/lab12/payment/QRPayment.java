package ru.itis.inf602.lab12.payment;

public class QRPayment implements IPaymentSystem{
    private String phoneNumber;
    private String bankName;

    public QRPayment(String phoneNumber, String bankName) {
        this.phoneNumber = phoneNumber;
        this.bankName = bankName;
    }

    @Override
    public void makePayment(int sum) {
        System.out.println("Перевод суммы по телефону " + phoneNumber + "на банк" + bankName);
    }
}
