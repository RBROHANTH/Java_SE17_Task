package Interface.problem1;
public class PaymentProcessor {
    public void processTransaction(Payment paymentMethod, double amount) {
        System.out.println("=== Processing Transaction ===");
        System.out.println("Payment Method: " + paymentMethod.getPaymentMethod());
        System.out.println("Transaction Fee: ₹" + 
                          String.format("%.2f", paymentMethod.calculateTransactionFee(amount)));
        System.out.println(paymentMethod.processPayment(amount));
        System.out.println("Transaction Completed Successfully!");
        System.out.println();
    }
    public void compareFees(double amount) {
        System.out.println("=== Fee Comparison for Amount: ₹" + amount + " ===");
        
        Payment[] paymentMethods = {
            new UPIPayment(),
            new CreditCardPayment(), 
            new NetBankingPayment()
        };
        
        for (Payment payment : paymentMethods) {
            double fee = payment.calculateTransactionFee(amount);
            System.out.println(payment.getPaymentMethod() + " Fee: ₹" + 
                              String.format("%.2f", fee));
        }
        System.out.println();
    }
}