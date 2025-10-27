import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Receipt class for generating and displaying order receipts
 */
public class Receipt {
    private Order order;
    private String receiptNumber;
    private String printDate;
    
    // Constructor
    public Receipt(Order order) {
        this.order = order;
        this.receiptNumber = generateReceiptNumber();
        this.printDate = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
    }
    
    // تولید شماره رسید
    private String generateReceiptNumber() {
        return "RCP-" + String.format("%06d", order.getOrderId());
    }
    
    // تولید رسید کامل
    public String generateReceipt() {
        StringBuilder receipt = new StringBuilder();
        
        // هدر رسید
        receipt.append("=".repeat(50)).append("\n");
        receipt.append("           رستوران دیلیشوس\n");
        receipt.append("        خیابان ولیعصر، تهران\n");
        receipt.append("=".repeat(50)).append("\n");
        receipt.append(String.format("شماره رسید: %s\n", receiptNumber));
        receipt.append(String.format("تاریخ: %s\n", printDate));
        receipt.append(String.format("شماره سفارش: %d\n", order.getOrderId()));
        receipt.append(String.format("وضعیت: %s\n", order.getStatus()));
        receipt.append("-".repeat(50)).append("\n");
        
        // اطلاعات مشتری
        receipt.append("اطلاعات مشتری:\n");
        receipt.append(order.getCustomer().toString()).append("\n");
        receipt.append("-".repeat(50)).append("\n");
        
        // آیتم‌های سفارش
        receipt.append("سفارشات:\n");
        receipt.append(String.format("%-20s %-8s %-10s %-10s\n", 
                    "نام غذا", "تعداد", "قیمت واحد", "مجموع"));
        receipt.append("-".repeat(50)).append("\n");
        
        for (OrderItem item : order.getItems()) {
            receipt.append(String.format("%-20s %-8d %-10.2f %-10.2f\n",
                    item.getMenuItem().getName(),
                    item.getQuantity(),
                    item.getMenuItem().getPrice(),
                    item.getTotalPrice()));
        }
        
        receipt.append("-".repeat(50)).append("\n");
        
        // محاسبات مالی
        receipt.append(String.format("مجموع جزئی:     %.2f تومان\n", order.getSubtotal()));
        receipt.append(String.format("مالیات (%.1f%%):  %.2f تومان\n", 
                    order.getTaxRate() * 100, order.calculateTax()));
        receipt.append(String.format("انعام (%.1f%%):   %.2f تومان\n", 
                    order.getTipRate() * 100, order.calculateTip()));
        
        if (order.getDiscountRate() > 0) {
            receipt.append(String.format("تخفیف (%.1f%%):   -%.2f تومان\n", 
                        order.getDiscountRate() * 100, order.calculateDiscount()));
        }
        
        receipt.append("=".repeat(50)).append("\n");
        receipt.append(String.format("مجموع کل:        %.2f تومان\n", order.calculateTotal()));
        receipt.append("=".repeat(50)).append("\n");
        receipt.append("        با تشکر از انتخاب شما!\n");
        receipt.append("=".repeat(50)).append("\n");
        
        return receipt.toString();
    }
    
    // تولید رسید خلاصه
    public String generateSummaryReceipt() {
        StringBuilder summary = new StringBuilder();
        
        summary.append("رسید خلاصه سفارش\n");
        summary.append("-".repeat(30)).append("\n");
        summary.append(String.format("شماره: %s\n", receiptNumber));
        summary.append(String.format("مشتری: %s\n", order.getCustomer().getName()));
        summary.append(String.format("تعداد آیتم: %d\n", order.getItems().size()));
        summary.append(String.format("مجموع کل: %.2f تومان\n", order.calculateTotal()));
        summary.append("-".repeat(30)).append("\n");
        
        return summary.toString();
    }
    
    // Getters
    public Order getOrder() {
        return order;
    }
    
    public String getReceiptNumber() {
        return receiptNumber;
    }
    
    public String getPrintDate() {
        return printDate;
    }
    
    // چاپ رسید
    public void printReceipt() {
        System.out.println(generateReceipt());
    }
    
    // چاپ رسید خلاصه
    public void printSummaryReceipt() {
        System.out.println(generateSummaryReceipt());
    }
}
