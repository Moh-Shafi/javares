/**
 * کلاس نمونه برای نمایش استفاده از Live Template های محاسباتی
 * این کلاس نشان می‌دهد چگونه از فرمول‌های مختلف محاسباتی استفاده کنیم
 */
public class LiveTemplateDemo {
    
    public static void main(String[] args) {
        System.out.println("=== نمایش Live Template های محاسباتی ===\n");
        
        // نمونه داده‌ها
        double orderAmount = 100000.0; // 100 هزار تومان
        double taxRate = 0.09; // 9% مالیات
        double tipRate = 0.15; // 15% انعام
        double discountRate = 0.10; // 10% تخفیف
        
        // استفاده از Live Template ها
        
        // TAX_CALC - محاسبه مالیات
        double tax = CalculationHelper.calculateTax(orderAmount, taxRate);
        System.out.printf("TAX_CALC: مالیات = %.2f تومان\n", tax);
        
        // TIP_CALC - محاسبه انعام
        double tip = CalculationHelper.calculateTip(orderAmount, tipRate);
        System.out.printf("TIP_CALC: انعام = %.2f تومان\n", tip);
        
        // DISCOUNT_CALC - محاسبه تخفیف
        double discount = CalculationHelper.calculateDiscount(orderAmount, discountRate);
        System.out.printf("DISCOUNT_CALC: تخفیف = %.2f تومان\n", discount);
        
        // TOTAL_CALC - محاسبه مجموع کل
        double total = CalculationHelper.calculateTotal(orderAmount, tax, tip, discount);
        System.out.printf("TOTAL_CALC: مجموع کل = %.2f تومان\n", total);
        
        System.out.println("\n" + "=".repeat(50));
        
        // نمونه‌های بیشتر از Live Template ها
        
        // PERCENTAGE_CALC - محاسبه درصد
        double percentage = CalculationHelper.calculatePercentage(orderAmount, 5.0);
        System.out.printf("PERCENTAGE_CALC: 5%% از سفارش = %.2f تومان\n", percentage);
        
        // ROUND_CALC - گرد کردن
        double roundedTotal = CalculationHelper.roundToTwoDecimals(total);
        System.out.printf("ROUND_CALC: مجموع گرد شده = %.2f تومان\n", roundedTotal);
        
        // PROFIT_MARGIN_CALC - محاسبه حاشیه سود
        double cost = 60000.0;
        double profitMargin = CalculationHelper.calculateProfitMargin(orderAmount, cost);
        System.out.printf("PROFIT_MARGIN_CALC: حاشیه سود = %.2f%%\n", profitMargin);
        
        // INVENTORY_CALC - محاسبه موجودی
        int initialStock = 50;
        int soldQuantity = 12;
        int remainingStock = CalculationHelper.calculateRemainingInventory(initialStock, soldQuantity);
        System.out.printf("INVENTORY_CALC: موجودی باقی‌مانده = %d عدد\n", remainingStock);
        
        // PRICE_INCREASE_CALC - محاسبه افزایش قیمت
        double originalPrice = 30000.0;
        double increasedPrice = CalculationHelper.calculatePriceIncrease(originalPrice, 10.0);
        System.out.printf("PRICE_INCREASE_CALC: قیمت جدید = %.2f تومان\n", increasedPrice);
        
        // BULK_DISCOUNT_CALC - محاسبه تخفیف عمده
        int quantity = 20;
        double unitPrice = 5000.0;
        double bulkDiscount = CalculationHelper.calculateBulkDiscount(quantity, unitPrice, 15, 0.05);
        System.out.printf("BULK_DISCOUNT_CALC: تخفیف عمده = %.2f تومان\n", bulkDiscount);
        
        // DELIVERY_FEE_CALC - محاسبه هزینه ارسال
        double deliveryFee = CalculationHelper.calculateDeliveryFee(orderAmount, 50000.0, 8000.0);
        System.out.printf("DELIVERY_FEE_CALC: هزینه ارسال = %.2f تومان\n", deliveryFee);
        
        // MEMBER_DISCOUNT_CALC - محاسبه تخفیف اعضا
        double memberDiscount = CalculationHelper.calculateMemberDiscount(orderAmount, true, 0.08);
        System.out.printf("MEMBER_DISCOUNT_CALC: تخفیف اعضا = %.2f تومان\n", memberDiscount);
        
        // TIME_BASED_PRICE_CALC - محاسبه قیمت بر اساس زمان
        double timeBasedPrice = CalculationHelper.calculateTimeBasedPrice(25000.0, 13, 1.2);
        System.out.printf("TIME_BASED_PRICE_CALC: قیمت ساعت ناهار = %.2f تومان\n", timeBasedPrice);
        
        // COUPON_DISCOUNT_CALC - محاسبه تخفیف کوپن
        double couponDiscount = CalculationHelper.calculateCouponDiscount(orderAmount, "WELCOME10");
        System.out.printf("COUPON_DISCOUNT_CALC: تخفیف کوپن = %.2f تومان\n", couponDiscount);
        
        // LOYALTY_POINTS_CALC - محاسبه امتیاز وفاداری
        int loyaltyPoints = CalculationHelper.calculateLoyaltyPoints(orderAmount, 0.01);
        System.out.printf("LOYALTY_POINTS_CALC: امتیاز وفاداری = %d امتیاز\n", loyaltyPoints);
        
        // SPLIT_BILL_CALC - محاسبه تقسیم صورتحساب
        double splitAmount = CalculationHelper.calculateSplitAmount(total, 4);
        System.out.printf("SPLIT_BILL_CALC: سهم هر نفر = %.2f تومان\n", splitAmount);
        
        System.out.println("\n" + "=".repeat(50));
        System.out.println("تمام Live Template های محاسباتی با موفقیت اجرا شدند!");
    }
}
