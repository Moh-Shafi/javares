# Live Template های محاسباتی - اپلیکیشن رستوران

## توضیح کلی
این پروژه شامل مجموعه‌ای از Live Template های محاسباتی است که برای اپلیکیشن رسید سفارش غذا طراحی شده‌اند.

## لیست Live Template ها

### 1. TAX_CALC - محاسبه مالیات
```java
double tax = CalculationHelper.calculateTax(amount, taxRate);
```
محاسبه مالیات بر اساس مبلغ و نرخ مالیات

### 2. DISCOUNT_CALC - محاسبه تخفیف
```java
double discount = CalculationHelper.calculateDiscount(amount, discountRate);
```
محاسبه تخفیف بر اساس مبلغ و نرخ تخفیف

### 3. TIP_CALC - محاسبه انعام
```java
double tip = CalculationHelper.calculateTip(amount, tipRate);
```
محاسبه انعام بر اساس مبلغ و نرخ انعام

### 4. TOTAL_CALC - محاسبه مجموع کل
```java
double total = CalculationHelper.calculateTotal(subtotal, tax, tip, discount);
```
محاسبه مجموع نهایی شامل مالیات، انعام و تخفیف

### 5. PERCENTAGE_CALC - محاسبه درصد
```java
double percentage = CalculationHelper.calculatePercentage(amount, percentage);
```
محاسبه درصد مشخصی از یک مبلغ

### 6. AVERAGE_CALC - محاسبه میانگین
```java
double average = CalculationHelper.calculateAverage(values);
```
محاسبه میانگین یک آرایه از اعداد

### 7. ROUND_CALC - گرد کردن
```java
double rounded = CalculationHelper.roundToTwoDecimals(value);
```
گرد کردن عدد به دو رقم اعشار

### 8. PROFIT_MARGIN_CALC - محاسبه حاشیه سود
```java
double margin = CalculationHelper.calculateProfitMargin(revenue, cost);
```
محاسبه حاشیه سود بر اساس درآمد و هزینه

### 9. INVENTORY_CALC - محاسبه موجودی
```java
int remaining = CalculationHelper.calculateRemainingInventory(initial, sold);
```
محاسبه موجودی باقی‌مانده

### 10. PRICE_INCREASE_CALC - محاسبه افزایش قیمت
```java
double newPrice = CalculationHelper.calculatePriceIncrease(originalPrice, increasePercent);
```
محاسبه قیمت جدید پس از افزایش درصدی

### 11. BULK_DISCOUNT_CALC - محاسبه تخفیف عمده
```java
double bulkDiscount = CalculationHelper.calculateBulkDiscount(quantity, unitPrice, threshold, rate);
```
محاسبه تخفیف برای خرید عمده

### 12. DELIVERY_FEE_CALC - محاسبه هزینه ارسال
```java
double deliveryFee = CalculationHelper.calculateDeliveryFee(orderAmount, threshold, fee);
```
محاسبه هزینه ارسال بر اساس مبلغ سفارش

### 13. MEMBER_DISCOUNT_CALC - محاسبه تخفیف اعضا
```java
double memberDiscount = CalculationHelper.calculateMemberDiscount(amount, isMember, rate);
```
محاسبه تخفیف ویژه اعضا

### 14. TIME_BASED_PRICE_CALC - محاسبه قیمت بر اساس زمان
```java
double timePrice = CalculationHelper.calculateTimeBasedPrice(basePrice, hour, multiplier);
```
محاسبه قیمت بر اساس ساعت روز

### 15. COUPON_DISCOUNT_CALC - محاسبه تخفیف کوپن
```java
double couponDiscount = CalculationHelper.calculateCouponDiscount(amount, couponCode);
```
محاسبه تخفیف بر اساس کد کوپن

### 16. LOYALTY_POINTS_CALC - محاسبه امتیاز وفاداری
```java
int points = CalculationHelper.calculateLoyaltyPoints(orderAmount, pointsPerRial);
```
محاسبه امتیاز وفاداری بر اساس مبلغ سفارش

### 17. REFUND_CALC - محاسبه بازپرداخت
```java
double refund = CalculationHelper.calculateRefund(originalAmount, refundPercentage);
```
محاسبه مبلغ بازپرداخت

### 18. VAT_CALC - محاسبه مالیات بر ارزش افزوده
```java
double vat = CalculationHelper.calculateVAT(amount, vatRate);
```
محاسبه مالیات بر ارزش افزوده

### 19. SERVICE_CHARGE_CALC - محاسبه کارمزد سرویس
```java
double serviceCharge = CalculationHelper.calculateServiceCharge(amount, rate);
```
محاسبه کارمزد سرویس

### 20. SPLIT_BILL_CALC - محاسبه تقسیم صورتحساب
```java
double splitAmount = CalculationHelper.calculateSplitAmount(totalAmount, numberOfPeople);
```
محاسبه سهم هر نفر از صورتحساب

## نحوه استفاده
1. کلاس `CalculationHelper` را import کنید
2. از متدهای مورد نظر استفاده کنید
3. برای مشاهده نمونه‌های کامل، کلاس `LiveTemplateDemo` را اجرا کنید

## مثال کامل
```java
// محاسبه رسید کامل
double orderAmount = 100000.0;
double tax = CalculationHelper.calculateTax(orderAmount, 0.09);
double tip = CalculationHelper.calculateTip(orderAmount, 0.15);
double discount = CalculationHelper.calculateDiscount(orderAmount, 0.10);
double total = CalculationHelper.calculateTotal(orderAmount, tax, tip, discount);

System.out.printf("مجموع کل: %.2f تومان\n", total);
```

## مزایای استفاده از Live Template ها
- کد تمیز و قابل خواندن
- قابلیت استفاده مجدد
- کاهش خطاهای محاسباتی
- سهولت نگهداری و توسعه
