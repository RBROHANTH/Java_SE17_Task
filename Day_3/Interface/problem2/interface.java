public interface Payment {
    double calculateTransactionFee(double amount);
    String processPayment(double amount);
    String getPaymentMethod();
}