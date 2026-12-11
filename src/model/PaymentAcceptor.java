package model;

public interface PaymentAcceptor {
    public boolean pay(int sum);

    public boolean canPay(int sum);

    public void showPaymentInformation();

    public void preparePayment();

}
