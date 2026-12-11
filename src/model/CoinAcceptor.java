package model;

import java.util.InputMismatchException;
import java.util.Scanner;

public class CoinAcceptor implements PaymentAcceptor{
    private int amount;

    public CoinAcceptor(int amount) {
        this.amount = amount;
    }

    public int getAmount() {
        return amount;
    }


    @Override
    public boolean pay(int sum) {
        if(canPay(sum)){
            amount -= sum;
            return true;
        }else {
            return false;
        }
    }

    @Override
    public boolean canPay(int sum) {
        if(sum > 0 && amount >= sum){
            return true;
        }else{
            return false;
        }
    }

    @Override
    public void showPaymentInformation() {
        System.out.printf("Монет на сумму: %s%n",amount);
    }

    @Override
    public void preparePayment() {
        Scanner sc = new Scanner(System.in);
        while (true){
            try {
                System.out.println("Введите сумму пополнения");
                int newSum = sc.nextInt();
                if(newSum <= 0){
                    System.out.println("Сумма не приемлема");
                }else{
                    amount += newSum;
                    System.out.println("Сумма пополнена");
                    break;
                }
            } catch (InputMismatchException e) {
                System.out.println("Недопустимы буквы. Попрбуйте еще раз.");
                return;
            }
        }
    }
}
