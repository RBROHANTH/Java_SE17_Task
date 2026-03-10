package Interface.problem1;

/**
 * Credit Card Payment implementation
 * Credit cards typically have higher transaction fees
 */
public class CreditCardPayment implements Payment {
    
    @Override
    public double calculateTransactionFee(double amount) {
        // Credit card transactions have a percentage-based fee
        // Typically 2-3% of transaction amount
        return amount * 0.025; // 2.5% transaction fee
    }
    
    @Override
    public String processPayment(double amount) {
        double fee = calculateTransactionFee(amount);
        double totalAmount = amount + fee;
        
        return String.format("Credit Card Payment Processed: Amount: ₹%.2f, Fee: ₹%.2f, Total: ₹%.2f", 
                           amount, fee, totalAmount);
    }
    
    @Override
    public String getPaymentMethod() {
        return "Credit Card";
    }
}