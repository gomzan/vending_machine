package model;

public class CardAcceptor implements PaymentAcceptor{
    private String cardNum;
    private String cardPin;

    public CardAcceptor() {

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

    }
}
