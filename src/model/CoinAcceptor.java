package model;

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
}
