// Nested Record Modeling - Order Management System
// Demonstrates full immutability across nested record structure

record Address(String street, String city, String state, String zipCode) {}

record Customer(String customerId, String name, String email, String phone) {}

record Order(String orderId, Customer customer, Address address) {}

class Main {
    public static void main(String[] args) {
        // Create nested records - all immutable
        Address address = new Address("123 Main St", "Springfield", "IL", "62701");
        
        Customer customer = new Customer("CUST001", "John Doe", "john.doe@email.com", "555-1234");
        
        Order order = new Order("ORD001", customer, address);
        
        // Display order information
        System.out.println("=== ORDER DETAILS ===");
        System.out.println("Order ID: " + order.orderId());
        System.out.println();
        
        System.out.println("Customer Information:");
        System.out.println("  ID: " + order.customer().customerId());
        System.out.println("  Name: " + order.customer().name());
        System.out.println("  Email: " + order.customer().email());
        System.out.println("  Phone: " + order.customer().phone());
        System.out.println();
        
        System.out.println("Shipping Address:");
        System.out.println("  Street: " + order.address().street());
        System.out.println("  City: " + order.address().city());
        System.out.println("  State: " + order.address().state());
        System.out.println("  ZIP: " + order.address().zipCode());
        System.out.println();
        
        // Demonstrate immutability - cannot modify fields
        // order.orderId = "NEW_ID"; // Compilation error
        // order.customer().name = "Jane"; // Compilation error
        
        // To "modify", must create new instances
        Address updatedAddress = new Address("456 Oak Ave", "Chicago", "IL", "60601");
        Order updatedOrder = new Order(order.orderId(), order.customer(), updatedAddress);
        
        System.out.println("=== UPDATED ORDER (New Address) ===");
        System.out.println("Order ID: " + updatedOrder.orderId());
        System.out.println("Customer: " + updatedOrder.customer().name());
        System.out.println("New Address: " + updatedOrder.address().street() + ", " + 
                         updatedAddress.city() + ", " + updatedAddress.state());
    }
}