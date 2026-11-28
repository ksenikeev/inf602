package ru.itis.inf602.lab12.payment;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Введите сумму оплаты");
        int sum = scanner.nextInt();
        System.out.println("Введите способ оплаты: 1 - QR-код, 2 - карта");
        int paymentCode = scanner.nextInt();
        IPaymentSystem paymentSystem;
        if (paymentCode == 1){
            scanner = new Scanner(System.in);
            System.out.println("Введите номер телефона");
            String phoneNumber = scanner.nextLine();
            System.out.println("Введите название банка");
            String bankName = scanner.nextLine();
            paymentSystem = new QRPayment(phoneNumber, bankName);
        }else if (paymentCode == 2){
            scanner = new Scanner(System.in);
            System.out.println("Введите номер карты");
            String cardNumber = scanner.nextLine();
            paymentSystem = new CardPayment(cardNumber);
        }else{
            System.out.println("Неверный ввод");
            return;
        }

        PaymentService paymentService = new PaymentService(paymentSystem);
        paymentService.makePayment(sum);
   }
}
