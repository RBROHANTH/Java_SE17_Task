package Interface.problem1;

/**
 * UPI Payment implementation
 * UPI transactions typically have no fee or very low fee
 */
public class UPIPayment implements Payment {
    
    @Override
    public double calculateTransactionFee(double amount) {
        // UPI transactions are typically free for amounts up to 2000
        // and have minimal fee for higher amounts
        if (amount <= 2000) {
            return 0.0;
        } else {
            return amount * 0.001; // 0.1% for amounts above 2000
        }
    }
    
    @Override
    public String processPayment(double amount) {
        double fee = calculateTransactionFee(amount);
        double totalAmount = amount + fee;
        
        return String.format("UPI Payment Processed: Amount: ₹%.2f, Fee: ₹%.2f, Total: ₹%.2f", 
                           amount, fee, totalAmount);
    }
    
    @Override
    public String getPaymentMethod() {
        return "UPI";
    }
}