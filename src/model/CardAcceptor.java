package model;

import java.util.InputMismatchException;
import java.util.Scanner;

public class CardAcceptor implements PaymentAcceptor{
    private String cardNum;
    private String cardPin;

    public CardAcceptor() {
        preparePayment();
    }

    @Override
    public boolean pay(int sum) {
        if(canPay(sum)){
            return true;
        }else{
            return false;
        }

    }

    @Override
    public boolean canPay(int sum) {
        if(sum <= 0){
            return false;
        }else{
            return true;
        }
    }

    @Override
    public void showPaymentInformation() {
        System.out.println("Доступна оплата банковской картой.");
    }

    @Override
    public void preparePayment() {
        Scanner sc = new Scanner(System.in);
        while (true){
            try {
                System.out.println("Введите номер карты");
                cardNum = sc.nextLine();
                System.out.println("Введите одноразовый пароль:");
                cardPin = sc.nextLine();
                if(cardNum.length() > 16 || cardPin.length() > 16){
                    System.out.println("Неподходящиие данные");
                }else if(cardNum.isBlank() || cardPin.isBlank()){
                    System.out.println("Неподходящиие данные");
                }else{
                    System.out.println("Подходящиие данные");
                    break;
                }
            } catch (InputMismatchException e) {
                System.out.println("Недопустимы буквы. Попрбуйте еще раз.");
                return;
            }
        }
    }
}
