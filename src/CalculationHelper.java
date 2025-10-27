/**
 * کلاس CalculationHelper شامل Live Template های محاسباتی
 * این کلاس شامل فرمول‌های مختلف محاسباتی برای اپلیکیشن رستوران است
 */
public class CalculationHelper {
    
    // Live Template: TAX_CALC - محاسبه مالیات
    public static double calculateTax(double amount, double taxRate) {
        return amount * taxRate;
    }
    
    // Live Template: DISCOUNT_CALC - محاسبه تخفیف
    public static double calculateDiscount(double amount, double discountRate) {
        return amount * discountRate;
    }
    
    // Live Template: TIP_CALC - محاسبه انعام
    public static double calculateTip(double amount, double tipRate) {
        return amount * tipRate;
    }
    
    // Live Template: TOTAL_CALC - محاسبه مجموع کل
    public static double calculateTotal(double subtotal, double tax, double tip, double discount) {
        return subtotal + tax + tip - discount;
    }
    
    // Live Template: PERCENTAGE_CALC - محاسبه درصد
    public static double calculatePercentage(double amount, double percentage) {
        return amount * (percentage / 100.0);
    }
    
    // Live Template: AVERAGE_CALC - محاسبه میانگین
    public static double calculateAverage(double[] values) {
        if (values.length == 0) return 0.0;
        
        double sum = 0.0;
        for (double value : values) {
            sum += value;
        }
        return sum / values.length;
    }
    
    // Live Template: ROUND_CALC - گرد کردن به دو رقم اعشار
    public static double roundToTwoDecimals(double value) {
        return Math.round(value * 100.0) / 100.0;
    }
    
    // Live Template: PROFIT_MARGIN_CALC - محاسبه حاشیه سود
    public static double calculateProfitMargin(double revenue, double cost) {
        if (revenue == 0) return 0.0;
        return ((revenue - cost) / revenue) * 100.0;
    }
    
    // Live Template: INVENTORY_CALC - محاسبه موجودی باقی‌مانده
    public static int calculateRemainingInventory(int initialStock, int soldQuantity) {
        return Math.max(0, initialStock - soldQuantity);
    }
    
    // Live Template: PRICE_INCREASE_CALC - محاسبه افزایش قیمت
    public static double calculatePriceIncrease(double originalPrice, double increasePercentage) {
        return originalPrice * (1 + (increasePercentage / 100.0));
    }
    
    // Live Template: BULK_DISCOUNT_CALC - محاسبه تخفیف عمده
    public static double calculateBulkDiscount(int quantity, double unitPrice, double discountThreshold, double discountRate) {
        double totalAmount = quantity * unitPrice;
        if (quantity >= discountThreshold) {
            return totalAmount * discountRate;
        }
        return 0.0;
    }
    
    // Live Template: DELIVERY_FEE_CALC - محاسبه هزینه ارسال
    public static double calculateDeliveryFee(double orderAmount, double freeDeliveryThreshold, double deliveryFee) {
        if (orderAmount >= freeDeliveryThreshold) {
            return 0.0;
        }
        return deliveryFee;
    }
    
    // Live Template: SEASONAL_PRICE_CALC - محاسبه قیمت فصلی
    public static double calculateSeasonalPrice(double basePrice, double seasonalMultiplier) {
        return basePrice * seasonalMultiplier;
    }
    
    // Live Template: MEMBER_DISCOUNT_CALC - محاسبه تخفیف اعضا
    public static double calculateMemberDiscount(double amount, boolean isMember, double memberDiscountRate) {
        if (isMember) {
            return amount * memberDiscountRate;
        }
        return 0.0;
    }
    
    // Live Template: TIME_BASED_PRICE_CALC - محاسبه قیمت بر اساس زمان
    public static double calculateTimeBasedPrice(double basePrice, int hour, double peakHourMultiplier) {
        if (hour >= 12 && hour <= 14) { // ساعت ناهار
            return basePrice * peakHourMultiplier;
        }
        return basePrice;
    }
    
    // Live Template: COUPON_DISCOUNT_CALC - محاسبه تخفیف کوپن
    public static double calculateCouponDiscount(double amount, String couponCode) {
        switch (couponCode.toUpperCase()) {
            case "WELCOME10":
                return amount * 0.10; // 10% تخفیف
            case "STUDENT15":
                return amount * 0.15; // 15% تخفیف
            case "FIRST20":
                return amount * 0.20; // 20% تخفیف
            default:
                return 0.0;
        }
    }
    
    // Live Template: LOYALTY_POINTS_CALC - محاسبه امتیاز وفاداری
    public static int calculateLoyaltyPoints(double orderAmount, double pointsPerRial) {
        return (int) (orderAmount * pointsPerRial);
    }
    
    // Live Template: REFUND_CALC - محاسبه بازپرداخت
    public static double calculateRefund(double originalAmount, double refundPercentage) {
        return originalAmount * refundPercentage;
    }
    
    // Live Template: VAT_CALC - محاسبه مالیات بر ارزش افزوده
    public static double calculateVAT(double amount, double vatRate) {
        return amount * vatRate;
    }
    
    // Live Template: SERVICE_CHARGE_CALC - محاسبه کارمزد سرویس
    public static double calculateServiceCharge(double amount, double serviceChargeRate) {
        return amount * serviceChargeRate;
    }
    
    // Live Template: SPLIT_BILL_CALC - محاسبه تقسیم صورتحساب
    public static double calculateSplitAmount(double totalAmount, int numberOfPeople) {
        if (numberOfPeople <= 0) return 0.0;
        return totalAmount / numberOfPeople;
    }
}
