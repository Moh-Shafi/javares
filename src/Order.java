import java.util.ArrayList;
import java.util.List;

/**
 * Order class for managing customer orders
 */
public class Order {
    private int orderId;
    private Customer customer;
    private List<OrderItem> items;
    private double subtotal;
    private double taxRate;
    private double tipRate;
    private double discountRate;
    private String orderDate;
    private String status;
    private static int nextOrderId = 1;
    
    // Constructor
    public Order(Customer customer) {
        this.orderId = nextOrderId++;
        this.customer = customer;
        this.items = new ArrayList<>();
        this.subtotal = 0.0;
        this.taxRate = 0.09; // 9% مالیات
        this.tipRate = 0.15;  // 15% انعام
        this.discountRate = 0.0;
        this.orderDate = java.time.LocalDateTime.now().toString();
        this.status = "Pending";
    }
    
    // Add item to order
    public void addItem(MenuItem menuItem, int quantity) {
        OrderItem orderItem = new OrderItem(menuItem, quantity);
        items.add(orderItem);
        updateSubtotal();
    }
    
    // Remove item from order
    public void removeItem(int index) {
        if (index >= 0 && index < items.size()) {
            items.remove(index);
            updateSubtotal();
        }
    }
    
    // Calculate subtotal
    private void updateSubtotal() {
        subtotal = 0.0;
        for (OrderItem item : items) {
            subtotal += item.getTotalPrice();
        }
    }
    
    // Calculate tax
    public double calculateTax() {
        return subtotal * taxRate;
    }
    
    // Calculate tip
    public double calculateTip() {
        return subtotal * tipRate;
    }
    
    // Calculate discount
    public double calculateDiscount() {
        return subtotal * discountRate;
    }
    
    // Calculate total
    public double calculateTotal() {
        return subtotal + calculateTax() + calculateTip() - calculateDiscount();
    }
    
    // Getters and Setters
    public int getOrderId() {
        return orderId;
    }
    
    public Customer getCustomer() {
        return customer;
    }
    
    public List<OrderItem> getItems() {
        return items;
    }
    
    public double getSubtotal() {
        return subtotal;
    }
    
    public double getTaxRate() {
        return taxRate;
    }
    
    public void setTaxRate(double taxRate) {
        this.taxRate = taxRate;
    }
    
    public double getTipRate() {
        return tipRate;
    }
    
    public void setTipRate(double tipRate) {
        this.tipRate = tipRate;
    }
    
    public double getDiscountRate() {
        return discountRate;
    }
    
    public void setDiscountRate(double discountRate) {
        this.discountRate = discountRate;
    }
    
    public String getOrderDate() {
        return orderDate;
    }
    
    public String getStatus() {
        return status;
    }
    
    public void setStatus(String status) {
        this.status = status;
    }
}

/**
 * OrderItem class for displaying order items with quantity
 */
class OrderItem {
    private MenuItem menuItem;
    private int quantity;
    
    public OrderItem(MenuItem menuItem, int quantity) {
        this.menuItem = menuItem;
        this.quantity = quantity;
    }
    
    public double getTotalPrice() {
        return menuItem.getPrice() * quantity;
    }
    
    public MenuItem getMenuItem() {
        return menuItem;
    }
    
    public int getQuantity() {
        return quantity;
    }
    
    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
    
    @Override
    public String toString() {
        return String.format("%d x %s = %.2f تومان", 
                           quantity, menuItem.getName(), getTotalPrice());
    }
}
