package Interface.problem1;
public interface Payment {
    /**
     * Calculate transaction fee based on amount
     * @param amount The transaction amount
     * @return The calculated transaction fee
     */
    double calculateTransactionFee(double amount);
    
    /**
     * Process the payment
     * @param amount The amount to be processed
     * @return Payment confirmation message
     */
    String processPayment(double amount);
    
    /**
     * Get the payment method name
     * @return The name of the payment method
     */
    String getPaymentMethod();
}