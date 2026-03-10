package Interface.problem1;
public class PaymentSystemDemo {
    
    public static void main(String[] args) {
        PaymentProcessor processor = new PaymentProcessor();
        double[] testAmounts = {500.0, 1500.0, 5000.0};
        
        System.out.println("PAYMENT PROCESSING SYSTEM DEMO");
        System.out.println("===============================\n");
        for (double amount : testAmounts) {
            System.out.println("*** Testing with Amount: ₹" + amount + " ***\n");
            Payment upiPayment = new UPIPayment();
            processor.processTransaction(upiPayment, amount);
            Payment creditCardPayment = new CreditCardPayment();
            processor.processTransaction(creditCardPayment, amount);
            Payment netBankingPayment = new NetBankingPayment();
            processor.processTransaction(netBankingPayment, amount);
            processor.compareFees(amount);
        }
        System.out.println("=== Demonstrating Extensibility ===");
        System.out.println("Adding a new payment method (Wallet) without modifying existing code:");
        Payment walletPayment = new Payment() {
            @Override
            public double calculateTransactionFee(double amount) {
                return 2.0;
            }
            @Override
            public String processPayment(double amount) {
                double fee = calculateTransactionFee(amount);
                double totalAmount = amount + fee;
                return String.format("Wallet Payment Processed: Amount: ₹%.2f, Fee: ₹%.2f, Total: ₹%.2f", 
                                   amount, fee, totalAmount);
            }
            
            @Override
            public String getPaymentMethod() {
                return "Digital Wallet";
            }
        };
        processor.processTransaction(walletPayment, 1000.0);
    }
}