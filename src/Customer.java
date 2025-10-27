/**
 * کلاس مشتری برای مدیریت اطلاعات مشتریان رستوران
 * این کلاس شامل اطلاعات شخصی مشتری و شناسه منحصر به فرد می‌باشد
 * 
 * ویژگی‌های کلاس:
 * - ذخیره اطلاعات شخصی مشتری (نام، تلفن، ایمیل)
 * - تولید خودکار شناسه منحصر به فرد
 * - متدهای دسترسی و تغییر اطلاعات
 * - نمایش اطلاعات مشتری به صورت فرمت شده
 */
public class Customer {
    // اطلاعات شخصی مشتری
    private String name;        // نام و نام خانوادگی مشتری
    private String phoneNumber;  // شماره تلفن مشتری
    private String email;       // آدرس ایمیل مشتری
    
    // شناسه منحصر به فرد مشتری
    private int customerId;      // شناسه مشتری
    private static int nextId = 1; // شمارنده برای تولید شناسه جدید
    
    /**
     * سازنده کلاس مشتری
     * اطلاعات مشتری را دریافت کرده و شناسه منحصر به فرد تولید می‌کند
     * 
     * @param name نام و نام خانوادگی مشتری
     * @param phoneNumber شماره تلفن مشتری
     * @param email آدرس ایمیل مشتری
     */
    public Customer(String name, String phoneNumber, String email) {
        this.name = name;
        this.phoneNumber = phoneNumber;
        this.email = email;
        this.customerId = nextId++; // تولید شناسه جدید و افزایش شمارنده
    }
    
    // متدهای Getter و Setter برای دسترسی و تغییر اطلاعات
    
    /**
     * دریافت نام مشتری
     * @return نام مشتری
     */
    public String getName() {
        return name;
    }
    
    /**
     * تغییر نام مشتری
     * @param name نام جدید مشتری
     */
    public void setName(String name) {
        this.name = name;
    }
    
    /**
     * دریافت شماره تلفن مشتری
     * @return شماره تلفن مشتری
     */
    public String getPhoneNumber() {
        return phoneNumber;
    }
    
    /**
     * تغییر شماره تلفن مشتری
     * @param phoneNumber شماره تلفن جدید مشتری
     */
    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }
    
    /**
     * دریافت آدرس ایمیل مشتری
     * @return آدرس ایمیل مشتری
     */
    public String getEmail() {
        return email;
    }
    
    /**
     * تغییر آدرس ایمیل مشتری
     * @param email آدرس ایمیل جدید مشتری
     */
    public void setEmail(String email) {
        this.email = email;
    }
    
    /**
     * دریافت شناسه منحصر به فرد مشتری
     * @return شناسه مشتری
     */
    public int getCustomerId() {
        return customerId;
    }
    
    /**
     * نمایش اطلاعات مشتری به صورت فرمت شده
     * این متد برای نمایش اطلاعات مشتری در کنسول یا گزارش‌ها استفاده می‌شود
     * 
     * @return رشته فرمت شده شامل نام، شناسه و شماره تلفن مشتری
     */
    @Override
    public String toString() {
        return String.format("Customer: %s (ID: %d) - Phone: %s", name, customerId, phoneNumber);
    }
}
