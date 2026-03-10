package Interface.problem1;

/**
 * Net Banking Payment implementation
 * Net Banking has moderate transaction fees
 */
public class NetBankingPayment implements Payment {
    
    @Override
    public double calculateTransactionFee(double amount) {
        // Net banking has a fixed fee plus a small percentage
        // Base fee of ₹5 for amounts up to 1000, then 1% of amount
        if (amount <= 1000) {
            return 5.0;
        } else {
            return 5.0 + (amount * 0.01); // ₹5 + 1% of amount
        }
    }
    
    @Override
    public String processPayment(double amount) {
        double fee = calculateTransactionFee(amount);
        double totalAmount = amount + fee;
        
        return String.format("Net Banking Payment Processed: Amount: ₹%.2f, Fee: ₹%.2f, Total: ₹%.2f", 
                           amount, fee, totalAmount);
    }
    
    @Override
    public String getPaymentMethod() {
        return "Net Banking";
    }
}