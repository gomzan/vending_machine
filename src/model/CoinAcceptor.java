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
        if(sum <= 0){
            return false;
        }else if(amount >= sum){
            amount -= sum;
            return true;
        }else {
            return false;
        }
    }
}
